package ai5;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.d0;
import ph5.p0;
import wk5.n0;

/* loaded from: classes6.dex */
public abstract class n {
    public static final int a(String str) {
        int iH;
        int iH2 = n0.H(str, File.separatorChar, 0, false, 4, null);
        if (iH2 != 0) {
            if (iH2 > 0 && str.charAt(iH2 - 1) == ':') {
                return iH2 + 1;
            }
            if (iH2 == -1 && n0.B(str, ':', false, 2, null)) {
                return str.length();
            }
            return 0;
        }
        if (str.length() > 1) {
            char cCharAt = str.charAt(1);
            char c16 = File.separatorChar;
            if (cCharAt == c16 && (iH = n0.H(str, c16, 2, false, 4, null)) >= 0) {
                int iH3 = n0.H(str, File.separatorChar, iH + 1, false, 4, null);
                return iH3 >= 0 ? iH3 + 1 : str.length();
            }
        }
        return 1;
    }

    public static final d b(File file) {
        List list;
        kotlin.jvm.internal.o.g(file, "<this>");
        String path = file.getPath();
        kotlin.jvm.internal.o.d(path);
        int iA = a(path);
        String strSubstring = path.substring(0, iA);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iA);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            list = p0.f327427d;
        } else {
            List listA0 = n0.a0(strSubstring2, new char[]{File.separatorChar}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(d0.q(listA0, 10));
            Iterator it = listA0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new d(new File(strSubstring), list);
    }
}
