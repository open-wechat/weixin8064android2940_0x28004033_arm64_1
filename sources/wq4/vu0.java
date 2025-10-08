package wq4;

/* loaded from: classes7.dex */
public class vu0 extends com.tencent.mm.protobuf.e implements lo3 {
    public vu0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "metadata", 8, false, ki4.class, null), com.tencent.mm.protobuf.j.c(4, "cmd", 1, false, null), com.tencent.mm.protobuf.j.c(5, "template_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "aigc_service_id", 1, false, null), com.tencent.mm.protobuf.j.b(7, "user_media_file_asset", 8, false, hj6.class, null), com.tencent.mm.protobuf.j.c(8, "client_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "post_enter_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "comment_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(11, "user_dynamic_param", 8, false, jp0.class, null)});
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
