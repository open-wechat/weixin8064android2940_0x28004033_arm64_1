package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f127145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(o1 o1Var) {
        super(0);
        this.f127145d = o1Var;
    }

    @Override // di5.a
    public Object invoke() {
        o1 o1Var = this.f127145d;
        o1Var.f127242e = false;
        o1Var.getActivity().finish();
        return oh5.f0.f319900a;
    }
}
