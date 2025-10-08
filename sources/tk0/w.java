package tk0;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.MagicCardIndexSystemReporterStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f365149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f365150e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f365151f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f365152g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a aVar, String str, int i16, Map map) {
        super(0);
        this.f365149d = aVar;
        this.f365150e = str;
        this.f365151f = i16;
        this.f365152g = map;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        MagicCardIndexSystemReporterStruct magicCardIndexSystemReporterStruct = new MagicCardIndexSystemReporterStruct();
        a aVar = this.f365149d;
        magicCardIndexSystemReporterStruct.f56207g = magicCardIndexSystemReporterStruct.b("Action", aVar.name(), true);
        magicCardIndexSystemReporterStruct.f56204d = magicCardIndexSystemReporterStruct.b("BizScene", this.f365150e, true);
        magicCardIndexSystemReporterStruct.f56206f = aVar == a.f365083e ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("GroupId", this.f365151f);
        for (Map.Entry entry : this.f365152g.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        magicCardIndexSystemReporterStruct.f56208h = magicCardIndexSystemReporterStruct.b("ExtraJson", wk5.i0.r(string, ",", ";", false), true);
        magicCardIndexSystemReporterStruct.l();
        String strN = magicCardIndexSystemReporterStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MagicCardIndexSystemReporter", "expt struct: ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, ", ", false)), null);
        return oh5.f0.f319900a;
    }
}
