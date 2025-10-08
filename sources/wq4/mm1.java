package wq4;

/* loaded from: classes7.dex */
public class mm1 extends com.tencent.mm.protobuf.e implements mo3 {
    public mm1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "lotteryInfo", 8, false, tr1.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "winnerInfo", 8, false, as1.class, null), com.tencent.mm.protobuf.j.c(6, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "personalmsg_close_switch", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "record_url", 1, false, null), com.tencent.mm.protobuf.j.c(9, "is_url_expired", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "expired_wording", 1, false, null), com.tencent.mm.protobuf.j.c(11, "lottery_type", 2, false, 0), com.tencent.mm.protobuf.j.b(12, "coupon_record_info", 8, false, db4.class, null), com.tencent.mm.protobuf.j.b(13, "redpacket_record_info", 8, false, mb4.class, null), com.tencent.mm.protobuf.j.b(14, "milestone_lottery_info", 8, false, kb4.class, null)});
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
