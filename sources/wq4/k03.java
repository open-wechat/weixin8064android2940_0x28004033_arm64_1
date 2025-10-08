package wq4;

/* loaded from: classes2.dex */
public class k03 extends com.tencent.mm.protobuf.e implements lo3 {
    public k03() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "base_request", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "user_agent", 1, false, null), com.tencent.mm.protobuf.j.c(3, "common_device_id", 1, false, null), com.tencent.mm.protobuf.j.c(4, "common_device_info", 1, false, null), com.tencent.mm.protobuf.j.c(5, "pos_id", 6, false, null)});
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
