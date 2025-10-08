package nl2;

import ac5.p;
import com.tencent.mm.autogen.mmdata.rpt.finder_live_fluent_reportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes11.dex */
public final class b {
    public final void a(p uniqueTag, a reportStruct) {
        o.g(uniqueTag, "uniqueTag");
        o.g(reportStruct, "reportStruct");
        m2.j("TrendsReporter", "uniqueTag=" + uniqueTag + " report=" + reportStruct, null);
        finder_live_fluent_reportStruct finder_live_fluent_reportstruct = new finder_live_fluent_reportStruct();
        finder_live_fluent_reportstruct.f60195d = reportStruct.f312676a;
        finder_live_fluent_reportstruct.f60196e = 2;
        finder_live_fluent_reportstruct.f60197f = reportStruct.f312677b;
        String string = reportStruct.f312678c.toString();
        o.f(string, "toString(...)");
        finder_live_fluent_reportstruct.f60198g = finder_live_fluent_reportstruct.b("result", i0.r(string, ",", ";", false), true);
        Map map = reportStruct.f312679d;
        if (map != null) {
            Map map2 = map.isEmpty() ^ true ? map : null;
            if (map2 != null) {
                String string2 = new JSONObject(map2).toString();
                o.f(string2, "toString(...)");
                finder_live_fluent_reportstruct.f60199h = finder_live_fluent_reportstruct.b("extraJson", i0.r(string2, ",", ";", false), true);
            }
        }
        finder_live_fluent_reportstruct.k();
    }
}
