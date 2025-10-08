package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class m01 extends com.tencent.mm.protobuf.e implements mo3 {
    public m01() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "totalCount", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "megaVideoTotalCount", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "finderTotalCount", 2, false, 0), com.tencent.mm.protobuf.j.b(8, "preload_info", 8, false, ni2.class, null), com.tencent.mm.protobuf.j.b(9, "usualTopics", 8, true, vr2.class, null)});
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
