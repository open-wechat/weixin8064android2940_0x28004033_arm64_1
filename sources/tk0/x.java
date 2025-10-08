package tk0;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.MagicCardIndexSystemReporterStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f365153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f365154e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, t tVar) {
        super(0);
        this.f365153d = a0Var;
        this.f365154e = tVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Collection collectionValues = this.f365153d.f365088d.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        MagicCardIndexSystemReporterStruct magicCardIndexSystemReporterStruct = (MagicCardIndexSystemReporterStruct) n0.W(collectionValues);
        if (magicCardIndexSystemReporterStruct != null) {
            magicCardIndexSystemReporterStruct.f56207g = magicCardIndexSystemReporterStruct.b("Action", "JumpTo", true);
            String str = magicCardIndexSystemReporterStruct.f56208h;
            if (str == null || str.length() == 0) {
                magicCardIndexSystemReporterStruct.f56208h = magicCardIndexSystemReporterStruct.b("ExtraJson", "", true);
            }
            String str2 = magicCardIndexSystemReporterStruct.f56208h;
            kotlin.jvm.internal.o.f(str2, "getExtraJson(...)");
            JSONObject jSONObject = new JSONObject(wk5.i0.r(str2, ";", ",", false));
            jSONObject.put("JumpTo", this.f365154e.name());
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            magicCardIndexSystemReporterStruct.f56208h = magicCardIndexSystemReporterStruct.b("ExtraJson", wk5.i0.r(string, ",", ";", false), true);
            magicCardIndexSystemReporterStruct.l();
            String strN = magicCardIndexSystemReporterStruct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            m2.j("MagicCardIndexSystemReporter", "jump, struct: ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, ", ", false)), null);
        }
        return oh5.f0.f319900a;
    }
}
