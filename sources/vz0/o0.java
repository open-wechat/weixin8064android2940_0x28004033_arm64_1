package vz0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Arrays;

@cv4.b
/* loaded from: classes.dex */
public final class o0 extends bv4.w implements com.tencent.mm.contact.i {
    public final String aa() {
        StringBuilder sb6 = new StringBuilder("\n            <sysmsg type=\"sysmsgtemplate\">\n              <sysmsgtemplate>\n                <content_template type=\"unavailable_account_tip\">\n                  <plain><![CDATA[]]></plain>\n                  <template><![CDATA[");
        String string = a3.f181960a.getString(R.string.d49);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str, "format(...)");
        sb6.append(str);
        sb6.append(" $unavailable_tips_detail$]]></template>\n                  <link_list>\n                    <link name=\"unavailable_tips_detail\" type=\"link_unavailable_tips_url\">\n                      <title>");
        sb6.append(a3.f181960a.getString(R.string.zl));
        sb6.append("</title>\n                    </link>\n                  </link_list>\n                </content_template>\n              </sysmsgtemplate>\n            </sysmsg>\n        ");
        return wk5.b0.b(sb6.toString());
    }
}
