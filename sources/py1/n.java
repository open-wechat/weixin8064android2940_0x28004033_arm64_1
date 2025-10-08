package py1;

import android.util.TypedValue;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.mmdata.rpt.ResortZipStartTimeReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;
import wk5.n0;

/* loaded from: classes11.dex */
public final class n extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f331842d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ArrayList arrayList) {
        super(0);
        this.f331842d = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        for (j jVar : this.f331842d) {
            if (jVar != null) {
                o oVar = o.f331843a;
                int i16 = jVar.f331836g;
                if (i16 != -1) {
                    try {
                        TypedValue typedValue = new TypedValue();
                        a3.f181960a.getResources().getValue(i16, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        if (charSequence == null || (string = charSequence.toString()) == null) {
                            string = "";
                        }
                        jVar.f331833d = string;
                    } catch (Throwable th6) {
                        m2.n("MMResReporter", th6, "validate err", new Object[0]);
                    }
                }
                String str = jVar.f331833d;
                if (!(str == null || n0.K(str))) {
                    try {
                        int iB = oVar.b(jVar);
                        String str2 = z.f51272c;
                        ResortZipStartTimeReportStruct resortZipStartTimeReportStruct = new ResortZipStartTimeReportStruct();
                        String strReplaceAll = jVar.f331833d;
                        if (!(strReplaceAll == null || n0.K(strReplaceAll)) && n0.A(strReplaceAll, ",", false, 2, null)) {
                            Pattern patternCompile = Pattern.compile(",");
                            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                            strReplaceAll = patternCompile.matcher(strReplaceAll).replaceAll("-");
                            kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                        }
                        resortZipStartTimeReportStruct.f57075g = resortZipStartTimeReportStruct.b("resourceName", strReplaceAll, true);
                        resortZipStartTimeReportStruct.f57076h = jVar.f331835f;
                        resortZipStartTimeReportStruct.f57074f = jVar.f331834e;
                        resortZipStartTimeReportStruct.f57079k = iB;
                        resortZipStartTimeReportStruct.f57077i = resortZipStartTimeReportStruct.b("cpuModel", (String) ((oh5.n) o.f331847e).getValue(), true);
                        resortZipStartTimeReportStruct.f57078j = ((Number) ((oh5.n) o.f331848f).getValue()).intValue();
                        resortZipStartTimeReportStruct.f57080l = resortZipStartTimeReportStruct.b("processName", str2, true);
                        resortZipStartTimeReportStruct.k();
                        if (m2.g() <= 1) {
                            String strN = resortZipStartTimeReportStruct.n();
                            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                            i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false);
                        }
                    } catch (Throwable th7) {
                        m2.n("MMResReporter", th7, "report err", new Object[0]);
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
