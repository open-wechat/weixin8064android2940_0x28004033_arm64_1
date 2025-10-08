package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class dm2 extends com.tencent.mm.protobuf.e implements mo3 {
    public dm2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "infoList", 8, true, wl2.class, null), com.tencent.mm.protobuf.j.c(3, "offset", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "objectList", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(6, "lastBuff", 6, false, null), com.tencent.mm.protobuf.j.c(7, "requestId", 1, false, null), com.tencent.mm.protobuf.j.b(8, "topicInfoList", 8, true, xr2.class, null), com.tencent.mm.protobuf.j.c(9, "objectContinueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "topicContinue_Flag", 2, false, 0), com.tencent.mm.protobuf.j.b(11, "musicInfoList", 8, true, hb2.class, null), com.tencent.mm.protobuf.j.c(12, "musicContinueFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(13, "securityTips", 8, false, em2.class, null), com.tencent.mm.protobuf.j.b(14, "hotWordInfo", 8, false, vl2.class, null), com.tencent.mm.protobuf.j.b(15, "multiFeedStream", 8, true, ql2.class, null)});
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
