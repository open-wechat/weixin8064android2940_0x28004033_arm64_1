package wq4;

/* loaded from: classes2.dex */
public class m72 extends com.tencent.mm.protobuf.e implements lo3 {
    public m72() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "target_level", 2, false, 0), com.tencent.mm.protobuf.j.b(4, oa.b.ITEM_LIST, 8, true, q00.class, null), com.tencent.mm.protobuf.j.c(5, "order_wecoin_amount", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "request_id", 1, false, null), com.tencent.mm.protobuf.j.c(7, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(8, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(10, "finder_username", 1, false, null)});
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
