package de2;

import qb2.dd;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(k4 k4Var) {
        super(1);
        this.f210560d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k4 k4Var = this.f210560d;
        dd ddVarG = k4Var.g();
        if (ddVarG != null) {
            ((qb2.e4) ddVarG).u(new w(k4Var));
        }
        return oh5.f0.f319900a;
    }
}
