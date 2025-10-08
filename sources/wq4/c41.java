package wq4;

/* loaded from: classes7.dex */
public class c41 extends com.tencent.mm.protobuf.e implements mo3 {
    public c41() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(3, "seq_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(4, "title_result", 8, false, a41.class, null)});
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
