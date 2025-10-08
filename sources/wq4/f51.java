package wq4;

/* loaded from: classes2.dex */
public class f51 extends com.tencent.mm.protobuf.e implements mo3 {
    public f51() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "product_meta_list", 8, true, jo1.class, null), com.tencent.mm.protobuf.j.b(3, oa.b.ITEM_LIST, 8, true, q00.class, null), com.tencent.mm.protobuf.j.c(4, "consumed_wecoin_amount", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(5, "level_config_list", 8, true, gw3.class, null), com.tencent.mm.protobuf.j.c(6, "limit_consume_wecoin", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "limit_choose_product", 3, false, new Long(0L))});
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
