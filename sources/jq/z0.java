package jq;

import java.util.List;

/* loaded from: classes10.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f282019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f282020e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a1 a1Var, List list) {
        super(0);
        this.f282019d = a1Var;
        this.f282020e = list;
    }

    @Override // di5.a
    public Object invoke() {
        a1 a1Var = this.f282019d;
        a1Var.f281909a.addAll(this.f282020e);
        ah0.v.V(new w0(a1Var));
        return oh5.f0.f319900a;
    }
}
