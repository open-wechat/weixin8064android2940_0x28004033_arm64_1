package jm2;

import g32.j3;
import g32.y6;
import wq4.al2;

/* loaded from: classes2.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y6 f281233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f281234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y6 y6Var, al2 al2Var) {
        super(0);
        this.f281233d = y6Var;
        this.f281234e = al2Var;
    }

    @Override // di5.a
    public Object invoke() {
        y6 y6Var = this.f281233d;
        new j3(y6Var, this.f281234e).j().K(new w0(y6Var));
        return oh5.f0.f319900a;
    }
}
