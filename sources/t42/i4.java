package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ y42.l0 f360982d;

    /* renamed from: e */
    public final /* synthetic */ k4 f360983e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f360984f;

    /* renamed from: g */
    public final /* synthetic */ View f360985g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(y42.l0 l0Var, k4 k4Var, c75.s0 s0Var, View view) {
        super(1);
        this.f360982d = l0Var;
        this.f360983e = k4Var;
        this.f360984f = s0Var;
        this.f360985g = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        y42.l0 l0Var = this.f360982d;
        l0Var.K = zBooleanValue;
        this.f360983e.q(this.f360984f, this.f360985g, l0Var);
        return oh5.f0.f319900a;
    }
}
