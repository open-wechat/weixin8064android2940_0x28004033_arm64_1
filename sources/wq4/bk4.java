package wq4;

/* loaded from: classes9.dex */
public class bk4 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public bk4() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "KeyBuf", 8, false, nh5.class, null), com.tencent.mm.protobuf.j.c(4, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(5, "new_life_expose", 8, false, uj4.class, null), com.tencent.mm.protobuf.j.c(6, "client_ai_info", 6, false, null), com.tencent.mm.protobuf.j.b(7, "client_status", 8, false, rp2.class, null), com.tencent.mm.protobuf.j.c(8, "multi_finder_username", 1, true, null), com.tencent.mm.protobuf.j.c(9, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(10, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.b(11, "entrance_expose_content", 8, false, fh0.class, null), com.tencent.mm.protobuf.j.c(12, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(13, "reliable_notify_buff", 6, false, null), com.tencent.mm.protobuf.j.c(15, "lbs_cache_time", 2, false, 0)});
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
