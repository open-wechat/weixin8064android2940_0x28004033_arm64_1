package wq4;

/* loaded from: classes2.dex */
public class gm2 extends com.tencent.mm.protobuf.e implements mo3 {
    public gm2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "suggest", 8, true, a56.class, null), com.tencent.mm.protobuf.j.c(3, "sessionBuffer", 6, false, null)});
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
