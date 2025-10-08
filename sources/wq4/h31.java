package wq4;

/* loaded from: classes7.dex */
public class h31 extends com.tencent.mm.protobuf.e implements lo3 {
    public h31() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "my_account_type", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "to_username", 1, false, null), com.tencent.mm.protobuf.j.b(4, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(5, "to_fans_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "to_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "to_comment_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "to_lottery_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "source_type", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "support_alias", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(11, "to_like_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(12, "live_contact_ext_info", 6, false, null), com.tencent.mm.protobuf.j.c(13, "my_account_username", 1, false, null), com.tencent.mm.protobuf.j.c(14, "toFavId", 1, false, null), com.tencent.mm.protobuf.j.c(16, "mmlisten_bypass_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(18, "userpage_enter_type", 2, false, 0), com.tencent.mm.protobuf.j.c(19, "userpage_last_comment_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(20, "userpage_from_object_id", 3, false, new Long(0L))});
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
