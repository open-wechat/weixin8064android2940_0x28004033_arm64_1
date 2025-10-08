package wq4;

/* loaded from: classes2.dex */
public class ye1 extends com.tencent.mm.protobuf.e implements mo3 {
    public ye1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "voting_info", 8, false, n62.class, null), com.tencent.mm.protobuf.j.c(3, "status_flag", 2, false, 0)});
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
