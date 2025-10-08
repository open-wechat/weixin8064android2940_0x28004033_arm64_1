package wq4;

/* loaded from: classes7.dex */
public class cv1 extends com.tencent.mm.protobuf.e implements mo3 {
    public cv1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "confirm_ttl", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "battle_id", 1, false, null)});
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
