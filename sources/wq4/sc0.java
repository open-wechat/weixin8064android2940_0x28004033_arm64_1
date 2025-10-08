package wq4;

/* loaded from: classes7.dex */
public class sc0 extends com.tencent.mm.protobuf.e implements lo3 {
    public sc0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "tab_type", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "last_order_id", 1, false, null), com.tencent.mm.protobuf.j.c(4, "page_size", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "last_index", 1, false, null), com.tencent.mm.protobuf.j.c(6, "need_evaluation_status", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(8, "appid", 1, false, null)});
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
