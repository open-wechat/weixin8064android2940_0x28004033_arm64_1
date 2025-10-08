package wq4;

/* loaded from: classes2.dex */
public class n61 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public n61() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "KeyBuf", 8, false, nh5.class, null), com.tencent.mm.protobuf.j.b(3, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "need_reddot_history_record", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(6, "reddot_history_record_update_time", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(8, "latitude", 5, false, fValueOf)});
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
