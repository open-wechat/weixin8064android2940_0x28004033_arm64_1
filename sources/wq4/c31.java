package wq4;

/* loaded from: classes2.dex */
public class c31 extends com.tencent.mm.protobuf.e implements mo3 {
    public c31() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "list", 8, false, w82.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuf", 6, false, null), com.tencent.mm.protobuf.j.b(4, "redpackage_info", 8, false, i86.class, null), com.tencent.mm.protobuf.j.c(5, "page_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(6, "last_read_info", 8, false, x94.class, null), com.tencent.mm.protobuf.j.c(7, "continue_flag", 2, false, 0)});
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
