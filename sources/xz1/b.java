package xz1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.jl0;

/* loaded from: classes4.dex */
public abstract class b {
    public static jl0 a(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        jl0 jl0Var = new jl0();
        jl0Var.f402503d = x8.O((String) map.get(str + ".itemshowtype"), -1);
        jl0Var.f402517u = x8.O((String) map.get(str + ".ispaysubscribe"), -1);
        jl0Var.f402504e = x8.O((String) map.get(str + ".nativepage"), 0);
        jl0Var.f402505f = x8.O((String) map.get(str + ".width"), 0);
        jl0Var.f402506g = x8.O((String) map.get(str + ".height"), 0);
        jl0Var.f402507h = x8.O((String) map.get(str + ".pubtime"), 0);
        jl0Var.f402508i = x8.O((String) map.get(str + ".duration"), 0);
        jl0Var.f402512p = x8.O((String) map.get(str + ".funcflag"), 0);
        jl0Var.f402509m = (String) map.get(str + ".vid");
        jl0Var.f402510n = (String) map.get(str + ".srcusername");
        jl0Var.f402511o = (String) map.get(str + ".srcdisplayname");
        jl0Var.f402514r = (String) map.get(str + ".cover");
        return jl0Var;
    }

    public static jl0 b(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        jl0 jl0Var = new jl0();
        jl0Var.f402509m = (String) map.get(str + ".vid");
        jl0Var.f402516t = (String) map.get(str + ".videourl");
        jl0Var.f402515s = (String) map.get(str + ".mpurl");
        jl0Var.f402510n = (String) map.get(str + ".bizusrname");
        jl0Var.f402511o = (String) map.get(str + ".biznickname");
        jl0Var.f402514r = (String) map.get(str + ".thumburl");
        jl0Var.f402505f = (int) x8.K((String) map.get(str + ".thumbwidth"), 0.0f);
        jl0Var.f402506g = (int) x8.K((String) map.get(str + ".thumbheight"), 0.0f);
        jl0Var.f402508i = (int) x8.K((String) map.get(str + ".duration"), 0.0f);
        return jl0Var;
    }

    public static String c(jl0 jl0Var) {
        StringBuffer stringBuffer = new StringBuffer("<appmsgshareitem><vid>");
        if (jl0Var == null) {
            return "";
        }
        stringBuffer.append(x8.p(jl0Var.f402509m));
        stringBuffer.append("</vid><srcusername>");
        stringBuffer.append(x8.p(jl0Var.f402510n));
        stringBuffer.append("</srcusername><srcdisplayname>");
        stringBuffer.append(x8.p(jl0Var.f402511o));
        stringBuffer.append("</srcdisplayname><cover>");
        stringBuffer.append(x8.p(jl0Var.f402514r));
        stringBuffer.append("</cover><itemshowtype>");
        stringBuffer.append(jl0Var.f402503d);
        stringBuffer.append("</itemshowtype><ispaysubscribe>");
        stringBuffer.append(jl0Var.f402517u);
        stringBuffer.append("</ispaysubscribe><nativepage>");
        stringBuffer.append(jl0Var.f402504e);
        stringBuffer.append("</nativepage><width>");
        stringBuffer.append(jl0Var.f402505f);
        stringBuffer.append("</width><height>");
        stringBuffer.append(jl0Var.f402506g);
        stringBuffer.append("</height><pubtime>");
        stringBuffer.append(jl0Var.f402507h);
        stringBuffer.append("</pubtime><duration>");
        stringBuffer.append(jl0Var.f402508i);
        stringBuffer.append("</duration><funcflag>");
        stringBuffer.append(jl0Var.f402512p);
        stringBuffer.append("</funcflag></appmsgshareitem>");
        return stringBuffer.toString();
    }
}
