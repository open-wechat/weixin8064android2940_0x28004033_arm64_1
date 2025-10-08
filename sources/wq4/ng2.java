package wq4;

/* loaded from: classes2.dex */
public class ng2 extends com.tencent.mm.protobuf.e implements mo3 {
    public ng2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "poi_name", 1, false, null), com.tencent.mm.protobuf.j.b(3, "line_component_list", 8, true, ow3.class, null), com.tencent.mm.protobuf.j.c(4, "poi_address", 1, false, null), com.tencent.mm.protobuf.j.b(5, "recommend_dishes_component", 8, false, w85.class, null)});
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
