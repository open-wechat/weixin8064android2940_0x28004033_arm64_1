package wq4;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;

/* loaded from: classes2.dex */
public class og6 extends com.tencent.mm.protobuf.e implements lo3 {
    public og6() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "ClientId", 1, false, null), com.tencent.mm.protobuf.j.c(3, "TotalLen", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "StartPos", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "DataLen", 2, false, 0), com.tencent.mm.protobuf.j.b(6, DataBuffer.TAG, 8, false, nh5.class, null), com.tencent.mm.protobuf.j.c(7, "ContactUserName", 1, false, null), com.tencent.mm.protobuf.j.c(8, "CardImgCount", 2, false, 0), com.tencent.mm.protobuf.j.b(9, "CardImgList", 8, true, nr.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(0);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(0, jdVar);
        return this;
    }
}
