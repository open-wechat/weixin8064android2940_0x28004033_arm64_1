package wq4;

/* loaded from: classes2.dex */
public class t22 extends com.tencent.mm.protobuf.e implements mo3 {
    public t22() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object_async_info_map", 8, true, ad2.class, null), com.tencent.mm.protobuf.j.b(3, "contact_async_info_map", 8, true, vt0.class, null), com.tencent.mm.protobuf.j.c(4, "object_info_refresh_interval_seconds", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "live_contact_ttl_seconds", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "get_async_load_info_config", 8, false, r22.class, null), com.tencent.mm.protobuf.j.b(7, "live_aggregation_card_info", 8, false, f91.class, null), com.tencent.mm.protobuf.j.b(8, "result_list", 8, true, u22.class, null)});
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
