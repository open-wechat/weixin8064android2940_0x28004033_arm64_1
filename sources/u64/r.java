package u64;

import android.content.res.AssetManager;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.tav.decoder.logger.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import o65.i0;
import ph5.n0;
import rd5.t0;
import wm4.f2;
import wm4.g2;

/* loaded from: classes13.dex */
public final class r {
    public static final long C;
    public static final String D;
    public static final long E;
    public long A;
    public final x64.e B;

    /* renamed from: a */
    public u f370346a;

    /* renamed from: b */
    public d74.u f370347b;

    /* renamed from: c */
    public boolean f370348c;

    /* renamed from: d */
    public di5.a f370349d;

    /* renamed from: e */
    public di5.p f370350e;

    /* renamed from: f */
    public di5.a f370351f;

    /* renamed from: g */
    public final String f370352g = "MicroMsg.MultiMediaEffectController@" + hashCode();

    /* renamed from: h */
    public final i0 f370353h;

    /* renamed from: i */
    public int f370354i;

    /* renamed from: j */
    public int f370355j;

    /* renamed from: k */
    public final ConcurrentLinkedDeque f370356k;

    /* renamed from: l */
    public final ConcurrentLinkedDeque f370357l;

    /* renamed from: m */
    public final ConcurrentLinkedDeque f370358m;

    /* renamed from: n */
    public t f370359n;

    /* renamed from: o */
    public final ArrayList f370360o;

    /* renamed from: p */
    public volatile e f370361p;

    /* renamed from: q */
    public volatile long f370362q;

    /* renamed from: r */
    public boolean f370363r;

    /* renamed from: s */
    public boolean f370364s;

    /* renamed from: t */
    public de5.c f370365t;

    /* renamed from: u */
    public long f370366u;

    /* renamed from: v */
    public volatile long f370367v;

    /* renamed from: w */
    public volatile long f370368w;

    /* renamed from: x */
    public volatile long f370369x;

    /* renamed from: y */
    public SurfaceTexture f370370y;

    /* renamed from: z */
    public boolean f370371z;

    static {
        Logger.setLogProxy(new f2());
        Logger.setLevel(2);
        r65.b.f342889a = new g2();
        C = 500L;
        D = "pag/overlap.pag";
        E = 33L;
    }

    public r() {
        i0 i0Var = new i0();
        this.f370353h = i0Var;
        this.f370356k = new ConcurrentLinkedDeque();
        this.f370357l = new ConcurrentLinkedDeque();
        this.f370358m = new ConcurrentLinkedDeque();
        this.f370360o = new ArrayList();
        this.f370361p = e.f370292d;
        this.f370366u = -1L;
        this.f370367v = -1L;
        this.f370368w = -1L;
        this.f370369x = -1L;
        this.B = new x64.e();
        i0Var.i(0, 0);
        i0Var.d();
        i0Var.f316972q = new d(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int a(u64.r r7, v64.a r8) {
        /*
            u64.t r7 = r7.f370359n
            if (r7 == 0) goto L82
            java.util.ArrayList r7 = r7.f370380a
            if (r7 != 0) goto La
            goto L82
        La:
            java.util.Iterator r7 = r7.iterator()
            r0 = 0
            r1 = r0
        L10:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L82
            java.lang.Object r2 = r7.next()
            u64.s r2 = (u64.s) r2
            r64.a r3 = r2.f370379h
            r4 = 0
            if (r3 == 0) goto L24
            java.lang.String r3 = r3.f342883s
            goto L25
        L24:
            r3 = r4
        L25:
            u64.s r5 = r8.f379451h
            if (r5 == 0) goto L30
            r64.a r5 = r5.f370379h
            if (r5 == 0) goto L30
            java.lang.String r5 = r5.f342883s
            goto L31
        L30:
            r5 = r4
        L31:
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 == 0) goto L7b
            r64.a r3 = r2.f370379h
            if (r3 == 0) goto L42
            long r5 = r3.f342878n
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            goto L43
        L42:
            r3 = r4
        L43:
            u64.s r5 = r8.f379451h
            if (r5 == 0) goto L52
            r64.a r5 = r5.f370379h
            if (r5 == 0) goto L52
            long r5 = r5.f342878n
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            goto L53
        L52:
            r5 = r4
        L53:
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 == 0) goto L7b
            r64.a r2 = r2.f370379h
            if (r2 == 0) goto L64
            long r2 = r2.f342879o
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L65
        L64:
            r2 = r4
        L65:
            u64.s r3 = r8.f379451h
            if (r3 == 0) goto L73
            r64.a r3 = r3.f370379h
            if (r3 == 0) goto L73
            long r3 = r3.f342879o
            java.lang.Long r4 = java.lang.Long.valueOf(r3)
        L73:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r4)
            if (r2 == 0) goto L7b
            r2 = 1
            goto L7c
        L7b:
            r2 = r0
        L7c:
            if (r2 == 0) goto L7f
            goto L83
        L7f:
            int r1 = r1 + 1
            goto L10
        L82:
            r1 = -1
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u64.r.a(u64.r, v64.a):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v64.a b(s sVar, boolean z16) {
        v64.n nVar;
        r64.a aVar = sVar.f370379h;
        if (aVar == null) {
            return null;
        }
        int iOrdinal = sVar.f370372a.ordinal();
        String str = this.f370352g;
        if (iOrdinal == 1) {
            v64.n nVar2 = new v64.n();
            nVar2.m(this.f370354i, this.f370355j);
            String str2 = nVar2.f379478k;
            m2.j(str2, "setMediaInfo:" + aVar, null);
            nVar2.f379480m = aVar;
            String path = aVar.f342884t;
            kotlin.jvm.internal.o.f(path, "path");
            String url = aVar.f342885u;
            kotlin.jvm.internal.o.f(url, "url");
            String str3 = aVar.f342868d;
            String str4 = aVar.f342867c;
            m2.j(str2, "setImagePath:" + path + ", url:" + url, null);
            nVar2.f379481n = path;
            nVar2.f379482o = url;
            nVar2.f379483p = str3;
            nVar2.f379484q = str4;
            nVar = nVar2;
        } else if (iOrdinal != 2) {
            m2.e(str, "unknown track type!", null);
            nVar = null;
        } else {
            v64.x xVar = new v64.x();
            int i16 = this.f370354i;
            int i17 = this.f370355j;
            xVar.f379444a = i16;
            xVar.f379445b = i17;
            String str5 = xVar.f379507k;
            m2.j(str5, "setMediaInfo:" + aVar, null);
            y64.v vVar = xVar.f379508l;
            vVar.B(aVar);
            xVar.f379514r = aVar.f342871g;
            if (aVar instanceof x64.f) {
                float f16 = ((x64.f) aVar).f421148y;
                if (f16 > 0.0f) {
                    m2.j(str5, "setPlayRate:" + f16, null);
                    y64.c cVar = vVar.f432460c;
                    if (cVar != null) {
                        cVar.setPlaySpeedRatio(f16);
                    }
                }
            }
            xVar.j(aVar.f342876l);
            nVar = xVar;
        }
        if (nVar != null) {
            nVar.f379451h = sVar;
            long j16 = sVar.f370375d;
            if (j16 >= 0) {
                long j17 = sVar.f370376e;
                if (j17 > 0) {
                    nVar.l(j16, j17);
                }
            }
            long j18 = sVar.f370373b;
            long j19 = sVar.f370374c;
            nVar.f379446c = j18;
            nVar.f379447d = j19;
            nVar.j(aVar.f342876l);
            nVar.k(this.f370363r);
            if (z16) {
                nVar.f();
            }
            m2.j(str, "setupPlayer:" + nVar, null);
            nVar.f379448e = new l(this);
            nVar.f379449f = new m(this);
            nVar.f379450g = n.f370341d;
        }
        return nVar;
    }

    public final void c() {
        m2.j(this.f370352g, "pause, current status:" + this.f370361p + ", playingPlayers.size:" + this.f370356k.size(), null);
        if (this.f370356k.isEmpty()) {
            return;
        }
        ((v64.a) this.f370356k.getFirst()).e();
        this.f370361p = e.f370294f;
        u uVar = this.f370346a;
        if (uVar != null) {
            uVar.onPause();
        }
        m();
    }

    public final void d(int i16) {
        Object next;
        r64.a aVar;
        t tVar = this.f370359n;
        if (tVar == null) {
            return;
        }
        ArrayList arrayList = tVar.f370380a;
        if (i16 >= arrayList.size()) {
            return;
        }
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        s sVar = (s) obj;
        r64.a aVar2 = sVar.f370379h;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f370358m;
        Iterator it = concurrentLinkedDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            s sVar2 = ((v64.a) next).f379451h;
            if (kotlin.jvm.internal.o.b((sVar2 == null || (aVar = sVar2.f370379h) == null) ? null : aVar.f342883s, aVar2 != null ? aVar2.f342883s : null)) {
                break;
            }
        }
        v64.a aVar3 = (v64.a) next;
        boolean z16 = true;
        ConcurrentLinkedDeque concurrentLinkedDeque2 = this.f370357l;
        if (aVar3 != null) {
            concurrentLinkedDeque.remove(aVar3);
            concurrentLinkedDeque2.add(aVar3);
        } else {
            v64.a aVarB = b(sVar, true);
            if (aVarB == null) {
                return;
            }
            concurrentLinkedDeque2.add(aVarB);
            z16 = false;
        }
        StringBuilder sb6 = new StringBuilder("preloadMedia, pendingPlayers.size:");
        sb6.append(concurrentLinkedDeque2.size());
        sb6.append(", nextMediaIndex:");
        sb6.append(i16);
        sb6.append(", mediaId:");
        sb6.append(aVar2 != null ? aVar2.f342883s : null);
        sb6.append(", fromFreePlayer:");
        sb6.append(z16);
        sb6.append(", freePlayers.size:");
        sb6.append(concurrentLinkedDeque.size());
        m2.j(this.f370352g, sb6.toString(), null);
    }

    public final synchronized void e() {
        for (v64.a aVar : this.f370356k) {
            aVar.o();
            aVar.g();
            this.f370353h.j(aVar.f379452i);
        }
        Iterator it = this.f370358m.iterator();
        while (it.hasNext()) {
            ((v64.a) it.next()).g();
        }
        Iterator it5 = this.f370357l.iterator();
        while (it5.hasNext()) {
            ((v64.a) it5.next()).g();
        }
        this.f370356k.clear();
        this.f370357l.clear();
        this.f370358m.clear();
    }

    public final void f(long j16) {
        ArrayList arrayList;
        Object objPrevious;
        ArrayList arrayList2;
        String str = this.f370352g;
        StringBuilder sb6 = new StringBuilder("seekTo:");
        sb6.append(j16);
        sb6.append(", renderPts:");
        sb6.append(this.f370362q);
        sb6.append(", playingPlayers.size:");
        sb6.append(this.f370356k.size());
        sb6.append(", status:");
        sb6.append(this.f370361p);
        sb6.append(", trackList.size:");
        t tVar = this.f370359n;
        sb6.append((tVar == null || (arrayList2 = tVar.f370380a) == null) ? null : Integer.valueOf(arrayList2.size()));
        m2.o(str, sb6.toString(), new Object[0]);
        t tVar2 = this.f370359n;
        if (tVar2 == null || (arrayList = tVar2.f370380a) == null) {
            return;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            s sVar = (s) objPrevious;
            if (j16 <= sVar.f370374c && sVar.f370373b <= j16) {
                break;
            }
        }
        s sVar2 = (s) objPrevious;
        if (sVar2 == null) {
            return;
        }
        long j17 = (j16 - sVar2.f370373b) + sVar2.f370375d;
        m2.j(this.f370352g, "found seek target track:" + sVar2 + ", trackSeekTime:" + j17 + ", trackStartTimeMs:" + sVar2.f370375d, null);
        this.f370369x = j16;
        g(sVar2, j17);
    }

    public final void g(s sVar, long j16) {
        m();
        v64.a aVar = (v64.a) n0.W(this.f370356k);
        this.f370361p = e.f370296h;
        if (aVar == null || !kotlin.jvm.internal.o.b(aVar.f379451h, sVar)) {
            e();
            v64.a aVarB = b(sVar, true);
            if (aVarB == null) {
                return;
            }
            aVarB.n();
            r64.a aVar2 = sVar.f370379h;
            if ((aVar2 == null || aVar2.f342877m) ? false : true) {
                aVarB.i(j16, null);
            }
            this.f370356k.add(aVarB);
            String str = this.f370352g;
            StringBuilder sb6 = new StringBuilder("seekTo create new player, trackSeekTime:");
            sb6.append(j16);
            sb6.append(", playingPlayers.size:");
            sb6.append(this.f370356k.size());
            sb6.append(", defaultVideo:");
            r64.a aVar3 = sVar.f370379h;
            sb6.append(aVar3 != null ? Boolean.valueOf(aVar3.f342877m) : null);
            m2.j(str, sb6.toString(), null);
            return;
        }
        String str2 = this.f370352g;
        StringBuilder sb7 = new StringBuilder("seekTo locate to first playing player, trackSeekTime:");
        sb7.append(j16);
        sb7.append(", isStarted:");
        sb7.append(aVar.c());
        sb7.append(", isPlaying:");
        sb7.append(aVar.a());
        sb7.append(", defaultVideo:");
        r64.a aVar4 = sVar.f370379h;
        sb7.append(aVar4 != null ? Boolean.valueOf(aVar4.f342877m) : null);
        m2.j(str2, sb7.toString(), null);
        r64.a aVar5 = sVar.f370379h;
        if ((aVar5 == null || aVar5.f342877m) ? false : true) {
            aVar.i(j16, new j(this, j16, aVar));
        } else {
            this.f370361p = e.f370293e;
            l();
        }
        if (aVar.c()) {
            return;
        }
        this.f370361p = e.f370293e;
        if (aVar.b()) {
            aVar.h();
        } else {
            aVar.n();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x032b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(java.util.List r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u64.r.h(java.util.List, boolean):void");
    }

    public final void i(int i16, int i17) {
        m2.j(this.f370352g, "setSize:[" + i16 + ',' + i17 + ']', null);
        this.f370353h.i(i16, i17);
        this.f370354i = i16;
        this.f370355j = i17;
        Iterator it = this.f370356k.iterator();
        while (it.hasNext()) {
            ((v64.a) it.next()).m(i16, i17);
        }
        Iterator it5 = this.f370357l.iterator();
        while (it5.hasNext()) {
            ((v64.a) it5.next()).m(i16, i17);
        }
    }

    public final void j(s sVar, s sVar2) {
        i0 i0Var = this.f370353h;
        EffectManager effectManager = i0Var.f316957b;
        l65.o oVar = sVar.f370378g;
        if (oVar.a()) {
            if (oVar.f296217b == null) {
                boolean zK = w6.k(oVar.f296216a);
                ra5.k kVar = ra5.k.PAGTransitionEffect;
                if (zK) {
                    oVar.f296217b = effectManager.i(kVar, oVar.f296216a);
                } else {
                    EffectManager effectManager2 = i0Var.f316957b;
                    AssetManager assets = a3.f181960a.getAssets();
                    kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                    oVar.f296217b = effectManager2.h(kVar, assets, D);
                }
            }
            long j16 = sVar.f370374c;
            long j17 = sVar2.f370378g.f296218c + j16;
            if (j16 > 0 && j17 > 0) {
                ra5.y yVar = oVar.f296217b;
                if (yVar != null) {
                    yVar.b(j16, j17);
                }
                effectManager.c(oVar.f296217b);
            }
            StringBuilder sb6 = new StringBuilder("set track transition time range:[");
            sb6.append(j16);
            sb6.append(',');
            sb6.append(j17);
            sb6.append("], effect:");
            ra5.y yVar2 = oVar.f296217b;
            sb6.append(yVar2 != null ? Long.valueOf(yVar2.f343884a) : null);
            m2.j(this.f370352g, sb6.toString(), null);
        }
    }

    public final void k() {
        u uVar;
        m2.j(this.f370352g, "start, current status:" + this.f370361p + ", playingPlayers.size:" + this.f370356k.size() + ", pendingPlayers.size:" + this.f370357l.size(), null);
        if (this.f370360o.isEmpty()) {
            m2.e(this.f370352g, "start ignore not set mediaList", null);
            return;
        }
        e eVar = this.f370361p;
        e eVar2 = e.f370293e;
        if (eVar != eVar2) {
            boolean z16 = !this.f370356k.isEmpty();
            if (this.f370356k.isEmpty()) {
                this.f370362q = 0L;
                if (this.f370357l.isEmpty()) {
                    d(0);
                }
                this.f370356k.add((v64.a) this.f370357l.removeFirst());
            }
            if (this.f370356k.isEmpty()) {
                m2.e(this.f370352g, "start error playingPlayers is empty", null);
            }
            this.f370361p = eVar2;
            ((v64.a) n0.U(this.f370356k)).n();
            if (z16 && (uVar = this.f370346a) != null) {
                uVar.onResume();
            }
            m2.j(this.f370352g, "start finished, playingPlayers.size:" + this.f370356k.size(), null);
            if (this.f370367v > 0) {
                m2.j(this.f370352g, "start finished seekTo playRange start:" + this.f370367v, null);
                f(this.f370367v);
            }
            boolean z17 = x8.f182599a;
            this.A = SystemClock.elapsedRealtime();
            this.f370371z = false;
        }
        x64.e eVar3 = this.B;
        eVar3.getClass();
        boolean z18 = x8.f182599a;
        eVar3.f421144b = SystemClock.elapsedRealtime();
    }

    public final synchronized void l() {
        m2.j(this.f370352g, "startProgressUpdate " + this.f370361p, null);
        if (this.f370365t != null) {
            return;
        }
        o oVar = new o(this);
        if (this.f370361p == e.f370294f) {
            oVar.run();
        } else {
            this.f370365t = ((t0) t0.f344539d).d(oVar, 0L, E);
        }
        this.f370366u = -1L;
        m2.j(this.f370352g, "do startProgressUpdate", null);
    }

    public final void m() {
        m2.j(this.f370352g, "stopProgressUpdate", null);
        de5.c cVar = this.f370365t;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f370365t = null;
    }
}
