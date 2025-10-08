package rc2;

import wq4.em1;
import wq4.jx1;

/* loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jx1 f344280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f344281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(jx1 jx1Var, y1 y1Var) {
        super(1);
        this.f344280d = jx1Var;
        this.f344281e = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        em1 em1Var = (em1) obj;
        jx1 jx1Var = this.f344280d;
        com.tencent.mm.protobuf.g byteString = em1Var != null ? em1Var.getByteString(1) : jx1Var.getByteString(2);
        y1 y1Var = this.f344281e;
        y1.k(y1Var, new p1(y1Var, byteString, jx1Var));
        return oh5.f0.f319900a;
    }
}
