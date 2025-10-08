package gs4;

import bv4.m;
import com.tencent.mm.autogen.mmdata.rpt.SnsFakeVideoLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes4.dex */
public interface a extends m {
    static void mh(a aVar, int i16, int i17, String str, int i18, int i19, int i26, long j16, long j17, long j18, long j19, int i27, String str2, Boolean bool, Boolean bool2, String str3, int i28, Object obj) {
        int i29;
        String string;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportWorkStatus");
        }
        String workId = (i28 & 4) != 0 ? "" : str;
        int i36 = (i28 & 8) != 0 ? 0 : i18;
        int i37 = (i28 & 16) != 0 ? 0 : i19;
        int i38 = (i28 & 32) != 0 ? -1 : i26;
        long j26 = (i28 & 64) != 0 ? 0L : j16;
        long j27 = (i28 & 128) != 0 ? 0L : j17;
        long j28 = (i28 & 256) != 0 ? 0L : j18;
        long j29 = (i28 & 512) != 0 ? 0L : j19;
        int i39 = (i28 & 1024) != 0 ? 0 : i27;
        String encodeConfig = (i28 & 2048) != 0 ? "" : str2;
        long j36 = j29;
        Boolean bool3 = (i28 & 4096) != 0 ? null : bool;
        Boolean bool4 = (i28 & 8192) != 0 ? null : bool2;
        String outputVideoPath = (i28 & 16384) != 0 ? "" : str3;
        ((qc4.a) aVar).getClass();
        Boolean bool5 = bool3;
        o.g(workId, "workId");
        o.g(encodeConfig, "encodeConfig");
        o.g(outputVideoPath, "outputVideoPath");
        String str4 = encodeConfig;
        String str5 = outputVideoPath;
        m2.j("MicroMsg.FakeVideoTecReporter", "reportWorkStatus >> " + i17 + ", " + i37 + ", " + i38 + ", " + j27, null);
        SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
        snsFakeVideoLogStruct.f57633d = i17;
        snsFakeVideoLogStruct.f57634e = snsFakeVideoLogStruct.b("WorkId", workId, true);
        snsFakeVideoLogStruct.f57636g = i36;
        snsFakeVideoLogStruct.f57635f = i38;
        snsFakeVideoLogStruct.f57638i = j28;
        snsFakeVideoLogStruct.f57639j = j36;
        snsFakeVideoLogStruct.f57640k = j26;
        snsFakeVideoLogStruct.f57641l = j27;
        snsFakeVideoLogStruct.f57637h = i37;
        Boolean bool6 = Boolean.TRUE;
        snsFakeVideoLogStruct.f57644o = o.b(bool4, bool6) ? 1 : o.b(bool4, Boolean.FALSE) ? 2 : 0;
        snsFakeVideoLogStruct.f57646q = i39;
        snsFakeVideoLogStruct.f57647r = i16;
        if (i17 == 3 && i37 == 4007 && !x8.K0(str5)) {
            com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str5, true);
            snsFakeVideoLogStruct.f57645p = snsFakeVideoLogStruct.b("MixVideoInfo", (bVarC == null || (string = bVarC.toString()) == null) ? "" : i0.r(string, ",", ";", false), true);
        }
        if (x8.K0(str4)) {
            i29 = 0;
        } else {
            i29 = 0;
            snsFakeVideoLogStruct.f57643n = snsFakeVideoLogStruct.b("EncodeConfig", i0.r(str4, ",", ";", false), true);
        }
        snsFakeVideoLogStruct.f57642m = o.b(bool5, bool6) ? 1 : o.b(bool5, Boolean.FALSE) ? 2 : i29;
        snsFakeVideoLogStruct.k();
    }
}
