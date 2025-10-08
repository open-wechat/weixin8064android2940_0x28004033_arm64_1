package qb2;

import wq4.ub1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class m4 extends g4 {

    /* renamed from: b, reason: collision with root package name */
    public final String f334630b;

    /* renamed from: c, reason: collision with root package name */
    public ub1 f334631c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f334632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f334630b = "FinderLiveComboRewardMsg";
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20013) {
            return null;
        }
        if (!this.f334632d) {
            ub1 ub1Var = new ub1();
            com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
            ub1Var.parseFrom(byteString != null ? byteString.g() : null);
            return ub1Var;
        }
        StringBuilder sb6 = new StringBuilder("FinderLiveComboRewardMsg is selfSend getPayLoadContent:");
        Object obj = this.f334631c;
        if (obj == null) {
            obj = "";
        }
        sb6.append(ah0.b0.g(obj));
        com.tencent.mm.sdk.platformtools.m2.j(this.f334630b, sb6.toString(), null);
        return this.f334631c;
    }
}
