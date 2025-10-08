package wq4;

/* loaded from: classes2.dex */
public class yg2 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public yg2() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(5, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.b(6, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(7, "poi", 1, false, null), com.tencent.mm.protobuf.j.c(8, "from_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(9, "from_type", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "from_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "tab_id", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "poi_name", 1, false, null), com.tencent.mm.protobuf.j.c(13, "address", 1, false, null), com.tencent.mm.protobuf.j.c(14, "city", 1, false, null), com.tencent.mm.protobuf.j.c(15, "country", 1, false, null), com.tencent.mm.protobuf.j.c(16, "prefetch", 2, false, 0), com.tencent.mm.protobuf.j.c(17, "building_id", 1, false, null), com.tencent.mm.protobuf.j.c(18, "floor_name", 1, false, null), com.tencent.mm.protobuf.j.c(19, "media_tab_type", 2, false, 0), com.tencent.mm.protobuf.j.c(20, "jump_info_to_poistream_by_pass", 1, false, null)});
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
