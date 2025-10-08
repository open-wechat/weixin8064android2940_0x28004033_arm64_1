package wq4;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class wz0 extends com.tencent.mm.protobuf.e implements mo3 {
    public wz0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "commentInfo", 8, true, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.b(3, "feedObject", 8, false, FinderObject.class, null), com.tencent.mm.protobuf.j.c(4, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "commentCount", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "upContinueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "downContinueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "nextCheckObjectStatus", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "secondaryShowFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "barrageCommentInfo", 8, true, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.b(11, "refObjectList", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.b(12, "preload_info", 8, false, ni2.class, null), com.tencent.mm.protobuf.j.c(13, "json_resp", 1, false, null), com.tencent.mm.protobuf.j.b(20, "desc_comment_info", 8, true, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.c(24, "async_load_info_buffer", 6, false, null)});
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
