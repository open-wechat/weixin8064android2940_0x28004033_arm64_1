package fs4;

import com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes14.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f233201a = new d0();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f233202b = new HashMap();

    public static final void a(d0 d0Var, String str, JSONObject jSONObject) {
        d0Var.getClass();
        q qVar = (q) f233202b.get(str);
        if (qVar != null) {
            jSONObject.put("compressType", qVar.f233286h);
            jSONObject.put("encodeType", qVar.f233287i);
            jSONObject.put("uploadMs", qVar.f233283e);
            jSONObject.put("uploadRawMs", qVar.f233285g);
            jSONObject.put("compressMs", qVar.f233281c);
            jSONObject.put("sendSuccMs", System.currentTimeMillis() - qVar.f233280b);
            jSONObject.put("rawVideoHitCacheType", qVar.f233290l);
            jSONObject.put("videoHitCacheType", qVar.f233289k);
            jSONObject.put("unCompressReason", qVar.f233288j);
        }
    }

    public static final VideoSendReporterStruct b(d0 d0Var, VideoSendReporterStruct videoSendReporterStruct) {
        d0Var.getClass();
        VideoSendReporterStruct videoSendReporterStruct2 = new VideoSendReporterStruct();
        videoSendReporterStruct2.f58698g = videoSendReporterStruct2.b("ToUsername", videoSendReporterStruct.f58698g, true);
        videoSendReporterStruct2.f58699h = videoSendReporterStruct.f58699h;
        videoSendReporterStruct2.f58695d = videoSendReporterStruct2.b("SessionId", videoSendReporterStruct.f58695d, true);
        videoSendReporterStruct2.f58701j = videoSendReporterStruct.f58701j;
        videoSendReporterStruct2.f58700i = videoSendReporterStruct.f58700i;
        videoSendReporterStruct2.f58697f = videoSendReporterStruct.f58697f;
        videoSendReporterStruct2.f58696e = videoSendReporterStruct.f58696e;
        videoSendReporterStruct2.f58704m = videoSendReporterStruct2.b("ExtraInfo", videoSendReporterStruct.f58704m, true);
        return videoSendReporterStruct2;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct c(fs4.d0 r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fs4.d0.c(fs4.d0, java.lang.String):com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct");
    }

    public final void d(String str) {
        if (str == null) {
            return;
        }
        ((t0) t0.f344539d).b(new r(str), "MicroMsg.VideoSendReporter");
    }

    public final void e(String str, int i16, int i17) {
        if (str == null) {
            return;
        }
        ((t0) t0.f344539d).b(new s(str, i16, i17), "MicroMsg.VideoSendReporter");
    }

    public final void f(String str, int i16) {
        if (str == null) {
            return;
        }
        ((t0) t0.f344539d).b(new v(str, i16), "MicroMsg.VideoSendReporter");
    }

    public final void g(String str, int i16) {
        if (str == null) {
            return;
        }
        ((t0) t0.f344539d).b(new w(str, i16), "MicroMsg.VideoSendReporter");
    }

    public final void h(String str) {
        if (str == null) {
            return;
        }
        ((t0) t0.f344539d).b(new x(str), "MicroMsg.VideoSendReporter");
    }

    public final void i(String str, long j16) {
        m2.j("nero", "reportSendSuccess: " + str, null);
        if (str == null) {
            return;
        }
        ((t0) t0.f344539d).b(new a0(str, j16), "MicroMsg.VideoSendReporter");
    }

    public final void j(String str, String str2, long j16, long j17, long j18, long j19, boolean z16) {
        if (str2 == null) {
            return;
        }
        ((t0) t0.f344539d).b(new b0(str2, str, j16, j18, j17, z16, j19), "MicroMsg.VideoSendReporter");
    }

    public final void k(String str, String str2, int i16, long j16, long j17, long j18, long j19, boolean z16, int i17) {
        if (str2 == null) {
            return;
        }
        ((t0) t0.f344539d).b(new c0(str2, j16, j17, j18, z16, j19, str, i17, i16), "MicroMsg.VideoSendReporter");
    }
}
