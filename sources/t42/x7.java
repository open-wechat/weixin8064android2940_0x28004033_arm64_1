package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y7 f361375d;

    /* renamed from: e */
    public final /* synthetic */ View f361376e;

    /* renamed from: f */
    public final /* synthetic */ y42.l0 f361377f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(y7 y7Var, View view, y42.l0 l0Var) {
        super(0);
        this.f361375d = y7Var;
        this.f361376e = view;
        this.f361377f = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f361375d.F(this.f361376e, this.f361377f, "onBindView");
        return oh5.f0.f319900a;
    }
}
