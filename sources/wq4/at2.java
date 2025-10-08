package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes7.dex */
public class at2 extends com.tencent.mm.protobuf.e implements mo3 {
    public at2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "contact", 8, false, FinderContact.class, null), com.tencent.mm.protobuf.j.c(3, "forbiddenFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "objects", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(5, "nextDuration", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "show_recent_liked_list_entrance", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "recent_liked_list_resp", 8, false, s11.class, null), com.tencent.mm.protobuf.j.b(8, "interaction_data", 8, false, ys2.class, null), com.tencent.mm.protobuf.j.b(9, "item", 8, true, nj6.class, null), com.tencent.mm.protobuf.j.b(10, "member_qa_data", 8, false, q94.class, null), com.tencent.mm.protobuf.j.b(11, "poi_interaction_info", 8, false, rg2.class, null)});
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
