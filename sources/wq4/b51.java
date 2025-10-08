package wq4;

/* loaded from: classes2.dex */
public class b51 extends com.tencent.mm.protobuf.e implements mo3 {
    public b51() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "topic", 8, false, vr2.class, null), com.tencent.mm.protobuf.j.b(3, "redirect_info", 8, false, ab5.class, null)});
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
