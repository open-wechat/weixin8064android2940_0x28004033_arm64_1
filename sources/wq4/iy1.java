package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;

/* loaded from: classes2.dex */
public class iy1 extends com.tencent.mm.protobuf.e implements lo3 {
    public iy1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, 1, false, null), com.tencent.mm.protobuf.j.c(5, "click_times", 2, false, 0)});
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
