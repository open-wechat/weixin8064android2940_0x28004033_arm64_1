package rc2;

import wq4.em1;
import wq4.jx1;

/* loaded from: classes.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jx1 f344309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f344310e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f344311f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(jx1 jx1Var, y1 y1Var, qd2.b0 b0Var) {
        super(1);
        this.f344309d = jx1Var;
        this.f344310e = y1Var;
        this.f344311f = b0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        em1 em1Var = (em1) obj;
        com.tencent.mm.protobuf.g byteString = em1Var != null ? em1Var.getByteString(1) : this.f344309d.getByteString(2);
        qd2.b0 b0Var = this.f344311f;
        y1 y1Var = this.f344310e;
        y1.k(y1Var, new t1(b0Var, y1Var, byteString));
        return oh5.f0.f319900a;
    }
}
