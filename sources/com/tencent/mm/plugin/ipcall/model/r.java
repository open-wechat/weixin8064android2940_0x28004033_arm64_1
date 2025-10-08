package com.tencent.mm.plugin.ipcall.model;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.network.s0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.sdk.platformtools.a3;
import nt0.n8;
import od4.k0;
import rg0.j1;

@cv4.b
/* loaded from: classes13.dex */
public class r extends w {

    /* renamed from: g */
    public uy2.d f134036g;

    /* renamed from: m */
    public bz2.d f134039m;

    /* renamed from: n */
    public bz2.m f134040n;

    /* renamed from: o */
    public bz2.k f134041o;

    /* renamed from: p */
    public bz2.h f134042p;

    /* renamed from: q */
    public k0 f134043q;

    /* renamed from: r */
    public od4.c f134044r;

    /* renamed from: d */
    public final p f134033d = new p();

    /* renamed from: e */
    public vy2.c f134034e = null;

    /* renamed from: f */
    public final vy2.d f134035f = new vy2.d();

    /* renamed from: h */
    public final m f134037h = new m();

    /* renamed from: i */
    public final com.tencent.mm.plugin.ipcall.j f134038i = new com.tencent.mm.plugin.ipcall.j();

    public static bz2.m Ba() {
        j1.b().c();
        if (fa().f134040n == null) {
            fa().f134040n = new bz2.m(n8.b().t());
        }
        return fa().f134040n;
    }

    public static vy2.d Ca() {
        return fa().f134035f;
    }

    public static k0 Fa() {
        if (fa().f134043q == null) {
            fa().f134043q = new k0(a3.f181960a);
        }
        return fa().f134043q;
    }

    public static m Ia() {
        return fa().f134037h;
    }

    public static p Ka() {
        return fa().f134033d;
    }

    public static bz2.d aa() {
        j1.b().c();
        if (fa().f134039m == null) {
            fa().f134039m = new bz2.d(n8.b().t());
        }
        return fa().f134039m;
    }

    public static sy2.b da() {
        uy2.d dVar = fa().f134036g;
        if (dVar != null) {
            return dVar.f376886b;
        }
        return null;
    }

    public static r fa() {
        return (r) n0.c(r.class);
    }

    public static uy2.d ga() {
        return fa().f134036g;
    }

    public static vy2.c ma() {
        if (fa().f134034e == null) {
            synchronized (fa()) {
                if (fa().f134034e == null) {
                    fa().f134034e = new vy2.c();
                }
            }
        }
        return fa().f134034e;
    }

    public static bz2.h sa() {
        j1.b().c();
        if (fa().f134042p == null) {
            fa().f134042p = new bz2.h(n8.b().t());
        }
        return fa().f134042p;
    }

    public static bz2.k ya() {
        j1.b().c();
        if (fa().f134041o == null) {
            fa().f134041o = new bz2.k(n8.b().t());
        }
        return fa().f134041o;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        p pVar = this.f134033d;
        az2.d dVar = pVar.f134020m;
        dVar.f();
        az2.i iVar = pVar.f134021n;
        iVar.f();
        az2.a aVar = pVar.f134022o;
        aVar.f();
        az2.h hVar = pVar.f134023p;
        hVar.f();
        az2.c cVar = pVar.f134024q;
        cVar.f();
        az2.e eVar = pVar.f134025r;
        eVar.f();
        pVar.f134026s.f();
        az2.f fVar = pVar.f134027t;
        fVar.f();
        dVar.f368056d = pVar;
        aVar.f368056d = pVar;
        hVar.f368056d = pVar;
        eVar.f368056d = pVar;
        fVar.f368056d = pVar;
        iVar.f368062h = pVar;
        cVar.f368062h = pVar;
        s0 s0Var = pVar.f134032y;
        j1.i();
        j1.n().a(s0Var);
        i.f133999a.alive();
        k.a().f134007f.alive();
        if (l.f134008c == null) {
            l.f134008c = new l();
        }
        l.f134008c.f134010b.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        if (this.f134037h.d()) {
            this.f134038i.l(0, 0);
        }
        p pVar = this.f134033d;
        pVar.f134020m.c();
        pVar.f134021n.c();
        pVar.f134022o.c();
        pVar.f134023p.c();
        pVar.f134024q.c();
        pVar.f134026s.c();
        s0 s0Var = pVar.f134032y;
        j1.i();
        j1.n().d(s0Var);
        i.f133999a.dead();
        k kVarA = k.a();
        kVarA.getClass();
        n8.e().s(e0.CTRL_INDEX, kVarA);
        n8.e().s(160, kVarA);
        kVarA.f134007f.dead();
        if (l.f134008c == null) {
            l.f134008c = new l();
        }
        l.f134008c.f134010b.dead();
    }
}
