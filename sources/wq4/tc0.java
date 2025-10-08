package wq4;

/* loaded from: classes7.dex */
public class tc0 extends com.tencent.mm.protobuf.e implements mo3 {
    public tc0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "order_list", 8, true, uc0.class, null), com.tencent.mm.protobuf.j.c(3, "order_detail_json_list", 1, true, null), com.tencent.mm.protobuf.j.c(4, "has_more", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(5, "last_index", 1, false, null)});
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
