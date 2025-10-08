package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public class k01 extends com.tencent.mm.protobuf.e implements mo3 {
    public k01() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "contactList", 8, true, FinderContact.class, null), com.tencent.mm.protobuf.j.c(3, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "lastId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "lastBuff", 6, false, null), com.tencent.mm.protobuf.j.b(6, "fansList", 8, true, gx0.class, null)});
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
