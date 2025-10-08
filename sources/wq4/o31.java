package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class o31 extends com.tencent.mm.protobuf.e implements mo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public o31() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "up_lastbuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "down_lastbuffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "down_continue_flag", 7, false, bool), com.tencent.mm.protobuf.j.c(6, "up_continue_flag", 7, false, bool), com.tencent.mm.protobuf.j.c(7, "target_object_id", 3, false, new Long(0L))});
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
