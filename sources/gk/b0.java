package gk;

import android.graphics.Rect;

/* loaded from: classes13.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f247738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f247739e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f247740f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f247741g;

    public b0(d0 d0Var, float f16, float f17, float f18) {
        this.f247741g = d0Var;
        this.f247738d = f16;
        this.f247739e = f17;
        this.f247740f = f18;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f247741g;
        uj.c cVar = d0Var.f247751e.F;
        cVar.f373351k = 100L;
        cVar.f373346f = this.f247739e;
        cVar.f373347g = this.f247740f;
        Rect rect = d0Var.f247750d;
        cVar.f373348h = rect;
        cVar.f373349i.set(rect);
        cVar.f373345e = this.f247738d;
        cVar.b();
    }
}
