package wq4;

/* loaded from: classes2.dex */
public class zv1 extends com.tencent.mm.protobuf.e implements mo3 {
    public zv1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "baseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "error_page", 8, false, aj1.class, null)});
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
