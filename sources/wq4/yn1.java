package wq4;

/* loaded from: classes2.dex */
public class yn1 extends com.tencent.mm.protobuf.e implements mo3 {
    public yn1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "product_item", 8, false, y12.class, null), com.tencent.mm.protobuf.j.c(3, "shop_request_id", 1, false, null), com.tencent.mm.protobuf.j.b(4, "product_info", 8, false, cu2.class, null)});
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
