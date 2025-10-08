package wq4;

/* loaded from: classes7.dex */
public class g42 extends com.tencent.mm.protobuf.e implements mo3 {
    public g42() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "sync_resp", 8, true, c66.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null)});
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
