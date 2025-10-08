package wq4;

/* loaded from: classes2.dex */
public class o11 extends com.tencent.mm.protobuf.e implements mo3 {
    public o11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(3, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "lbs_response_list", 8, true, v71.class, null), com.tencent.mm.protobuf.j.c(5, "search_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "auto_query_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "city", 1, false, null), com.tencent.mm.protobuf.j.c(8, "material_city", 1, false, null)});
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
