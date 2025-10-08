package gl0;

import android.app.ApplicationExitInfo;

/* loaded from: classes11.dex */
public abstract class t3 {
    public static final String a(ApplicationExitInfo applicationExitInfo) {
        kotlin.jvm.internal.o.g(applicationExitInfo, "<this>");
        String string = applicationExitInfo.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (!wk5.n0.y(string, ") subreason=", false)) {
            return "";
        }
        String strSubstring = string.substring(wk5.n0.I(string, ") subreason=", 0, false, 6, null) + 12);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        if (!wk5.n0.y(strSubstring, " (", false)) {
            return "";
        }
        String strSubstring2 = strSubstring.substring(0, wk5.n0.I(strSubstring, " (", 0, false, 6, null));
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        return strSubstring2;
    }
}
