package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class v7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f361324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f361326f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(y7 y7Var, View view, y42.l0 l0Var) {
        super(0);
        this.f361324d = y7Var;
        this.f361325e = view;
        this.f361326f = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f361324d.F(this.f361325e, this.f361326f, "onItemChanged");
        return oh5.f0.f319900a;
    }
}
