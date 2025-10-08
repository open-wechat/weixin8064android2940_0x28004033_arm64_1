package wq4;

/* loaded from: classes2.dex */
public class aq0 extends com.tencent.mm.protobuf.e implements mo3 {
    public aq0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "fail_notice_id_list", 1, true, null), com.tencent.mm.protobuf.j.c(3, "succ_notice_id_list", 1, true, null), com.tencent.mm.protobuf.j.b(4, "succ_notice_info_list", 8, true, rv1.class, null)});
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
