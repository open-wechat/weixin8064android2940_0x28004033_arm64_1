package wq4;

/* loaded from: classes2.dex */
public class gn1 extends com.tencent.mm.protobuf.e implements mo3 {
    public gn1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "baseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "record_list", 8, true, x05.class, null), com.tencent.mm.protobuf.j.b(3, "live_record_list", 8, true, yy3.class, null), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "continue_flag", 2, false, 0)});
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
