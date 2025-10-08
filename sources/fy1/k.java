package fy1;

import com.tencent.mm.autogen.mmdata.rpt.U0CgiCConfigResultStruct;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes4.dex */
public abstract class k {
    static {
        new j(null);
    }

    public static final void a(long j16, int i16) {
        U0CgiCConfigResultStruct u0CgiCConfigResultStruct = new U0CgiCConfigResultStruct();
        u0CgiCConfigResultStruct.f58436d = (int) j16;
        u0CgiCConfigResultStruct.f58437e = i16;
        u0CgiCConfigResultStruct.k();
    }

    public static final void b(long j16) {
        g0.INSTANCE.idkeyStat(932L, j16, 1L, false);
    }
}
