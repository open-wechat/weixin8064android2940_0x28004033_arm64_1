package eg1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuffer f221189a = new StringBuffer();

    public void a(String str, String str2) {
        c(str);
        boolean zK0 = x8.K0(str2);
        StringBuffer stringBuffer = this.f221189a;
        if (zK0) {
            stringBuffer.append("");
        } else if (str2.contains("]]>")) {
            stringBuffer.append("<![CDATA[" + x8.p(str2) + "]]>");
        } else {
            stringBuffer.append("<![CDATA[" + str2 + "]]>");
        }
        b(str);
    }

    public void b(String str) {
        this.f221189a.append("</" + str + ">");
    }

    public void c(String str) {
        this.f221189a.append("<" + str + ">");
    }

    public void d(String str, Map map) {
        StringBuffer stringBuffer = this.f221189a;
        stringBuffer.append("<" + str);
        for (String str2 : map.keySet()) {
            stringBuffer.append(" " + str2 + " =  \"" + ((String) map.get(str2)) + "\" ");
        }
        stringBuffer.append(">");
        map.clear();
    }
}
