package wq4;

/* loaded from: classes2.dex */
public class j02 extends com.tencent.mm.protobuf.e implements lo3 {
    public j02() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "reward_product_id", 1, false, null), com.tencent.mm.protobuf.j.c(7, "request_id", 1, false, null), com.tencent.mm.protobuf.j.c(8, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(9, "free_gift_ids", 1, true, null), com.tencent.mm.protobuf.j.c(10, "reward_scene", 2, false, 0)});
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
