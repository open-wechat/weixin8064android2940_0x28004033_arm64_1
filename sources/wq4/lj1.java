package wq4;

/* loaded from: classes2.dex */
public class lj1 extends com.tencent.mm.protobuf.e implements mo3 {
    public lj1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "custom_gifts", 8, true, ij1.class, null), com.tencent.mm.protobuf.j.b(3, "anchor_setting", 8, false, ba1.class, null)});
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
