package rg2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.FrameworkCircleAnimView;

/* loaded from: classes3.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f345667d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(i2 i2Var) {
        super(0);
        this.f345667d = i2Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new FrameworkCircleAnimView(this.f345667d.getContext());
    }
}
