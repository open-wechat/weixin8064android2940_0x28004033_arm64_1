package wq4;

/* loaded from: classes7.dex */
public class cv4 extends com.tencent.mm.protobuf.e implements mo3 {
    public cv4() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "base_response", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "ret_code", 2, false, 0)});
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
