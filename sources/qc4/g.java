package qc4;

import com.tencent.mm.autogen.mmdata.rpt.SnsFakeVideoLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f335536a = new g();

    public final void a(int i16, String workTagId, int i17, int i18) {
        o.g(workTagId, "workTagId");
        m2.j("MicroMsg.FakeVideoTecReporter", "reportUploadAction >> workTagId: " + workTagId + ", action: " + i16 + ", lastWorkType: " + i17 + ", currentWorkType: " + i18, null);
        SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
        snsFakeVideoLogStruct.f57634e = snsFakeVideoLogStruct.b("WorkId", workTagId, true);
        snsFakeVideoLogStruct.f57633d = i16;
        snsFakeVideoLogStruct.f57636g = i17;
        snsFakeVideoLogStruct.f57637h = i18;
        snsFakeVideoLogStruct.k();
    }
}
