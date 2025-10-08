package wq4;

/* loaded from: classes2.dex */
public class uv1 extends com.tencent.mm.protobuf.e implements mo3 {
    public uv1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "live_notice_info", 8, false, rv1.class, null), com.tencent.mm.protobuf.j.c(3, "QRCode", 6, false, null), com.tencent.mm.protobuf.j.c(4, "QRCodeUrl", 1, false, null), com.tencent.mm.protobuf.j.c(5, "bg_img_url", 1, false, null), com.tencent.mm.protobuf.j.c(6, "is_spam_mod_pic", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "qrcodes", 8, true, z35.class, null), com.tencent.mm.protobuf.j.b(8, "qrcode_poster_styles", 8, false, fy1.class, null), com.tencent.mm.protobuf.j.c(9, "current_style_id", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "personal_column_info", 8, false, yv4.class, null), com.tencent.mm.protobuf.j.c(11, "modify_entrance_status", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "enable_desc_extend", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(13, "function_switch", 8, false, uy3.class, null)});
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
