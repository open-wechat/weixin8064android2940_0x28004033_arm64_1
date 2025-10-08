package h43;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import java.util.Arrays;
import java.util.Map;
import nt0.g9;
import nt0.kc;
import nt0.n8;
import rg0.j1;

/* loaded from: classes4.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f259000d;

    /* renamed from: e */
    public final /* synthetic */ long f259001e;

    public d0(Map map, long j16) {
        this.f259000d = map;
        this.f259001e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        for (Map.Entry entry : this.f259000d.entrySet()) {
            String talker = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            StringBuilder sb6 = new StringBuilder("insertSysTip masMsgId:");
            long j16 = this.f259001e;
            sb6.append(j16);
            sb6.append(", talker:");
            sb6.append(talker);
            sb6.append(", svrId:");
            sb6.append(jLongValue);
            m2.j("MassSysTipHelper", sb6.toString(), null);
            i8 i8Var = new i8();
            i8Var.p1(2);
            i8Var.G1(talker);
            i8Var.C1(4);
            i8Var.i1(8388608);
            kotlin.jvm.internal.o.g(talker, "talker");
            StringBuilder sb7 = new StringBuilder("\n            <sysmsg type=\"sysmsgtemplate\">\n              <sysmsgtemplate>\n                <content_template type=\"tmpl_type_masssend_sys_tip\">\n                  <plain><![CDATA[]]></plain>\n                  <template><![CDATA[");
            String string2 = a3.f181960a.getString(R.string.m6a);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            Object[] objArr = new Object[1];
            if (j1.a()) {
                d3 d3VarN = ((o3) n8.b().r()).n(talker, true);
                Integer numValueOf = d3VarN != null ? Integer.valueOf(d3VarN.I) : null;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    string = a3.f181960a.getString(R.string.m6b);
                    kotlin.jvm.internal.o.d(string);
                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                    string = a3.f181960a.getString(R.string.m6c);
                    kotlin.jvm.internal.o.d(string);
                } else {
                    string = a3.f181960a.getString(R.string.m6d);
                    kotlin.jvm.internal.o.d(string);
                }
            } else {
                string = a3.f181960a.getString(R.string.m6d);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            objArr[0] = string;
            String str = String.format(string2, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            sb7.append(str);
            sb7.append(" $massend_msg_native_url$]]></template>\n                  <link_list>\n                    <link name=\"massend_msg_native_url\" type=\"link_massend_url\">\n                      <title>");
            sb7.append(a3.f181960a.getString(R.string.m6_));
            sb7.append("</title>\n                      <masssend_newxml_info>\n                        <newmsgid>");
            sb7.append(j16);
            sb7.append("</newmsgid>\n                      </masssend_newxml_info>\n                    </link>\n                  </link_list>\n                </content_template>\n              </sysmsgtemplate>\n            </sysmsg>\n        ");
            i8Var.g1(wk5.b0.b(sb7.toString()));
            i8Var.v1(jLongValue);
            i8Var.h1(g9.m(talker, kc.c() / 1000));
            i8Var.setType(10002);
            g9.x(i8Var);
        }
    }
}
