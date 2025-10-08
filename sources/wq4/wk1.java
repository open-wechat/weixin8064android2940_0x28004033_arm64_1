package wq4;

/* loaded from: classes2.dex */
public class wk1 extends com.tencent.mm.protobuf.e implements mo3 {
    public wk1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "quest_instance_list", 8, true, ry1.class, null), com.tencent.mm.protobuf.j.c(3, "need_guide_target_types", 2, true, 0)});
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
