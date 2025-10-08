package wq4;

import com.tencent.map.geolocation.sapp.TencentLocation;

/* loaded from: classes2.dex */
public class xz0 extends com.tencent.mm.protobuf.e implements lo3 {
    public xz0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "identity_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, TencentLocation.EXTRA_DIRECTION, 2, false, 0), com.tencent.mm.protobuf.j.c(7, "root_comment_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "ref_comment_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(10, "request_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "sort_type", 2, false, 0), com.tencent.mm.protobuf.j.c(16, "selection_type", 2, false, 0), com.tencent.mm.protobuf.j.c(17, oa.b.CONTENT_TYPE, 2, false, 0)});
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
