package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;

/* loaded from: classes2.dex */
public class lt0 extends com.tencent.mm.protobuf.e implements lo3 {
    public lt0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(3, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "content", 1, false, null), com.tencent.mm.protobuf.j.c(5, "commentId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "replyCommentId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "replyUsername", 1, false, null), com.tencent.mm.protobuf.j.c(8, "opType", 2, false, 0), com.tencent.mm.protobuf.j.c(9, ClientInfoTable.Columns.CLIENTID, 1, false, null), com.tencent.mm.protobuf.j.c(10, "rootCommentId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(11, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(12, "objectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(13, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(14, "sessionBuffer", 1, false, null), com.tencent.mm.protobuf.j.c(15, "commentScene", 2, false, 0), com.tencent.mm.protobuf.j.b(16, "commentMentionedUser", 8, true, ht0.class, null), com.tencent.mm.protobuf.j.c(17, "pasted_content", 1, true, null), com.tencent.mm.protobuf.j.c(18, "client_udf_kv", 1, false, null), com.tencent.mm.protobuf.j.c(19, oa.b.CONTENT_TYPE, 2, false, 0), com.tencent.mm.protobuf.j.b(20, "content_info", 8, false, z20.class, null), com.tencent.mm.protobuf.j.b(21, "mentioned_user_list", 8, true, it0.class, null), com.tencent.mm.protobuf.j.c(100, "bypass_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(101, "bypass_buffer_type", 2, false, 0)});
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
