package wq4;

/* loaded from: classes2.dex */
public class cz1 extends com.tencent.mm.protobuf.e implements mo3 {
    public cz1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(3, "button_wording", 1, false, null), com.tencent.mm.protobuf.j.c(4, "coupon_status", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "click_button_action", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "click_button_style", 2, false, 0)});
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
