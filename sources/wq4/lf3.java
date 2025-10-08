package wq4;

/* loaded from: classes2.dex */
public class lf3 extends com.tencent.mm.protobuf.e implements mo3 {
    public lf3() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "topic_list", 8, true, vr2.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "total_count", 3, false, new Long(0L))});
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
