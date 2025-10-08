package uk2;

import sf2.j5;
import wq4.cu2;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cu2 f373782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(cu2 cu2Var) {
        super(1);
        this.f373782d = cu2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j5 it = (j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = false;
        if ((it instanceof qd2.m0) && ((qd2.m0) it).f335607w == this.f373782d.getLong(0)) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
