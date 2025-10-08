package wq4;

/* loaded from: classes2.dex */
public class nl2 extends com.tencent.mm.protobuf.e implements mo3 {
    public nl2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "last_buff", 6, false, null), com.tencent.mm.protobuf.j.b(3, "event_list", 8, true, sw0.class, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0)});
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
