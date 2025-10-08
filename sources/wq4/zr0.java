package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class zr0 extends com.tencent.mm.protobuf.e implements mo3 {
    public zr0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "check_result", 8, true, jz.class, null), com.tencent.mm.protobuf.j.b(3, "objects", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.b(4, "check_config", 8, false, xr0.class, null), com.tencent.mm.protobuf.j.c(5, "last_check_context", 6, false, null)});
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
