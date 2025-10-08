package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class d51 extends com.tencent.mm.protobuf.e implements mo3 {
    public d51() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "totalCount", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(6, "topic", 8, false, vr2.class, null), com.tencent.mm.protobuf.j.c(7, "recommendSimilarFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(8, "relatedTopic", 8, false, vb5.class, null), com.tencent.mm.protobuf.j.b(9, "subTitle", 8, false, xx4.class, null), com.tencent.mm.protobuf.j.b(10, "preloadInfo", 8, false, ni2.class, null), com.tencent.mm.protobuf.j.c(11, "up_continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "down_continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(15, "collection_err_page", 8, false, rs0.class, null)});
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
