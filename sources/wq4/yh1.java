package wq4;

/* loaded from: classes2.dex */
public class yh1 extends com.tencent.mm.protobuf.e implements lo3 {
    public yh1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "objectNonceId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "lotteryDuration", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "lotteryDescription", 1, false, null), com.tencent.mm.protobuf.j.b(8, oa.b.METHOD, 8, false, or1.class, null), com.tencent.mm.protobuf.j.c(9, "lotteryWinnerCnt", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "opType", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "nonceId", 1, false, null), com.tencent.mm.protobuf.j.c(12, "setting_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(13, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.b(14, "claim_method", 8, false, pr1.class, null), com.tencent.mm.protobuf.j.c(15, "lottery_method_id", 2, false, 0), com.tencent.mm.protobuf.j.b(16, "prize_method", 8, false, xr1.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(0);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(0, jdVar);
        return this;
    }
}
