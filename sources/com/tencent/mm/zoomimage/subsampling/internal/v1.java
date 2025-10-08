package com.tencent.mm.zoomimage.subsampling.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;

/* loaded from: classes14.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final wa5.k f201746a;

    /* renamed from: b, reason: collision with root package name */
    public final va5.k f201747b;

    /* renamed from: c, reason: collision with root package name */
    public final v0 f201748c;

    /* renamed from: d, reason: collision with root package name */
    public final w0 f201749d;

    /* renamed from: e, reason: collision with root package name */
    public final va5.c f201750e;

    /* renamed from: f, reason: collision with root package name */
    public final long f201751f;

    /* renamed from: g, reason: collision with root package name */
    public final long f201752g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f201753h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f201754i;

    /* renamed from: j, reason: collision with root package name */
    public final di5.l f201755j;

    /* renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.o0 f201756k;

    /* renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f201757l;

    /* renamed from: m, reason: collision with root package name */
    public Float f201758m;

    /* renamed from: n, reason: collision with root package name */
    public int f201759n;

    /* renamed from: o, reason: collision with root package name */
    public wa5.e f201760o;

    /* renamed from: p, reason: collision with root package name */
    public q2 f201761p;

    /* renamed from: q, reason: collision with root package name */
    public int f201762q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f201763r;

    /* renamed from: s, reason: collision with root package name */
    public va5.n f201764s;

    /* renamed from: t, reason: collision with root package name */
    public final List f201765t;

    /* renamed from: u, reason: collision with root package name */
    public int f201766u;

    /* renamed from: v, reason: collision with root package name */
    public wa5.e f201767v;

    /* renamed from: w, reason: collision with root package name */
    public List f201768w;

    /* renamed from: x, reason: collision with root package name */
    public List f201769x;

    public v1(wa5.k logger, va5.k subsamplingImage, v0 tileDecoder, x0 x0Var, w0 tileImageCacheHelper, va5.c imageInfo, long j16, long j17, di5.l onTileChanged, di5.l onSampleSizeChanged, di5.l onImageLoadRectChanged, kotlin.jvm.internal.i iVar) {
        long jA;
        long j18 = j17;
        kotlin.jvm.internal.o.g(logger, "logger");
        kotlin.jvm.internal.o.g(subsamplingImage, "subsamplingImage");
        kotlin.jvm.internal.o.g(tileDecoder, "tileDecoder");
        kotlin.jvm.internal.o.g(tileImageCacheHelper, "tileImageCacheHelper");
        kotlin.jvm.internal.o.g(imageInfo, "imageInfo");
        kotlin.jvm.internal.o.g(onTileChanged, "onTileChanged");
        kotlin.jvm.internal.o.g(onSampleSizeChanged, "onSampleSizeChanged");
        kotlin.jvm.internal.o.g(onImageLoadRectChanged, "onImageLoadRectChanged");
        this.f201746a = logger;
        this.f201747b = subsamplingImage;
        this.f201748c = tileDecoder;
        this.f201749d = tileImageCacheHelper;
        this.f201750e = imageInfo;
        this.f201751f = j16;
        this.f201752g = j18;
        this.f201753h = onTileChanged;
        this.f201754i = onSampleSizeChanged;
        this.f201755j = onImageLoadRectChanged;
        this.f201756k = kotlinx.coroutines.p1.f293216c.y(2);
        this.f201757l = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(kotlinx.coroutines.internal.b0.f293133a));
        this.f201762q = 39;
        this.f201764s = va5.n.f380724b;
        this.f201767v = wa5.e.f390233e;
        ph5.p0 p0Var = ph5.p0.f327427d;
        this.f201768w = p0Var;
        this.f201769x = p0Var;
        long j19 = imageInfo.f380701a;
        int iA = x1.a(j19, j16, 1.0f);
        ArrayList arrayList = new ArrayList();
        char c16 = ' ';
        int i16 = (int) (j19 >> 32);
        if (i16 > wa5.g.b(j19)) {
            int iB = fi5.d.b((wa5.g.b(j19) / i16) * 50);
            jA = wa5.d.a(50, iB < 1 ? 1 : iB);
        } else {
            int iB2 = fi5.d.b((i16 / wa5.g.b(j19)) * 50);
            jA = wa5.d.a(iB2 < 1 ? 1 : iB2, 50);
        }
        int i17 = 1;
        while (true) {
            int i18 = wa5.g.f390239c;
            float f16 = i16;
            float f17 = i17;
            long j26 = j19;
            int iCeil = (int) Math.ceil((f16 / f17) / ((int) (j18 >> c16)));
            int iCeil2 = (int) Math.ceil((wa5.g.b(j26) / f17) / wa5.g.b(j17));
            long jA2 = wa5.d.a(iCeil < 1 ? 1 : iCeil, iCeil2 < 1 ? 1 : iCeil2);
            int i19 = (int) (jA2 >> c16);
            int i26 = (int) (jA >> c16);
            i19 = i19 > i26 ? i26 : i19;
            int iA2 = wa5.c.a(jA2);
            int iA3 = wa5.c.a(jA);
            long jA3 = wa5.d.a(i19, iA2 > iA3 ? iA3 : iA2);
            int i27 = (int) (jA3 >> c16);
            int iF = ji5.p.f((int) Math.ceil(f16 / i27), 1, i16);
            int iF2 = ji5.p.f((int) Math.ceil(wa5.g.b(j26) / wa5.c.a(jA3)), 1, wa5.g.b(j26));
            ArrayList arrayList2 = new ArrayList(wa5.c.a(jA3) * i27);
            int iA4 = wa5.c.a(jA3);
            for (int i28 = 0; i28 < iA4; i28++) {
                int i29 = 0;
                while (i29 < i27) {
                    long jA4 = wa5.d.a(i29, i28);
                    long j27 = jA;
                    int i36 = i29 * iF;
                    int i37 = iA4;
                    int i38 = i28 * iF2;
                    i29++;
                    int i39 = i29 * iF;
                    i39 = i39 > i16 ? i16 : i39;
                    int i46 = i16;
                    int i47 = (i28 + 1) * iF2;
                    int i48 = iF2;
                    int iB3 = wa5.g.b(j26);
                    if (i47 > iB3) {
                        i47 = iB3;
                    }
                    arrayList2.add(new va5.m(jA4, new wa5.e(i36, i38, i39, i47), i17, null));
                    iA4 = i37;
                    i16 = i46;
                    jA = j27;
                    iF2 = i48;
                }
            }
            int i49 = i16;
            long j28 = jA;
            arrayList.add(new va5.i(i17, arrayList2));
            i17 *= 2;
            if (i27 * wa5.c.a(jA3) <= 1) {
                break;
            }
            j18 = j17;
            i16 = i49;
            jA = j28;
            c16 = ' ';
            j19 = j26;
        }
        List listD0 = ph5.n0.D0(arrayList, w1.f201774d);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listD0) {
            if (((va5.i) obj).f380707a <= iA) {
                arrayList3.add(obj);
            }
        }
        this.f201765t = arrayList3;
        this.f201746a.d(new y0(this, iA));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            this.f201746a.d(new a1((va5.i) it.next(), this));
        }
    }

    public final void a(String caller) throws Throwable {
        kotlin.jvm.internal.o.g(caller, "caller");
        q2 q2Var = this.f201761p;
        wa5.k kVar = this.f201746a;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            kVar.a(new b1(caller, this));
            ((b3) q2Var).b(d2.a("clean:".concat(caller), null));
            this.f201761p = null;
        }
        if (this.f201766u != 0) {
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            Iterator it = ((ArrayList) this.f201765t).iterator();
            while (it.hasNext()) {
                f0Var.f292775d += c(((va5.i) it.next()).f380708b, true);
            }
            kVar.a(new c1(caller, f0Var, this));
            if (f0Var.f292775d > 0) {
                d("clean:".concat(caller));
            }
        }
    }

    public final boolean b(va5.m mVar, boolean z16) {
        if (mVar.f380722g == 0) {
            return false;
        }
        mVar.f380722g = 0;
        q2 q2Var = mVar.f380719d;
        if (q2Var != null && q2Var.a()) {
            o2.a(q2Var, null, 1, null);
            mVar.f380719d = null;
        }
        if (mVar.f380720e != null) {
            this.f201746a.d(new d1(mVar, this));
            mVar.a();
        }
        if (!z16) {
            d("freeTile");
        }
        return true;
    }

    public final int c(List list, boolean z16) {
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (b((va5.m) it.next(), z16)) {
                i16++;
            }
        }
        if (!z16 && i16 > 0) {
            d("freeTiles");
        }
        return i16;
    }

    public final void d(String str) {
        q2 q2Var = this.f201761p;
        boolean z16 = false;
        if (q2Var != null && q2Var.a()) {
            z16 = true;
        }
        wa5.k kVar = this.f201746a;
        if (z16) {
            kVar.d(new q1(str, this));
        } else {
            kVar.d(new r1(str, this));
            this.f201761p = kotlinx.coroutines.l.d(this.f201757l, null, null, new u1(this, str, null), 3, null);
        }
    }
}
