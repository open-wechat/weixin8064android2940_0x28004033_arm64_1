package om2;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import bv4.n0;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.autogen.mmdata.rpt.VideoCompositionPerformanceStruct;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.f0;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.k0;
import com.tencent.mm.plugin.vlog.model.l0;
import com.tencent.mm.protocal.protobuf.FinderMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import d80.f2;
import dl.bb;
import dl.ha;
import e80.x0;
import e80.y0;
import f12.o2;
import java.util.LinkedList;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import om2.h;
import wq4.c40;
import wq4.d40;
import wq4.h24;
import wq4.q04;
import wq4.rm6;
import wq4.xt2;

/* loaded from: classes13.dex */
public final class h extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final e30 f320959h;

    /* renamed from: i, reason: collision with root package name */
    public final String f320960i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderItem f320961m;

    /* renamed from: n, reason: collision with root package name */
    public f0 f320962n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f320963o;

    /* renamed from: p, reason: collision with root package name */
    public final IListener f320964p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320959h = draftItem;
        this.f320960i = "LogPost.FinderDraftMediaProcessStage";
        this.f320961m = draftItem.y0();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f320964p = new IListener<FinderDraftModifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.draftstage.FinderDraftMediaProcessStage$draftModifyListener$1
            {
                this.__eventId = -881666027;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderDraftModifyEvent event = (FinderDraftModifyEvent) iEvent;
                o.g(event, "event");
                h hVar = this.f122697d;
                bb bbVar = event.f51617g;
                if (!(bbVar != null && bbVar.f212411a == hVar.f320959h.field_localId)) {
                    return false;
                }
                String str = hVar.f320960i;
                StringBuilder sb6 = new StringBuilder("canceled ");
                e30 e30Var = hVar.f320959h;
                sb6.append(e30Var.field_localId);
                sb6.append(", ");
                sb6.append(e30Var.field_objectId);
                sb6.append(", modifyType:");
                sb6.append(bbVar != null ? Integer.valueOf(bbVar.f212412b) : null);
                m2.j(str, sb6.toString(), null);
                hVar.f320963o = true;
                f0 f0Var = hVar.f320962n;
                if (f0Var != null) {
                    f0.b(f0Var, null, 1, null);
                }
                return true;
            }
        };
    }

    @Override // lm2.g
    public int a() {
        return 2;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f320961m.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 20L, 1L);
            }
        }
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f320961m.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 20L, 1L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x0813, code lost:
    
        r3 = new java.lang.StringBuilder("remuxVideo file error: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0818, code lost:
    
        if (r2 == null) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x081a, code lost:
    
        r0 = java.lang.Integer.valueOf(r2.f219710a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0821, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0822, code lost:
    
        r3.append(r0);
        r3.append(' ');
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x082a, code lost:
    
        if (r2 == null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x082c, code lost:
    
        r0 = java.lang.Integer.valueOf(r2.f219711b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0833, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0834, code lost:
    
        r3.append(r0);
        com.tencent.mm.sdk.platformtools.m2.j(r38, r3.toString(), null);
        ((f12.t2) ((jb0.a0) bv4.n0.c(jb0.a0.class))).aa(r1);
        ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).Sa("error", r44, false, r4, r10);
        fk2.k2.G(fk2.k2.f230402a, "andr_Video_Compress_Fail", r14.f320961m, 0, null, 12, null);
        r0 = new om2.c(r12, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x090e, code lost:
    
        r1 = new java.lang.StringBuilder("remuxVideo file error: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0913, code lost:
    
        if (r2 == null) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0915, code lost:
    
        r0 = java.lang.Integer.valueOf(r2.f219710a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x091c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x091d, code lost:
    
        r1.append(r0);
        r1.append(' ');
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0925, code lost:
    
        if (r2 == null) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0927, code lost:
    
        r0 = java.lang.Integer.valueOf(r2.f219711b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x092e, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x092f, code lost:
    
        r1.append(r0);
        com.tencent.mm.sdk.platformtools.m2.j(r11, r1.toString(), null);
        r7 = fk2.k2.f230402a;
        fk2.k2.G(r7, "andr_Video_Compress_Fail", r14.f320961m, 0, null, 12, null);
        ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).Sa("error", r44, false, r4, r10);
        fk2.k2.G(r7, "andr_Video_Compress_Fail", r14.f320961m, 0, null, 12, null);
        r0 = new om2.c(r12, 2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x063f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x09c8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object] */
    @Override // km2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lm2.g j() throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om2.h.j():lm2.g");
    }

    public final oh5.l k(long j16, int i16, String str, VideoTransPara videoTransPara, q04 q04Var, FinderMediaReportObject finderMediaReportObject, int i17) {
        kotlin.jvm.internal.f0 f0Var;
        m2.j(this.f320960i, "remuxComposition outputPath:" + str, null);
        c40 c40Var = (c40) q04Var.getCustom(21);
        if (c40Var == null) {
            c40Var = new c40();
        }
        c40 c40Var2 = c40Var;
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = -1;
        d40 d40Var = c40Var2.f396131i;
        if (d40Var == null) {
            d40Var = new d40();
        }
        d40 d40Var2 = d40Var;
        d40Var2.f397054d = str;
        bv4.m mVarC = n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        d40Var2.f397071x = jb0.v.qg((jb0.v) mVarC, false, 0L, 2, null);
        Object obj = new Object();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        ((o2) ((jb0.v) n0.c(jb0.v.class))).getClass();
        com.tencent.mm.plugin.vlog.model.n nVar = new com.tencent.mm.plugin.vlog.model.n();
        h24 h24Var = (h24) q04Var.getCustom(14);
        nVar.f165611a = h24Var != null ? h24Var.getInteger(7) : 0;
        nVar.f165612b = true;
        if (a20.f118939a.V0()) {
            qm2.e eVar = qm2.e.f338087a;
            long j17 = qm2.e.f338089c;
            if (j17 > 0) {
                videoTransPara.C = (int) ((j17 / 1048576.0f) * 0.38f);
                m2.j(this.f320960i, "ABA finder video maxVideoSize:" + videoTransPara.C, null);
            }
            nVar.h(true, videoTransPara);
        }
        nVar.f165621k = new d(new e0(), this, i16, i17);
        this.f320962n = nVar;
        float fA = f0.a(nVar, c40Var2, false, new e(this, f0Var2, i16, finderMediaReportObject, j16, str, d40Var2, videoTransPara, c40Var2, obj, c0Var), 2, null);
        synchronized (obj) {
            if (c0Var.f292771d) {
                f0Var = f0Var2;
            } else {
                m2.j(this.f320960i, "wait " + i16, null);
                try {
                    obj.wait();
                } catch (InterruptedException unused) {
                    m2.e(this.f320960i, "wait interrupted", null);
                }
                String str2 = this.f320960i;
                StringBuilder sb6 = new StringBuilder("notify ");
                sb6.append(i16);
                sb6.append(", ");
                f0Var = f0Var2;
                sb6.append(f0Var.f292775d);
                m2.j(str2, sb6.toString(), null);
            }
        }
        return new oh5.l(Integer.valueOf(f0Var.f292775d), Float.valueOf(fA));
    }

    public final oh5.l l(long j16, VideoTransPara videoTransPara, q04 q04Var, String str, FinderMediaReportObject finderMediaReportObject, boolean z16, int i16, int i17, VideoCompositionPerformanceStruct videoCompositionPerformanceStruct) {
        Rect rect;
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        kotlin.jvm.internal.f0 f0Var;
        Float f16;
        kotlin.jvm.internal.c0 c0Var;
        LinkedList list;
        int i29;
        int i36;
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 0L, 1L);
        g0Var.B(1719L, 0L, 1L);
        ((ib0.m) ((jb0.u) n0.c(jb0.u.class))).da(z16);
        Object obj = new Object();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        String string = q04Var.getString(0);
        Float fValueOf = Float.valueOf(0.0f);
        if (string == null) {
            return new oh5.l(-1000, fValueOf);
        }
        h24 h24Var = (h24) q04Var.getCustom(14);
        if (h24Var == null) {
            return new oh5.l(Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND), fValueOf);
        }
        Rect rect2 = new Rect();
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        kotlin.jvm.internal.f0 f0Var3 = new kotlin.jvm.internal.f0();
        int i37 = videoTransPara.f66756g;
        x0 x0VarDa = ((f2) ((y0) n0.c(y0.class))).da(string, true);
        bv4.m mVarC = n0.c(jb0.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        l0 l0VarQg = jb0.v.Qg((jb0.v) mVarC, string, false, 2, null);
        i1 i1Var = (i1) l0VarQg;
        i1Var.c(h24Var.getInteger(3));
        i1Var.a(h24Var.getInteger(3));
        k0 k0VarFa = ((o2) ((jb0.v) n0.c(jb0.v.class))).fa(ph5.b0.c(l0VarQg));
        if (x0VarDa != null) {
            int i38 = x0VarDa.f219710a;
            int i39 = x0VarDa.f219711b;
            int i46 = x0VarDa.f219715f;
            if (i46 == 90 || i46 == 270) {
                i39 = i38;
                i38 = i39;
            }
            i1Var.f165553i.f165715d.set(0, 0, i38, i39);
            ((h1) k0VarFa).u(i38, i39);
            rect = rect2;
            rect.set(0, 0, i38, i39);
            FinderMediaReportInfo origin = finderMediaReportObject.getOrigin();
            if (origin == null) {
                i29 = i38;
                i36 = i39;
            } else {
                i29 = i38;
                i36 = i39;
                origin.setVideoDuration((int) x0VarDa.f219713d);
            }
            FinderMediaReportInfo origin2 = finderMediaReportObject.getOrigin();
            if (origin2 != null) {
                origin2.setWidth(x0VarDa.f219710a);
            }
            FinderMediaReportInfo origin3 = finderMediaReportObject.getOrigin();
            if (origin3 != null) {
                origin3.setHeight(x0VarDa.f219711b);
            }
            FinderMediaReportInfo origin4 = finderMediaReportObject.getOrigin();
            if (origin4 != null) {
                origin4.setVideoBitrate(x0VarDa.f219714e);
            }
            FinderMediaReportInfo origin5 = finderMediaReportObject.getOrigin();
            if (origin5 != null) {
                origin5.setAudioBitrate(x0VarDa.f219717h);
            }
            FinderMediaReportInfo origin6 = finderMediaReportObject.getOrigin();
            if (origin6 != null) {
                origin6.setFps((int) x0VarDa.f219712c);
            }
            i19 = i29;
            i26 = i36;
            i18 = 0;
        } else {
            rect = rect2;
            i18 = 0;
            i19 = 0;
            i26 = 0;
        }
        rm6 rm6Var = (rm6) h24Var.getCustom(i18);
        if (rm6Var != null) {
            if (z16) {
                f16 = fValueOf;
                c0Var = c0Var2;
                rect.set(rm6Var.getInteger(i18), rm6Var.getInteger(3), rm6Var.getInteger(2), rm6Var.getInteger(1));
            } else {
                f16 = fValueOf;
                c0Var = c0Var2;
                xt2 xt2Var = (xt2) h24Var.getCustom(1);
                if (xt2Var != null && (list = xt2Var.getList(0)) != null) {
                    Matrix matrix = new Matrix();
                    matrix.setValues(ph5.n0.N0(list));
                    float[] fArr = new float[9];
                    matrix.getValues(fArr);
                    float f17 = fArr[0];
                    float f18 = fArr[3];
                    double dSqrt = (float) Math.sqrt((f17 * f17) + (f18 * f18));
                    if (dSqrt <= 0.0d) {
                        dSqrt = 1.0d;
                    }
                    qm2.e eVar = qm2.e.f338087a;
                    i27 = i19;
                    i28 = i26;
                    int iT = eVar.t((int) Math.floor((rm6Var.getInteger(1) - rm6Var.getInteger(3)) / dSqrt));
                    f0Var = f0Var3;
                    int iT2 = eVar.t((int) Math.floor((rm6Var.getInteger(2) - rm6Var.getInteger(0)) / dSqrt));
                    int iFloor = (int) Math.floor(rm6Var.getInteger(0) / dSqrt);
                    int iFloor2 = (int) Math.floor(rm6Var.getInteger(3) / dSqrt);
                    rect.set(iFloor, iFloor2, iT2 + iFloor, iT + iFloor2);
                }
            }
            i27 = i19;
            i28 = i26;
            f0Var = f0Var3;
        } else {
            i27 = i19;
            i28 = i26;
            f0Var = f0Var3;
            f16 = fValueOf;
            c0Var = c0Var2;
        }
        f0Var2.f292775d = z16 ? h24Var.getInteger(4) : qm2.e.f338087a.t(h24Var.getInteger(4));
        kotlin.jvm.internal.f0 f0Var4 = f0Var;
        f0Var4.f292775d = z16 ? h24Var.getInteger(5) : qm2.e.f338087a.t(h24Var.getInteger(5));
        h1 h1Var = (h1) k0VarFa;
        h1Var.t(rect);
        if (z16) {
            long j17 = qm2.e.f338089c;
            if (j17 > 0) {
                videoTransPara.C = (int) ((j17 / 1048576.0f) * 0.38f);
                m2.j(this.f320960i, "ABA finder video maxVideoSize:" + videoTransPara.C, null);
            }
        }
        com.tencent.mm.plugin.vlog.model.p pVar = (com.tencent.mm.plugin.vlog.model.p) ((o2) ((jb0.v) n0.c(jb0.v.class))).aa(k0VarFa);
        pVar.e(str, videoTransPara, new Size(i27, i28), rect, false, true);
        c40 c40VarF = pVar.f();
        d40 d40Var = c40VarF.f396131i;
        d40Var.f397054d = str;
        d40Var.f397071x = ((o2) ((jb0.v) n0.c(jb0.v.class))).ya(z16, h1Var.g());
        ((o2) ((jb0.v) n0.c(jb0.v.class))).getClass();
        com.tencent.mm.plugin.vlog.model.n nVar = new com.tencent.mm.plugin.vlog.model.n();
        ((jb0.a0) n0.c(jb0.a0.class)).getClass();
        nVar.f165613c = 2;
        h24 h24Var2 = (h24) q04Var.getCustom(14);
        nVar.f165611a = h24Var2 != null ? h24Var2.getInteger(7) : 0;
        nVar.h(true, videoTransPara);
        nVar.f165621k = new f(new e0(), this, i16, i17);
        kotlin.jvm.internal.f0 f0Var5 = new kotlin.jvm.internal.f0();
        f0Var5.f292775d = -1;
        this.f320962n = nVar;
        Float f19 = f16;
        kotlin.jvm.internal.c0 c0Var3 = c0Var;
        f0.a(nVar, c40VarF, false, new g(this, f0Var5, finderMediaReportObject, j16, str, z16, f0Var2, f0Var4, videoTransPara, obj, c0Var3), 2, null);
        synchronized (obj) {
            if (!c0Var3.f292771d) {
                m2.j(this.f320960i, "wait longvideo", null);
                try {
                    obj.wait();
                } catch (InterruptedException unused) {
                    m2.e(this.f320960i, "wait interrupted", null);
                }
                m2.j(this.f320960i, "notify longvideo, " + f0Var5.f292775d, null);
            }
        }
        return new oh5.l(Integer.valueOf(f0Var5.f292775d), f19);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0345  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(com.tencent.mm.modelcontrol.VideoTransPara r23, wq4.q04 r24, java.lang.String r25, wq4.q04 r26, int r27, com.tencent.mm.protocal.protobuf.FinderMediaReportObject r28, float r29, float r30, boolean r31) throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1133
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: om2.h.m(com.tencent.mm.modelcontrol.VideoTransPara, wq4.q04, java.lang.String, wq4.q04, int, com.tencent.mm.protocal.protobuf.FinderMediaReportObject, float, float, boolean):void");
    }

    public final void n(float f16) {
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        int i16 = (int) (45 * f16);
        StringBuilder sb6 = new StringBuilder("feed ");
        e30 e30Var = this.f320959h;
        sb6.append(e30Var.field_localId);
        sb6.append(" updateProgress  ");
        sb6.append(f16);
        sb6.append(", ");
        sb6.append(i16);
        m2.j(this.f320960i, sb6.toString(), null);
        FinderItem finderItem = this.f320961m;
        if (finderItem.getPostInfo().getInteger(4) < i16) {
            finderItem.getPostInfo().set(4, Integer.valueOf(i16));
            dl2.n.f214857a.b(e30Var);
        }
        FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
        long j16 = e30Var.field_localId;
        ha haVar = feedPostProgressEvent.f51597g;
        haVar.f213014a = j16;
        haVar.f213015b = finderItem.getPostInfo().getInteger(4);
        feedPostProgressEvent.e();
    }
}
