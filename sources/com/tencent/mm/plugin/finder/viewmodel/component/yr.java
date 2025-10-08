package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class yr extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ cs f128417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr(cs csVar) {
        super(2);
        this.f128417d = csVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        if (((Boolean) obj2).booleanValue()) {
            cs csVar = this.f128417d;
            csVar.getActivity().getWindow().getDecorView().post(new xr(csVar));
        }
        return oh5.f0.f319900a;
    }
}
