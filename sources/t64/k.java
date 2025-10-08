package t64;

import android.os.Looper;
import aw0.b3;
import aw0.s2;
import aw0.t2;
import aw0.u2;
import bv4.n0;
import c74.a;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.plugin.thumbplayer.downloader.CdnVideoResourceDownloader$videoEventListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;
import dl.jn;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import p53.t0;
import t64.k;
import t64.p;
import t64.t;
import v55.w;
import wk5.i0;

/* loaded from: classes4.dex */
public final class k implements u {

    /* renamed from: z */
    public static final boolean f361778z = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_c2c_video_cdn_diff_enable, true);

    /* renamed from: a */
    public final p f361779a;

    /* renamed from: b */
    public final String f361780b;

    /* renamed from: c */
    public final q3 f361781c;

    /* renamed from: d */
    public kotlinx.coroutines.q f361782d;

    /* renamed from: e */
    public kotlinx.coroutines.q f361783e;

    /* renamed from: f */
    public volatile boolean f361784f;

    /* renamed from: g */
    public int f361785g;

    /* renamed from: h */
    public volatile boolean f361786h;

    /* renamed from: i */
    public volatile boolean f361787i;

    /* renamed from: j */
    public float f361788j;

    /* renamed from: k */
    public final ez0.k f361789k;

    /* renamed from: l */
    public t f361790l;

    /* renamed from: m */
    public final HashSet f361791m;

    /* renamed from: n */
    public final Object f361792n;

    /* renamed from: o */
    public long f361793o;

    /* renamed from: p */
    public final long[] f361794p;

    /* renamed from: q */
    public Long f361795q;

    /* renamed from: r */
    public final AtomicBoolean f361796r;

    /* renamed from: s */
    public final CopyOnWriteArraySet f361797s;

    /* renamed from: t */
    public Long f361798t;

    /* renamed from: u */
    public String f361799u;

    /* renamed from: v */
    public di5.q f361800v;

    /* renamed from: w */
    public final long f361801w;

    /* renamed from: x */
    public boolean f361802x;

    /* renamed from: y */
    public final CdnVideoResourceDownloader$videoEventListener$1 f361803y;

    /* JADX WARN: Type inference failed for: r0v14, types: [com.tencent.mm.plugin.thumbplayer.downloader.CdnVideoResourceDownloader$videoEventListener$1] */
    public k(p task) {
        kotlin.jvm.internal.o.g(task, "task");
        this.f361779a = task;
        this.f361780b = "MicroMsg.CdnVideoResourceDownloader@" + hashCode();
        this.f361781c = new q3(Looper.getMainLooper());
        this.f361789k = new ez0.k();
        this.f361791m = new HashSet();
        this.f361792n = new Object();
        this.f361794p = new long[2];
        this.f361796r = new AtomicBoolean(false);
        this.f361797s = new CopyOnWriteArraySet();
        this.f361799u = task.k();
        Long lC = task.c();
        this.f361801w = lC != null ? lC.longValue() : 0L;
        final b0 b0Var = b0.f50648d;
        this.f361803y = new IListener<OnlineVideoEvent>(b0Var) { // from class: com.tencent.mm.plugin.thumbplayer.downloader.CdnVideoResourceDownloader$videoEventListener$1
            {
                this.__eventId = -2133747774;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                OnlineVideoEvent event = (OnlineVideoEvent) iEvent;
                o.g(event, "event");
                String str = event.f51936g.f213292c;
                if (str != null && o.b(str, this.f164498d.f())) {
                    int i16 = event.f51936g.f213291b;
                    if (i16 == 0 || i16 == -21006) {
                        m2.j(this.f164498d.f361780b, "onEvent: opcode=" + event.f51936g.f213290a + ", mediaId=" + event.f51936g.f213292c + ", length=" + event.f51936g.f213294e, null);
                        jn jnVar = event.f51936g;
                        switch (jnVar.f213290a) {
                            case 1:
                                CdnLogic.VideoInfo videoInfo = new CdnLogic.VideoInfo();
                                jn jnVar2 = event.f51936g;
                                videoInfo.svrFlag = jnVar2.f213297h;
                                videoInfo.oriVideoFormat = jnVar2.f213299j;
                                videoInfo.videoFormat = jnVar2.f213298i;
                                videoInfo.videoPath = jnVar2.f213301l;
                                videoInfo.requestFlag = jnVar2.f213300k;
                                this.f164498d.j(jnVar2.f213293d, jnVar2.f213294e, videoInfo);
                                break;
                            case 2:
                                k kVar = this.f164498d;
                                long j16 = jnVar.f213293d;
                                long j17 = jnVar.f213294e;
                                kVar.getClass();
                                try {
                                    kVar.f361793o = kVar.f361789k.d((int) j16, (int) j17) * 1000;
                                } catch (Exception e16) {
                                    m2.s(kVar.f361780b, "Unable to parse video time: " + e16.getMessage(), null);
                                }
                                m2.j(kVar.f361780b, "onDataAvailable: offset=" + j16 + ", length=" + j17 + ", videoTime=" + kVar.f361793o + ", mediaId=" + kVar.f(), null);
                                kVar.f361796r.set(false);
                                if (kVar.f361787i && kVar.f361788j < 100.0f) {
                                    kVar.m();
                                }
                                t tVar = kVar.f361790l;
                                if (tVar != null) {
                                    tVar.b(kVar.f361779a.c(), j16, j17, kVar.f361779a.g());
                                    break;
                                }
                                break;
                            case 3:
                                this.f164498d.f361798t = Long.valueOf(jnVar.f213293d + jnVar.f213294e);
                                m2.j(this.f164498d.f361780b, "cdn download to end, cdn length = " + this.f164498d.f361798t + ",continueDownload = " + this.f164498d.f361787i + ",current download percent is " + this.f164498d.f361788j, null);
                                this.f164498d.f361796r.set(false);
                                break;
                            case 4:
                                long jL = w6.l(this.f164498d.n());
                                if (jL <= 0) {
                                    jL = event.f51936g.f213294e;
                                }
                                m2.j(this.f164498d.f361780b, "download finish, xml length = " + this.f164498d.f361779a.getLength() + ", actual size = " + jL, null);
                                k.a(this.f164498d, event.f51936g.f213291b, jL);
                                break;
                            case 5:
                                this.f164498d.k(jnVar.f213293d, jnVar.f213294e);
                                break;
                            case 6:
                                k kVar2 = this.f164498d;
                                m2.j(kVar2.f361780b, "onDuplicateFileFound, mediaId=" + kVar2.f(), null);
                                q qVar = kVar2.f361782d;
                                if (qVar != null) {
                                    ((r) qVar).resumeWith(Result.m311constructorimpl(null));
                                }
                                kVar2.f361782d = null;
                                q qVar2 = kVar2.f361783e;
                                if (qVar2 != null) {
                                    Result.Companion companion = Result.INSTANCE;
                                    ((r) qVar2).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                                }
                                kVar2.f361783e = null;
                                p pVar = kVar2.f361779a;
                                pVar.a();
                                Iterator it = kVar2.f361797s.iterator();
                                while (it.hasNext()) {
                                    ((a) it.next()).m();
                                }
                                t tVar2 = kVar2.f361790l;
                                if (tVar2 != null) {
                                    tVar2.c(pVar.c(), 0, pVar.g());
                                    break;
                                }
                                break;
                            case 7:
                                Iterator it5 = this.f164498d.f361797s.iterator();
                                while (it5.hasNext()) {
                                    ((a) it5.next()).e(event.f51936g.f213295f);
                                }
                                k kVar3 = this.f164498d;
                                t tVar3 = kVar3.f361790l;
                                if (tVar3 != null) {
                                    tVar3.g(kVar3.f361779a.c(), this.f164498d.f361779a.g());
                                    break;
                                }
                                break;
                            default:
                                m2.s(this.f164498d.f361780b, "unknown event opcode " + event.f51936g.f213290a + ", mediaId=" + this.f164498d.f(), null);
                                break;
                        }
                    } else {
                        m2.s(this.f164498d.f361780b, "stream download online video error. retCode: " + event.f51936g.f213291b + ", mediaId=" + this.f164498d.f(), null);
                        k kVar4 = this.f164498d;
                        jn jnVar3 = event.f51936g;
                        k.a(kVar4, jnVar3.f213291b, (long) jnVar3.f213294e);
                    }
                }
                return false;
            }
        };
    }

    public static final void a(k kVar, int i16, long j16) throws Throwable {
        Throwable rVar;
        t2 t2VarG;
        String str;
        String str2;
        Map mapC;
        String str3 = kVar.f361780b;
        StringBuilder sb6 = new StringBuilder("onFinish: ret=");
        sb6.append(i16);
        sb6.append(", mediaId=");
        sb6.append(kVar.f());
        sb6.append(", file length=");
        sb6.append(j16);
        sb6.append(",onVideoDownloadEnd call is ");
        sb6.append(kVar.f361800v != null);
        m2.j(str3, sb6.toString(), null);
        kVar.f361784f = true;
        kVar.f361785g = i16;
        kVar.f361796r.set(false);
        kVar.f361779a.a();
        if (i16 == 0) {
            kVar.e();
        }
        di5.q qVar = kVar.f361800v;
        if (qVar != null) {
            Long lValueOf = Long.valueOf(kVar.f361801w);
            String strE = kVar.f361779a.e();
            if (strE == null) {
                strE = "";
            }
            qVar.invoke(lValueOf, strE, Boolean.valueOf(i16 == 0));
        }
        kVar.f361800v = null;
        if (i16 == 0) {
            Long l16 = kVar.f361795q;
            if (l16 == null || j16 != l16.longValue()) {
                m2.j(kVar.f361780b, "onFinish, svrLength != completeLength, svrLength = " + kVar.f361795q + " completeLength = " + j16 + ", fix svrLength", null);
                kVar.f361795q = Long.valueOf(j16);
            }
            if (!kVar.f361786h) {
                Iterator it = kVar.f361797s.iterator();
                while (it.hasNext()) {
                    ((c74.a) it.next()).p();
                }
                kotlinx.coroutines.q qVar2 = kVar.f361782d;
                if (qVar2 != null) {
                    ((kotlinx.coroutines.r) qVar2).resumeWith(Result.m311constructorimpl(null));
                }
                kVar.f361782d = null;
            }
            kotlinx.coroutines.q qVar3 = kVar.f361783e;
            if (qVar3 != null) {
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar3).resumeWith(Result.m311constructorimpl(Boolean.valueOf(i16 == 0)));
            }
            kVar.f361783e = null;
            Iterator it5 = kVar.f361797s.iterator();
            while (it5.hasNext()) {
                ((c74.a) it5.next()).f();
            }
            String strE2 = kVar.f361779a.e();
            if (strE2 != null) {
                if (i0.l(strE2, oa.b.ORIGIN, false)) {
                    t2VarG = b3.g(wk5.n0.m0(strE2, oa.b.ORIGIN, strE2));
                    str = ".msg.videomsg.$cdnrawvideourl";
                    str2 = ".msg.videomsg.$cdnrawvideoaeskey";
                } else {
                    t2VarG = b3.g(strE2);
                    str = ".msg.videomsg.$cdnvideourl";
                    str2 = ".msg.videomsg.$aeskey";
                }
                String strG = t2VarG != null ? t2VarG.g() : null;
                if (strG != null && (mapC = da.c(strG, "msg", null)) != null) {
                    u2 u2VarYa = aw0.m2.ya();
                    bv4.m mVarC = n0.c(t0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    u2VarYa.z(t0.G5((t0) mVarC, null, w.f378991s, strE2, false, 8, null), (String) mapC.get(str), (String) mapC.get(str2));
                }
            }
        } else {
            if (i16 == -5103087 || i16 == -5103059) {
                rVar = new r(i16);
            } else if (i16 == -10012 || i16 == -10011) {
                rVar = new s(i16);
            } else {
                rVar = new q(i16, "Unable to download file: code=" + i16);
            }
            if (!kVar.f361786h) {
                kotlinx.coroutines.q qVar4 = kVar.f361782d;
                if (qVar4 != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    ((kotlinx.coroutines.r) qVar4).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(rVar)));
                }
                kVar.f361782d = null;
            }
            kotlinx.coroutines.q qVar5 = kVar.f361783e;
            if (qVar5 != null) {
                Result.Companion companion3 = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar5).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(rVar)));
            }
            kVar.f361783e = null;
            Iterator it6 = kVar.f361797s.iterator();
            while (it6.hasNext()) {
                ((c74.a) it6.next()).q(i16);
            }
            kVar.f361779a.stop();
            t tVar = kVar.f361790l;
            if (tVar != null) {
                tVar.d(kVar.f361779a.c(), kVar.f361779a.g());
            }
        }
        t tVar2 = kVar.f361790l;
        if (tVar2 != null) {
            tVar2.c(kVar.f361779a.c(), i16, kVar.f361779a.g());
        }
    }

    public void b(c74.a reporter) {
        kotlin.jvm.internal.o.g(reporter, "reporter");
        this.f361797s.add(reporter);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof t64.e
            if (r0 == 0) goto L13
            r0 = r5
            t64.e r0 = (t64.e) r0
            int r1 = r0.f361767g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f361767g = r1
            goto L18
        L13:
            t64.e r0 = new t64.e
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f361765e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f361767g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f361764d
            t64.k r0 = (t64.k) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L67
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = r4.f361784f
            if (r5 == 0) goto L45
            int r5 = r4.f361785g
            if (r5 != 0) goto L3f
            goto L40
        L3f:
            r3 = 0
        L40:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L45:
            r0.f361764d = r4
            r0.f361767g = r3
            kotlinx.coroutines.r r5 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r5.<init>(r0, r3)
            r5.j()
            r4.f361783e = r5
            t64.f r0 = new t64.f
            r0.<init>(r4)
            r5.l(r0)
            java.lang.Object r5 = r5.i()
            if (r5 != r1) goto L66
            return r1
        L66:
            r0 = r4
        L67:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r1 = 0
            r0.f361783e = r1
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: t64.k.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof t64.g
            if (r0 == 0) goto L13
            r0 = r6
            t64.g r0 = (t64.g) r0
            int r1 = r0.f361772g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f361772g = r1
            goto L18
        L13:
            t64.g r0 = new t64.g
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f361770e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f361772g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.f361769d
            t64.k r0 = (t64.k) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5e
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.f361786h
            if (r6 == 0) goto L3c
            return r3
        L3c:
            r0.f361769d = r5
            r0.f361772g = r4
            kotlinx.coroutines.r r6 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r6.<init>(r0, r4)
            r6.j()
            r5.f361782d = r6
            t64.h r0 = new t64.h
            r0.<init>(r5)
            r6.l(r0)
            java.lang.Object r6 = r6.i()
            if (r6 != r1) goto L5d
            return r1
        L5d:
            r0 = r5
        L5e:
            com.tencent.mars.cdn.CdnLogic$VideoInfo r6 = (com.tencent.mars.cdn.CdnLogic.VideoInfo) r6
            r0.f361782d = r3
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: t64.k.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e() {
        p pVar = this.f361779a;
        if (s2.b(pVar.j())) {
            m2.j(this.f361780b, "download finish and is hevc need complete " + pVar.e() + " , mediaId=" + f(), null);
            if (b3.J(pVar.e())) {
                Iterator it = this.f361797s.iterator();
                while (it.hasNext()) {
                    ((c74.a) it.next()).y();
                }
            }
        }
    }

    public String f() {
        return this.f361779a.i();
    }

    public long g() {
        Long l16 = this.f361795q;
        return l16 != null ? l16.longValue() : this.f361779a.getLength();
    }

    public boolean h() {
        this.f361779a.a();
        return (this.f361784f && this.f361785g == 0) || this.f361779a.isFinished();
    }

    public boolean i() {
        return this.f361802x && !h() && this.f361779a.h();
    }

    public final synchronized void j(long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        String strK;
        m2.j(this.f361780b, "onMoovReady: offset=" + j16 + ", length=" + j17 + ", mediaId=" + f(), null);
        boolean z16 = true;
        this.f361786h = true;
        kotlinx.coroutines.q qVar = this.f361782d;
        if (qVar != null) {
            qVar.resumeWith(Result.m311constructorimpl(videoInfo));
        }
        this.f361782d = null;
        if (videoInfo == null || (strK = videoInfo.svrFlag) == null) {
            strK = this.f361779a.k();
        }
        this.f361799u = strK;
        Iterator it = this.f361797s.iterator();
        while (it.hasNext()) {
            ((c74.a) it.next()).i(j16, j17);
        }
        String strJ = this.f361779a.j();
        if (strJ != null && strJ.length() != 0) {
            z16 = false;
        }
        if (!z16 && w6.k(strJ)) {
            if (this.f361789k.a(strJ, j16)) {
                t tVar = this.f361790l;
                if (tVar != null) {
                    tVar.e(this.f361779a.c(), j16, j17, this.f361779a.g());
                }
                Iterator it5 = this.f361797s.iterator();
                while (it5.hasNext()) {
                    ((c74.a) it5.next()).r();
                }
            } else {
                Iterator it6 = this.f361797s.iterator();
                while (it6.hasNext()) {
                    ((c74.a) it6.next()).v();
                }
                aw0.m2.ga().n(f(), 0, -1, 0);
                b3.K(this.f361779a.e(), 15);
            }
            return;
        }
        m2.s(this.f361780b, "onMoovReady but file is invalid, seems it has been deleted: path=" + strJ + ", filename=" + this.f361779a.e(), null);
        Iterator it7 = this.f361797s.iterator();
        while (it7.hasNext()) {
            ((c74.a) it7.next()).v();
        }
    }

    public final void k(long j16, long j17) {
        Long lValueOf;
        boolean z16 = f361778z;
        p pVar = this.f361779a;
        if (z16) {
            lValueOf = Long.valueOf((Math.abs(pVar.getLength() - j17) > 16 || pVar.getLength() >= j17) ? j17 : pVar.getLength());
        } else {
            lValueOf = Long.valueOf((pVar.getLength() <= 0 || pVar.getLength() == j17) ? j17 : pVar.getLength());
        }
        this.f361795q = lValueOf;
        this.f361788j = (j16 * 100.0f) / j17;
        m2.j(this.f361780b, pVar.i() + " onProgress: " + j16 + " / " + j17 + " (" + this.f361788j + "%)", null);
        t tVar = this.f361790l;
        if (tVar != null) {
            tVar.a(pVar.c(), j16, j17, pVar.g());
        }
        Iterator it = this.f361797s.iterator();
        while (it.hasNext()) {
            ((c74.a) it.next()).g(j16);
        }
    }

    public final void l() {
        if (!this.f361802x) {
            m2.s(this.f361780b, "downloader hasn't been started, ignore call", null);
            return;
        }
        m2.j(this.f361780b, "pause downloader[" + this.f361801w + "] [" + f() + "]()", null);
        Iterator it = this.f361797s.iterator();
        while (it.hasNext()) {
            ((c74.a) it.next()).s();
        }
        String strF = f();
        if (strF == null || strF.length() == 0) {
            return;
        }
        if (this.f361784f) {
            e();
        }
        if (this.f361788j >= this.f361779a.d() && !this.f361784f) {
            this.f361779a.l();
            Iterator it5 = this.f361797s.iterator();
            while (it5.hasNext()) {
                ((c74.a) it5.next()).n();
            }
            m2.j(this.f361780b, "start complete video, downloaded (" + this.f361788j + ") more than config (" + this.f361779a.d() + ").", null);
        }
        this.f361779a.stop();
    }

    public void m() {
        if (this.f361787i) {
            this.f361796r.set(false);
        }
        m2.j(this.f361780b, "request all mediaId=" + f() + ",continueDownload is " + this.f361787i + ",current flag is " + this.f361796r.get(), null);
        synchronized (this.f361792n) {
            this.f361791m.add("0_-1");
        }
        this.f361781c.post(new j(this));
    }

    public String n() {
        return this.f361779a.j();
    }

    public boolean o() {
        String str = "start(), mediaId=" + f();
        String str2 = this.f361780b;
        m2.j(str2, str, null);
        p pVar = this.f361779a;
        if (!pVar.start()) {
            m2.s(str2, "task is not started successfully", null);
            return false;
        }
        this.f361802x = true;
        alive();
        m2.j(str2, "Start download online video " + f() + '-' + pVar.e(), null);
        Iterator it = this.f361797s.iterator();
        while (it.hasNext()) {
            ((c74.a) it.next()).c();
        }
        o oVarB = pVar.b();
        if (oVarB != null) {
            m2.j(str2, "task is already in progress", null);
            long j16 = oVarB.f361817d;
            if (j16 > 0) {
                j(oVarB.f361816c, j16, null);
            }
            long j17 = oVarB.f361815b;
            if (j17 > 0) {
                k(oVarB.f361814a, j17);
            }
        }
        return true;
    }

    public void p() {
        if (!this.f361802x) {
            m2.s(this.f361780b, "downloader hasn't been started, ignore call", null);
            return;
        }
        m2.j(this.f361780b, "stop downloader[" + this.f361801w + "] [" + f() + "]()", null);
        Iterator it = this.f361797s.iterator();
        while (it.hasNext()) {
            ((c74.a) it.next()).s();
        }
        m2.j(this.f361780b, "reset(), mediaId=" + f(), null);
        synchronized (this.f361792n) {
            this.f361791m.clear();
        }
        if (com.tencent.mm.sdk.event.d.f181880d.b(this.f361803y)) {
            dead();
        }
        this.f361781c.removeCallbacksAndMessages(null);
        di5.q qVar = this.f361800v;
        if (qVar != null) {
            Long lValueOf = Long.valueOf(this.f361801w);
            String strE = this.f361779a.e();
            if (strE == null) {
                strE = "";
            }
            qVar.invoke(lValueOf, strE, Boolean.FALSE);
        }
        this.f361800v = null;
        this.f361796r.set(false);
        kotlinx.coroutines.q qVar2 = this.f361782d;
        if (qVar2 != null) {
            kotlinx.coroutines.p.a(qVar2, null, 1, null);
        }
        this.f361782d = null;
        kotlinx.coroutines.q qVar3 = this.f361783e;
        if (qVar3 != null) {
            kotlinx.coroutines.p.a(qVar3, null, 1, null);
        }
        this.f361783e = null;
        this.f361787i = false;
        String strF = f();
        if (strF == null || strF.length() == 0) {
            return;
        }
        if (this.f361784f) {
            e();
        }
        if (this.f361788j >= this.f361779a.d() && !this.f361784f) {
            this.f361779a.l();
            Iterator it5 = this.f361797s.iterator();
            while (it5.hasNext()) {
                ((c74.a) it5.next()).n();
            }
            m2.j(this.f361780b, "start complete video, downloaded (" + this.f361788j + ") more than config (" + this.f361779a.d() + ").", null);
        }
        this.f361779a.stop();
    }

    public String toString() {
        return "CdnVideoResourceDownloader: mediaId=" + f() + ", savedPath=" + n() + ", moovReady=" + this.f361786h + ", finished=" + this.f361784f + ", totalLength=" + g() + ", started=" + this.f361802x + ", hashCode=" + hashCode();
    }
}
