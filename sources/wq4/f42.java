package wq4;

/* loaded from: classes2.dex */
public class f42 extends com.tencent.mm.protobuf.e implements lo3 {
    public f42() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "anchor_finderusername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(5, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(6, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(8, "sync_req_list", 8, true, b66.class, null), com.tencent.mm.protobuf.j.c(9, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "ux_info", 6, false, null), com.tencent.mm.protobuf.j.c(11, "ec_source", 1, false, null), com.tencent.mm.protobuf.j.b(12, "client_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.c(13, "last_buffer", 6, false, null)});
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
