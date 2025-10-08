package wq4;

/* loaded from: classes2.dex */
public class w11 extends com.tencent.mm.protobuf.e implements mo3 {
    public w11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "live_contacts", 8, true, th1.class, null), com.tencent.mm.protobuf.j.c(3, "live_contacts_max_display_count", 2, false, 0)});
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
