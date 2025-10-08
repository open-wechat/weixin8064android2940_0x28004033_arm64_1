package wq4;

/* loaded from: classes2.dex */
public class t41 extends com.tencent.mm.protobuf.e implements mo3 {
    public t41() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "product_info", 8, false, cu2.class, null), com.tencent.mm.protobuf.j.c(3, "is_product_in_living_room", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "is_living", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "tag_url", 1, false, null), com.tencent.mm.protobuf.j.c(6, "shop_logo_url", 1, false, null), com.tencent.mm.protobuf.j.c(7, "living_finder_username", 1, false, null)});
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
