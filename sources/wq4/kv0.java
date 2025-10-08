package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes9.dex */
public class kv0 extends com.tencent.mm.protobuf.e implements mo3 {
    public kv0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "contact", 8, false, FinderContact.class, null), com.tencent.mm.protobuf.j.b(3, "verifyInfo", 8, false, kc2.class, null)});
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
