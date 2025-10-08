package wq4;

import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;

/* loaded from: classes2.dex */
public class ai2 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public ai2() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.b(3, "content", 8, false, FinderObjectDesc.class, null), com.tencent.mm.protobuf.j.c(4, ClientInfoTable.Columns.CLIENTID, 1, false, null), com.tencent.mm.protobuf.j.c(5, "refObjectid", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "refObjectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(7, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(8, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(9, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(10, "feedLongitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(11, "feedLatitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(12, "isCreatedInFinder", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "topics", 1, true, null), com.tencent.mm.protobuf.j.c(14, "originalFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "likeid", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(16, "musicDocId", 1, true, null), com.tencent.mm.protobuf.j.c(17, "eupdOob", 6, false, null), com.tencent.mm.protobuf.j.c(18, "groupId", 1, false, null), com.tencent.mm.protobuf.j.b(20, "attachmentList", 8, false, tp0.class, null), com.tencent.mm.protobuf.j.c(21, "groupBgmUrl", 1, false, null), com.tencent.mm.protobuf.j.c(22, "groupPostType", 2, false, 0), com.tencent.mm.protobuf.j.c(23, "object_type", 2, false, 0), com.tencent.mm.protobuf.j.c(24, "eventTopicId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(25, "waitType", 2, false, 0), com.tencent.mm.protobuf.j.c(26, "handle_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(28, "postFlag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(29, "post_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(30, "sdk_media_feature", 6, false, null), com.tencent.mm.protobuf.j.c(34, "highlight_topic", 1, false, null), com.tencent.mm.protobuf.j.c(36, "tag_type", 2, false, 0), com.tencent.mm.protobuf.j.c(37, "tag_sec_key", 1, false, null), com.tencent.mm.protobuf.j.b(38, "newlife_info", 8, false, wh2.class, null), com.tencent.mm.protobuf.j.c(39, "finder_secret_data", 6, false, null), com.tencent.mm.protobuf.j.c(40, "no_need_response_info", 2, false, 0), com.tencent.mm.protobuf.j.c(41, "post_enter_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(42, "comment_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(43, "clipbundle_timeline", 6, false, null), com.tencent.mm.protobuf.j.c(44, "clipbundle_json", 6, false, null)});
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
