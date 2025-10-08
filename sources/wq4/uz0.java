package wq4;

/* loaded from: classes2.dex */
public class uz0 extends com.tencent.mm.protobuf.e implements mo3 {
    public uz0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "baseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "collection_watching_info", 8, true, ws0.class, null), com.tencent.mm.protobuf.j.c(3, "total_count", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(6, "prompt_wording", 1, false, null)});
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
