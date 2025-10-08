package rg2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.FrameworkCircleAnimView;

/* loaded from: classes3.dex */
public final class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f345687d;

    public d2(i2 i2Var) {
        this.f345687d = i2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i2 i2Var = this.f345687d;
        i2Var.f345720n = true;
        FrameworkCircleAnimView frameworkCircleAnimViewC3 = i2Var.C3();
        frameworkCircleAnimViewC3.f115190r = true;
        frameworkCircleAnimViewC3.a();
    }
}
