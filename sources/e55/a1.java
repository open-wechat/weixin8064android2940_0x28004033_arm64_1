package e55;

import android.view.ViewConfiguration;

/* loaded from: classes3.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f218699d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var) {
        super(0);
        this.f218699d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(ViewConfiguration.get(this.f218699d.f218719a).getScaledTouchSlop());
    }
}
