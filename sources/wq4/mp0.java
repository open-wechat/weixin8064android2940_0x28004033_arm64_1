package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public class mp0 extends com.tencent.mm.protobuf.e implements mo3 {
    public mp0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "selfContact", 8, false, FinderContact.class, null), com.tencent.mm.protobuf.j.c(3, "pageTitle", 1, false, null), com.tencent.mm.protobuf.j.c(4, "pageDesc", 1, false, null), com.tencent.mm.protobuf.j.b(5, "entranceInfo", 8, false, zq4.class, null)});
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
