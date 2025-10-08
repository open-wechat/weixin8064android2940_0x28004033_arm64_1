package tk0;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.MagicCardIndexSystemReporterStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f365160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f365161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f365162f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f365163g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f365164h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f365165i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f365166m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Map f365167n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a aVar, a0 a0Var, String str, String str2, String str3, boolean z16, String str4, Map map) {
        super(0);
        this.f365160d = aVar;
        this.f365161e = a0Var;
        this.f365162f = str;
        this.f365163g = str2;
        this.f365164h = str3;
        this.f365165i = z16;
        this.f365166m = str4;
        this.f365167n = map;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        a aVar = a.f365084f;
        String str = this.f365162f;
        a0 a0Var = this.f365161e;
        a aVar2 = this.f365160d;
        if ((aVar2 != aVar || !a0Var.f365088d.containsKey(str)) && (aVar2 != a.f365085g || a0Var.f365088d.containsKey(str))) {
            MagicCardIndexSystemReporterStruct magicCardIndexSystemReporterStruct = new MagicCardIndexSystemReporterStruct();
            magicCardIndexSystemReporterStruct.f56207g = magicCardIndexSystemReporterStruct.b("Action", aVar2.name(), true);
            magicCardIndexSystemReporterStruct.f56204d = magicCardIndexSystemReporterStruct.b("BizScene", this.f365163g, true);
            magicCardIndexSystemReporterStruct.f56205e = magicCardIndexSystemReporterStruct.b("BizSubScene", this.f365164h, true);
            magicCardIndexSystemReporterStruct.f56206f = this.f365165i ? 1 : 0;
            magicCardIndexSystemReporterStruct.f56209i = magicCardIndexSystemReporterStruct.b("TraceId", this.f365166m, true);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : this.f365167n.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            magicCardIndexSystemReporterStruct.f56208h = magicCardIndexSystemReporterStruct.b("ExtraJson", wk5.i0.r(string, ",", ";", false), true);
            magicCardIndexSystemReporterStruct.l();
            if (aVar2 == a.f365084f) {
                a0Var.f365088d.put(str, magicCardIndexSystemReporterStruct);
            } else if (aVar2 == a.f365085g) {
                a0Var.f365088d.remove(str);
            }
            String strN = magicCardIndexSystemReporterStruct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            m2.j("MagicCardIndexSystemReporter", "report struct: ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, ", ", false)), null);
        }
        return oh5.f0.f319900a;
    }
}
