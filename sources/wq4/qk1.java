package wq4;

/* loaded from: classes7.dex */
public class qk1 extends com.tencent.mm.protobuf.e implements mo3 {
    public qk1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "session_info", 8, false, fw1.class, null), com.tencent.mm.protobuf.j.c(3, "enable_create_session", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(4, "reject_msg", 1, false, null), com.tencent.mm.protobuf.j.c(5, "self_username", 1, false, null), com.tencent.mm.protobuf.j.c(6, "self_encrypted_username", 1, false, null)});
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
