package gk;

import android.graphics.Rect;

/* loaded from: classes13.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f247742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f247743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f247744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f247745g;

    public c0(d0 d0Var, float f16, float f17, float f18) {
        this.f247745g = d0Var;
        this.f247742d = f16;
        this.f247743e = f17;
        this.f247744f = f18;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f247745g;
        uj.c cVar = d0Var.f247751e.F;
        cVar.f373351k = 1000L;
        cVar.f373346f = this.f247743e;
        cVar.f373347g = this.f247744f;
        Rect rect = d0Var.f247750d;
        cVar.f373348h = rect;
        cVar.f373349i.set(rect);
        cVar.f373345e = this.f247742d;
        d0Var.f247751e.F.b();
    }
}
