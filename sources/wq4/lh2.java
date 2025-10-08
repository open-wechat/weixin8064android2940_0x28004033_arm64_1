package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class lh2 extends com.tencent.mm.protobuf.e implements mo3 {
    public lh2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, false, FinderObject.class, null), com.tencent.mm.protobuf.j.b(3, "self_contact", 8, false, FinderContact.class, null), com.tencent.mm.protobuf.j.c(4, "export_id", 1, false, null)});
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
