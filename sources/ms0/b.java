package ms0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.autogen.mmdata.rpt.MaaSEventReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f306467a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static long f306468b;

    public static void b(b bVar, String str, MJError mJError, long j16, int i16, int i17, Object obj) throws JSONException {
        if ((i17 & 8) != 0) {
            i16 = a.f306466b;
        }
        bVar.a(str, mJError, j16, i16);
    }

    public static void d(b bVar, String str, long j16, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = a.f306466b;
        }
        bVar.c(str, j16, i16);
    }

    public final void a(String funName, MJError error, long j16, int i16) throws JSONException {
        o.g(funName, "funName");
        o.g(error, "error");
        JSONObject jSONObject = new JSONObject();
        MJError.MaasEC maasEC = error.f29625ec;
        jSONObject.put("ec", maasEC != null ? Integer.valueOf(maasEC.getErrorCode()) : null);
        jSONObject.put(StateEvent.Name.MESSAGE, error.message);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        e(100, funName, i0.r(string, ",", ";", false), j16, i16);
    }

    public final void c(String funName, long j16, int i16) {
        o.g(funName, "funName");
        e(100, funName, oa.b.SUCCESS, j16, i16);
    }

    public final void e(int i16, String str, String str2, long j16, int i17) {
        m2.j("MaasReport24945", "reportMMEvent() called with: eType = " + i16 + ", funName = " + str + ", result = " + str2 + ", callSpend = " + j16, null);
        MaaSEventReportStruct maaSEventReportStruct = new MaaSEventReportStruct();
        maaSEventReportStruct.f56081d = maaSEventReportStruct.b("sessionKey", a.f306465a, true);
        maaSEventReportStruct.f56082e = i17;
        maaSEventReportStruct.f56083f = i16;
        maaSEventReportStruct.f56084g = maaSEventReportStruct.b("maasVersionCode", "1038042", true);
        maaSEventReportStruct.f56099v = maaSEventReportStruct.b("asyncFuncName", str, true);
        maaSEventReportStruct.f56100w = maaSEventReportStruct.b("asyncFuncResult", str2, true);
        maaSEventReportStruct.f56101x = j16;
        long j17 = f306468b;
        f306468b = 1 + j17;
        maaSEventReportStruct.f56102y = j17;
        maaSEventReportStruct.k();
    }
}
