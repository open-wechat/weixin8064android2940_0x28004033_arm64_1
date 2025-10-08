package wq4;

/* loaded from: classes2.dex */
public class af1 extends com.tencent.mm.protobuf.e implements mo3 {
    public af1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "is_fan_club_member", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(3, "audience_member", 8, false, pj1.class, null), com.tencent.mm.protobuf.j.b(4, "product_list", 8, true, b56.class, null)});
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
