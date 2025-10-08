package sb5;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes13.dex */
public final class b extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f354634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f354636f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, String str, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f354634d = i16;
        this.f354635e = str;
        this.f354636f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f354634d, this.f354635e, this.f354636f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderLiveErrorReportStruct finderLiveErrorReportStruct = new FinderLiveErrorReportStruct();
        finderLiveErrorReportStruct.f54318e = this.f354634d;
        JSONObject jSONObject = new JSONObject(i0.t(this.f354635e, ";", ",", false, 4, null));
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVar = this.f354636f;
        jSONObject.put("leak_time", (jCurrentTimeMillis - dVar.f354642d) / 1000);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        finderLiveErrorReportStruct.f54319f = finderLiveErrorReportStruct.b("opMsg", strR, true);
        m2.j(dVar.f354639a, "checkLeakDetailReport leakJson: ".concat(strR), null);
        finderLiveErrorReportStruct.k();
        dVar.f354641c = "";
        dVar.f354642d = 0L;
        return f0.f319900a;
    }
}
