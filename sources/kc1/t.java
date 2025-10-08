package kc1;

import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f288360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f288361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f288362f;

    public t(t8 t8Var, u uVar, int i16) {
        this.f288360d = t8Var;
        this.f288361e = uVar;
        this.f288362f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t8 t8Var = this.f288360d;
        t8Var.getRuntime().g1(new s(t8Var, this.f288361e, this.f288362f));
    }
}
