package wq4;

/* loaded from: classes2.dex */
public class vq0 extends com.tencent.mm.protobuf.e implements mo3 {
    public vq0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object_async_info_map", 8, true, ad2.class, null), com.tencent.mm.protobuf.j.b(3, "contact_async_info_map", 8, true, vt0.class, null), com.tencent.mm.protobuf.j.c(4, "object_info_refresh_interval_seconds", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "live_contact_ttl_seconds", 2, false, 0)});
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
