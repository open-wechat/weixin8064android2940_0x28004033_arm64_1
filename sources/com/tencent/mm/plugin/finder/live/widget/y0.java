package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f113668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var) {
        super(0);
        this.f113668d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        final z0 z0Var = this.f113668d;
        return new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.live.widget.BaseLbsBottomPanelSheet$lifeObserver$2$1

            /* renamed from: d, reason: collision with root package name */
            public boolean f111105d;

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
            public final void onPause() {
                com.tencent.mm.sdk.platformtools.m2.j(z0Var.U(), "onPause", null);
                this.f111105d = true;
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
            public final void onResume() {
                z0 z0Var2 = z0Var;
                com.tencent.mm.sdk.platformtools.m2.j(z0Var2.U(), "onResume hadPause: " + this.f111105d, null);
                if (this.f111105d) {
                    this.f111105d = false;
                    z0Var2.Z(z0Var2.V());
                }
            }
        };
    }
}
