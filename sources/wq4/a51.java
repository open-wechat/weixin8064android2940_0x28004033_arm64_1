package wq4;

/* loaded from: classes2.dex */
public class a51 extends com.tencent.mm.protobuf.e implements lo3 {
    public a51() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBaseReq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "topicId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "encryptedTopicEventId", 1, false, null), com.tencent.mm.protobuf.j.c(5, "topic_wording", 1, false, null), com.tencent.mm.protobuf.j.c(6, "topic_type", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "fromObjectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "short_url", 1, false, null), com.tencent.mm.protobuf.j.c(9, "topic_info_passbuff", 6, false, null), com.tencent.mm.protobuf.j.c(10, "get_topic_info_flag", 2, false, 0)});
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
