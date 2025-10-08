package wq4;

/* loaded from: classes2.dex */
public class xx1 extends com.tencent.mm.protobuf.e implements mo3 {
    public xx1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "prepare_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(3, "realname_url", 1, false, null), com.tencent.mm.protobuf.j.c(4, "session_id", 1, false, null), com.tencent.mm.protobuf.j.b(5, "err_page", 8, false, aj1.class, null)});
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
