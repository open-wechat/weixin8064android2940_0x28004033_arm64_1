package wq4;

/* loaded from: classes2.dex */
public class av0 extends com.tencent.mm.protobuf.e implements mo3 {
    public av0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "notice_url", 1, false, null), com.tencent.mm.protobuf.j.b(3, "live_notice_info", 8, false, rv1.class, null)});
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
