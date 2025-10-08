package wq4;

/* loaded from: classes2.dex */
public class al1 extends com.tencent.mm.protobuf.e implements mo3 {
    public al1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "wecoin_balance", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "consume_quota_balance", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "consume_quota_verify_url", 1, false, null), com.tencent.mm.protobuf.j.c(5, "history_consume_quota_balance", 3, false, new Long(0L))});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(0);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(0, kdVar);
        return this;
    }
}
