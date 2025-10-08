package wq4;

/* loaded from: classes2.dex */
public class zj2 extends com.tencent.mm.protobuf.e implements mo3 {
    public zj2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "prepare_info", 8, false, xj2.class, null), com.tencent.mm.protobuf.j.c(3, "last_verify_result", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "err_page", 8, false, aj1.class, null), com.tencent.mm.protobuf.j.c(5, "verify_url", 1, false, null), com.tencent.mm.protobuf.j.c(6, "need_face_verify", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "face_verify_url", 1, false, null)});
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
