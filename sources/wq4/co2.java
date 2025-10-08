package wq4;

import com.google.android.gms.common.stats.LoggingConstants;

/* loaded from: classes2.dex */
public class co2 extends com.tencent.mm.protobuf.e implements lo3 {
    public co2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, LoggingConstants.LOG_FILE_PREFIX, 8, true, u06.class, null), com.tencent.mm.protobuf.j.c(3, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.b(4, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(5, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(7, "clientTimeMs", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(8, "megaVideoStatus", 8, false, x84.class, null)});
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
