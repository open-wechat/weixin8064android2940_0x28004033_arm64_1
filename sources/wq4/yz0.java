package wq4;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes2.dex */
public class yz0 extends com.tencent.mm.protobuf.e implements mo3 {
    public yz0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "commentInfo", 8, true, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.b(3, "countInfo", 8, false, id2.class, null), com.tencent.mm.protobuf.j.c(4, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(5, "upContinueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "downContinueFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "descComment", 8, false, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.b(8, "monotonic_data", 8, false, le2.class, null), com.tencent.mm.protobuf.j.b(12, "prompt_info", 8, false, nt0.class, null), com.tencent.mm.protobuf.j.b(13, "sort_ctrl", 8, false, ot0.class, null), com.tencent.mm.protobuf.j.b(14, "half_sheet_info", 8, false, ri2.class, null), com.tencent.mm.protobuf.j.b(15, "emoji_desc_comments", 8, true, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.b(16, "desc_comments", 8, true, FinderCommentInfo.class, null), com.tencent.mm.protobuf.j.c(17, "option_flag", 3, false, new Long(0L))});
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
