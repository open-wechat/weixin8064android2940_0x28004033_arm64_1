package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class ip0 extends com.tencent.mm.protobuf.e implements mo3 {
    public ip0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "first_page_md5", 1, false, null), com.tencent.mm.protobuf.j.b(4, "finder_user_info", 8, false, us2.class, null), com.tencent.mm.protobuf.j.b(5, "contact", 8, false, FinderContact.class, null), com.tencent.mm.protobuf.j.c(6, "feeds_count", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(8, "verify_info", 8, false, kc2.class, null), com.tencent.mm.protobuf.j.c(9, "fans_count", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(11, "friend_follow_count", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "user_tags", 1, true, null), com.tencent.mm.protobuf.j.c(13, "original_entrance_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(14, "entrance_info", 8, false, zq4.class, null), com.tencent.mm.protobuf.j.b(15, "preload_info", 8, false, ni2.class, null), com.tencent.mm.protobuf.j.b(16, "live_objects", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(17, "privateLock", 2, false, 0), com.tencent.mm.protobuf.j.c(18, "relatedStreamWording", 1, false, null)});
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
