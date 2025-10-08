package gk;

import android.graphics.Rect;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f247799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f247800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f247801f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f247802g;

    public p(u uVar, float f16, float f17, float f18) {
        this.f247802g = uVar;
        this.f247799d = f16;
        this.f247800e = f17;
        this.f247801f = f18;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f247802g;
        uj.c cVar = uVar.F;
        cVar.f373351k = 1000L;
        Rect rect = uVar.f247814v;
        cVar.f373346f = this.f247800e;
        cVar.f373347g = this.f247801f;
        cVar.f373348h = rect;
        cVar.f373349i.set(rect);
        cVar.f373345e = this.f247799d;
        uVar.F.b();
    }
}
