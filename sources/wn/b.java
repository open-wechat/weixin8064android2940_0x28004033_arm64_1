package wn;

import com.tencent.mm.vfs.u6;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;
import ph5.q0;
import wk5.c;
import wm5.d;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f393993a = new b();

    public final Map a(String cgroup) {
        o.g(cgroup, "cgroup");
        if (cgroup.length() == 0) {
            return q0.f327432d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i16 = 0;
        for (Object obj : n0.v0(wk5.n0.b0(cgroup, new String[]{"\n"}, false, 0, 6, null))) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            String input = (String) obj;
            if (!(wk5.n0.q0(input).toString().length() == 0)) {
                List listB0 = wk5.n0.b0(input, new String[]{":"}, false, 0, 6, null);
                if (listB0.size() == 3) {
                    Object obj2 = listB0.get(1);
                    CharSequence input2 = (CharSequence) listB0.get(2);
                    Pattern patternCompile = Pattern.compile("[0-9]\\d*");
                    o.f(patternCompile, "compile(...)");
                    o.g(input2, "input");
                    String strReplaceAll = patternCompile.matcher(input2).replaceAll("?");
                    o.f(strReplaceAll, "replaceAll(...)");
                    linkedHashMap.put(obj2, strReplaceAll);
                } else {
                    Pattern patternCompile2 = Pattern.compile("[0-9]\\d*");
                    o.f(patternCompile2, "compile(...)");
                    o.g(input, "input");
                    String strReplaceAll2 = patternCompile2.matcher(input).replaceAll("?");
                    o.f(strReplaceAll2, "replaceAll(...)");
                    linkedHashMap.put("line" + i16, strReplaceAll2);
                }
            }
            i16 = i17;
        }
        return linkedHashMap;
    }

    public final String b(int i16) {
        String str;
        if (i16 <= 0) {
            str = "/proc/self/cgroup";
        } else {
            try {
                str = "/proc/self/task/" + i16 + "/cgroup";
            } catch (Exception unused) {
                return "";
            }
        }
        u6 u6Var = new u6(str);
        try {
            String strD = d.d(u6Var, c.f393260a);
            o.f(strD, "toString(...)");
            ai5.b.a(u6Var, null);
            return strD;
        } finally {
        }
    }
}
