package r82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ae2.p f343260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(ae2.p pVar) {
        super(1);
        this.f343260d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String str;
        String str2;
        dm.g gVar;
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ae2.p pVar = this.f343260d;
        rw.a aVar = pVar.f2675b;
        if (aVar != null && (gVar = aVar.f350235e) != null) {
            it.f54334k = gVar.field_retCode;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("httpCode", gVar.field_httpStatusCode);
            jSONObject.put("responseHeader", gVar.field_httpResponseHeader);
            jSONObject.put("serverIp", gVar.field_serverIP);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            it.p(wk5.i0.r(string, ",", ";", false));
        }
        rw.a aVar2 = pVar.f2675b;
        String str3 = "";
        if (aVar2 == null || (str = aVar2.f350236f) == null) {
            str = "";
        }
        it.q(str);
        if (pVar.f2674a == ae2.c.f2589f) {
            if (aVar2 != null && (str2 = aVar2.f350234d) != null) {
                str3 = str2;
            }
            it.p(str3);
        }
        return oh5.f0.f319900a;
    }
}
