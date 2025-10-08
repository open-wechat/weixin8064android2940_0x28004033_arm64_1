package q23;

import android.view.Surface;

/* loaded from: classes8.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Surface f332617f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f332618g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f332619h;

    public l0(b1 b1Var, int i16, Surface surface, int i17, int i18) {
        this.f332615d = b1Var;
        this.f332616e = i16;
        this.f332617f = surface;
        this.f332618g = i17;
        this.f332619h = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n23.a aVar = (n23.a) this.f332615d.f332568s.get(Integer.valueOf(this.f332616e));
        if (aVar != null) {
            int i16 = this.f332618g;
            int i17 = this.f332619h;
            Surface surface = this.f332617f;
            kotlin.jvm.internal.o.g(surface, "surface");
            aVar.f308336e = surface;
            ng.t tVar = aVar.f308335d;
            if (tVar != null) {
                ng.s.a(tVar, surface, i16, i17, false, false, 16, null);
            }
        }
    }
}
