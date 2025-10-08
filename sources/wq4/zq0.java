package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class zq0 extends com.tencent.mm.protobuf.e implements mo3 {
    public zq0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "objects", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "refresh_interval", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "object_responses", 8, true, wq0.class, null), com.tencent.mm.protobuf.j.c(5, "can_pre_download", 7, false, Boolean.TRUE)});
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
