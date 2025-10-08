package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public class a94 extends com.tencent.mm.protobuf.e implements mo3 {
    public a94() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "video", 8, false, v84.class, null), com.tencent.mm.protobuf.j.b(3, "contact", 8, false, FinderContact.class, null)});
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
