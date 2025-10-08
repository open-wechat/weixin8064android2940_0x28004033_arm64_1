package wq4;

/* loaded from: classes2.dex */
public class ih2 extends com.tencent.mm.protobuf.e implements lo3 {
    public ih2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "video_timestamp", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, oa.b.CONTENT_TYPE, 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "content", 1, false, null), com.tencent.mm.protobuf.j.c(7, "comment_source", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "post_identity", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "client_msg_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(11, "follow_bullet_comment_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(12, "feed_play_times", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(14, "reply_comment_id", 3, false, new Long(0L))});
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
