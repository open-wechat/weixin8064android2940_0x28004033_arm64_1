package s82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(v vVar) {
        super(1);
        this.f353776d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        FinderLiveKTVReportStruct it = (FinderLiveKTVReportStruct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("revertInt", this.f353776d.f353807n);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        it.q(i0.r(string, ",", ";", false));
        return f0.f319900a;
    }
}
