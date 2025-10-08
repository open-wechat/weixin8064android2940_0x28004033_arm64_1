package wq4;

/* loaded from: classes2.dex */
public class im1 extends com.tencent.mm.protobuf.e implements mo3 {
    public im1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, oa.b.ITEM_LIST, 8, true, ur1.class, null), com.tencent.mm.protobuf.j.c(3, "location_id", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "data_version", 2, false, 0)});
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
