package wq4;

/* loaded from: classes7.dex */
public class x81 extends com.tencent.mm.protobuf.e implements lo3 {
    public x81() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "biz_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(6, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "cur_volume", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "cur_song_id", 2, false, 0), com.tencent.mm.protobuf.j.c(10, "cur_song_ratio", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "action", 2, false, 0), com.tencent.mm.protobuf.j.b(12, "new_cur_brief_music_infos", 8, false, lg1.class, null)});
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
