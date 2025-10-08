package wq4;

import com.tencent.map.geolocation.sapp.TencentLocation;

/* loaded from: classes2.dex */
public class n31 extends com.tencent.mm.protobuf.e implements lo3 {
    public n31() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "native_drama_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "from_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, TencentLocation.EXTRA_DIRECTION, 2, false, 0), com.tencent.mm.protobuf.j.c(6, "up_lastbuffer", 6, false, null), com.tencent.mm.protobuf.j.c(7, "down_lastbuffer", 6, false, null), com.tencent.mm.protobuf.j.c(8, "consumer_mode", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "export_from_object_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "export_native_drama_id", 1, false, null)});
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
