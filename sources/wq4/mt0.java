package wq4;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class mt0 extends com.tencent.mm.protobuf.e implements mo3 {
    public mt0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "comment_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "clientid", 1, false, null), com.tencent.mm.protobuf.j.b(4, gl.d4.COL_FINDEROBJECT, 8, false, FinderObject.class, null), com.tencent.mm.protobuf.j.b(5, "exposedComment", 8, true, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.b(7, "image_info", 8, false, e30.class, null)});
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
