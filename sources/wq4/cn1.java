package wq4;

/* loaded from: classes2.dex */
public class cn1 extends com.tencent.mm.protobuf.e implements mo3 {
    public cn1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "brand_logo", 8, false, sf5.class, null), com.tencent.mm.protobuf.j.b(3, "sponsor_logo_list", 8, true, sf5.class, null), com.tencent.mm.protobuf.j.b(4, "signature_logo", 8, false, sf5.class, null), com.tencent.mm.protobuf.j.c(5, "nickname_suffix", 1, false, null), com.tencent.mm.protobuf.j.c(6, "subject", 1, false, null), com.tencent.mm.protobuf.j.c(7, "qrcode_url", 1, false, null), com.tencent.mm.protobuf.j.b(8, "qrcode_center_logo", 8, false, sf5.class, null), com.tencent.mm.protobuf.j.b(9, "left_button", 8, false, ny4.class, null), com.tencent.mm.protobuf.j.b(10, "right_top", 8, false, ny4.class, null), com.tencent.mm.protobuf.j.c(11, "qrcode_content", 1, false, null), com.tencent.mm.protobuf.j.c(12, "signature_right_px", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "signature_button_px", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "vertical_pixel", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "horizontal_pixel", 2, false, 0), com.tencent.mm.protobuf.j.c(16, "qrcode", 6, false, null)});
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
