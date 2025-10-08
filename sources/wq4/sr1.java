package wq4;

/* loaded from: classes2.dex */
public class sr1 extends com.tencent.mm.protobuf.e implements mo3 {
    public sr1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "after_status", 8, false, pr1.class, null), com.tencent.mm.protobuf.j.b(3, "milestone_after_status", 8, false, ya4.class, null)});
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
