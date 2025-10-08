package la5;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import ph5.d0;
import wk5.m;
import wk5.n0;
import wk5.p0;
import wk5.q;
import wk5.u;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a */
    public static final g f297063a = new g();

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(List lines) {
        o.g(lines, "lines");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = lines.iterator();
        while (true) {
            boolean z16 = false;
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String log = (String) next;
            o.g(log, "log");
            int I = n0.I(log, String.valueOf(Process.myPid()), 0, false, 6, null);
            if (I >= 0) {
                String pattern = "^" + Process.myPid() + " \\d+ [A-Z] (MicroMsg\\.\\w+)";
                o.g(pattern, "pattern");
                Pattern patternCompile = Pattern.compile(pattern);
                o.f(patternCompile, "compile(...)");
                String strSubstring = log.substring(I);
                o.f(strSubstring, "substring(...)");
                Matcher matcher = patternCompile.matcher(strSubstring);
                o.f(matcher, "matcher(...)");
                m mVarA = u.a(matcher, 0, strSubstring);
                if (mVarA != null && (!((q) mVarA).a().isEmpty())) {
                    z16 = true;
                }
                if (z16) {
                    str = (String) ph5.n0.g0(((q) mVarA).a());
                }
            }
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(next);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getKey() != null) {
                Object key = entry.getKey();
                o.d(key);
                if ((((CharSequence) key).length() > 0) && (!((Collection) entry.getValue()).isEmpty())) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    int size = ((List) entry.getValue()).size();
                    m2.s("MicroMsg.LogcatInspector", "LogcatLeaking: " + size, null);
                    linkedHashMap2.put("size", Integer.valueOf(size));
                    List<String> listI0 = ph5.n0.I0((Iterable) entry.getValue(), 5);
                    ArrayList arrayList2 = new ArrayList(d0.q(listI0, 10));
                    for (String str2 : listI0) {
                        m2.s("MicroMsg.LogcatInspector", "LogcatLeaking: " + str2, null);
                        arrayList2.add(p0.y0(str2, 200));
                    }
                    linkedHashMap2.put("logs", arrayList2);
                    if (nl.o.a()) {
                        zn.a.a(1, "errLog", null, linkedHashMap2, "logcat", entry.getKey(), String.valueOf(size));
                    }
                }
            }
        }
    }
}
