package wq4;

/* loaded from: classes2.dex */
public class sn1 extends com.tencent.mm.protobuf.e implements mo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public sn1() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "wish_list", 8, true, gz3.class, null), com.tencent.mm.protobuf.j.c(3, "total_target_count", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "total_cur_count", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "is_achieved", 7, false, bool), com.tencent.mm.protobuf.j.c(6, "is_active", 7, false, bool), com.tencent.mm.protobuf.j.c(7, "wish_list_id", 1, false, null)});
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
