package wq4;

/* loaded from: classes2.dex */
public class c51 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public c51() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBaseReq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "topicType", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "topic", 1, false, null), com.tencent.mm.protobuf.j.c(6, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(7, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(8, "fromObjectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, "tabType", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "topicFilter", 8, false, pa6.class, null), com.tencent.mm.protobuf.j.b(11, "sectionInfo", 8, false, hm2.class, null), com.tencent.mm.protobuf.j.c(12, "fromType", 2, false, 0), com.tencent.mm.protobuf.j.b(13, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(14, "topicId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(15, "topic_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(16, "encryptedTopicId", 1, false, null), com.tencent.mm.protobuf.j.c(17, "innerTabType", 2, false, 0), com.tencent.mm.protobuf.j.c(18, "by_pass_info", 6, false, null), com.tencent.mm.protobuf.j.c(19, "roll_dir", 2, false, 0), com.tencent.mm.protobuf.j.c(21, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(22, "media_tab_type", 2, false, 0), com.tencent.mm.protobuf.j.c(24, "next_object_buffer", 6, false, null)});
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
