package wq4;

/* loaded from: classes2.dex */
public class vo2 extends com.tencent.mm.protobuf.e implements mo3 {
    public vo2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, to2.class, null), com.tencent.mm.protobuf.j.c(3, "rerank_last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(4, "preload_info", 8, false, ni2.class, null)});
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
