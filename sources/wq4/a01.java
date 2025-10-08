package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes7.dex */
public class a01 extends com.tencent.mm.protobuf.e implements mo3 {
    public a01() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "contactList", 8, true, FinderContact.class, null), com.tencent.mm.protobuf.j.c(3, "nextRetryInterval", 2, false, 0)});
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
