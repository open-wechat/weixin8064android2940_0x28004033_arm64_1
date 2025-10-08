package wd2;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x3 x3Var) {
        super(0);
        this.f391113d = x3Var;
    }

    @Override // di5.a
    public Object invoke() {
        x3 x3Var = this.f391113d;
        x3Var.getActivity().finish();
        x3Var.getActivity().overridePendingTransition(R.anim.f34573p, R.anim.f34724e1);
        return oh5.f0.f319900a;
    }
}
