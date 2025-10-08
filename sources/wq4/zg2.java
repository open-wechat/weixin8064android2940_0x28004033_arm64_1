package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class zg2 extends com.tencent.mm.protobuf.e implements mo3 {
    public zg2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "sns_poi_detail", 8, false, zw5.class, null), com.tencent.mm.protobuf.j.b(6, "contact", 8, false, FinderContact.class, null), com.tencent.mm.protobuf.j.c(7, "notice_wording", 1, false, null), com.tencent.mm.protobuf.j.c(8, "only_show_poi_name", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "total_feeds_count", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "poi_prepare", 8, false, nx4.class, null), com.tencent.mm.protobuf.j.c(12, "poi_friend_like_count", 2, false, 0), com.tencent.mm.protobuf.j.b(13, "tab_list", 8, false, bh2.class, null), com.tencent.mm.protobuf.j.c(14, "current_tab_id", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "address_disable_click", 2, false, 0), com.tencent.mm.protobuf.j.c(16, "nearby_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(17, "nearby_info", 8, false, xg2.class, null), com.tencent.mm.protobuf.j.c(18, "prefetch_count", 2, false, 0)});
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
