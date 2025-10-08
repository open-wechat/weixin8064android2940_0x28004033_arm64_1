package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes7.dex */
public class ev0 extends com.tencent.mm.protobuf.e implements mo3 {
    public ev0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "liveObject", 8, false, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "realNameUrl", 1, false, null), com.tencent.mm.protobuf.j.b(4, "errorPage", 8, false, aj1.class, null), com.tencent.mm.protobuf.j.b(5, "live_ad_info", 8, false, p81.class, null), com.tencent.mm.protobuf.j.c(6, "bulletin_seq", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(7, "warn_page", 8, false, fv0.class, null)});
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
