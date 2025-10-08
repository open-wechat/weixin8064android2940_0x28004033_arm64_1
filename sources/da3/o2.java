package da3;

import android.content.Context;

@cv4.b(dependencies = {t93.e.class, gw1.i.class})
/* loaded from: classes9.dex */
public class o2 extends bv4.w implements u93.e {

    /* renamed from: d */
    public ia3.b f209494d;

    /* renamed from: e */
    public ia3.d f209495e;

    public static o2 aa() {
        return (o2) bv4.n0.c(o2.class);
    }

    public static ia3.b da() {
        if (aa().f209494d == null) {
            aa().f209494d = new ia3.b(rg0.j1.u().f345459f);
        }
        return aa().f209494d;
    }

    public static ia3.d fa() {
        if (aa().f209495e == null) {
            aa().f209495e = new ia3.d(rg0.j1.u().f345459f);
        }
        return aa().f209495e;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        ca3.e eVar = ca3.t.g().f21327e;
        ((ca3.o) eVar).f21319a = ca3.t.f21326g;
        eVar.init();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        synchronized (ca3.t.class) {
            ca3.t tVar = ca3.t.f21326g;
            if (tVar != null) {
                tVar.i();
            }
        }
        if (ka3.b.f288003c == null) {
            ka3.b.a(null);
        }
        ka3.b.f288003c.f288005b.remove(ca3.i.class);
        this.f209494d = null;
        this.f209495e = null;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        ca3.z zVar = new ca3.z();
        synchronized (ca3.t.class) {
            if (ca3.t.f21326g != null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.MusicPlayerManager", "music player mgr is init, don't it again", null);
                ca3.t.f21326g.f21327e = zVar;
            } else {
                ca3.t.f21326g = new ca3.t(zVar);
            }
        }
        ka3.b.b(ca3.i.class, zVar);
        ka3.b.b(ca3.h.class, new ha3.e());
    }
}
