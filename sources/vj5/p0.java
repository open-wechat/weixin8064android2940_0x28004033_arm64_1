package vj5;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class p0 {
    public static final String a(sj5.g gVar) {
        boolean z16;
        kotlin.jvm.internal.o.g(gVar, "<this>");
        String strH = gVar.h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        boolean z17 = true;
        if (!((HashSet) i0.f383619a).contains(strH)) {
            int i16 = 0;
            while (true) {
                if (i16 >= strH.length()) {
                    z16 = false;
                    break;
                }
                char cCharAt = strH.charAt(i16);
                if ((Character.isLetterOrDigit(cCharAt) || cCharAt == '_') ? false : true) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            if (!z16) {
                if (!(strH.length() == 0) && Character.isJavaIdentifierStart(strH.codePointAt(0))) {
                    z17 = false;
                }
            }
        }
        if (!z17) {
            String strH2 = gVar.h();
            kotlin.jvm.internal.o.f(strH2, "asString(...)");
            return strH2;
        }
        StringBuilder sb6 = new StringBuilder();
        String strH3 = gVar.h();
        kotlin.jvm.internal.o.f(strH3, "asString(...)");
        sb6.append("`".concat(strH3));
        sb6.append('`');
        return sb6.toString();
    }

    public static final String b(List pathSegments) {
        kotlin.jvm.internal.o.g(pathSegments, "pathSegments");
        StringBuilder sb6 = new StringBuilder();
        Iterator it = pathSegments.iterator();
        while (it.hasNext()) {
            sj5.g gVar = (sj5.g) it.next();
            if (sb6.length() > 0) {
                sb6.append(".");
            }
            sb6.append(a(gVar));
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final String c(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        kotlin.jvm.internal.o.g(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.o.g(lowerPrefix, "lowerPrefix");
        kotlin.jvm.internal.o.g(upperRendered, "upperRendered");
        kotlin.jvm.internal.o.g(upperPrefix, "upperPrefix");
        kotlin.jvm.internal.o.g(foldedPrefix, "foldedPrefix");
        if (!wk5.i0.w(lowerRendered, lowerPrefix, false) || !wk5.i0.w(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        String strConcat = foldedPrefix.concat(strSubstring);
        if (kotlin.jvm.internal.o.b(strSubstring, strSubstring2)) {
            return strConcat;
        }
        if (!d(strSubstring, strSubstring2)) {
            return null;
        }
        return strConcat + '!';
    }

    public static final boolean d(String lower, String upper) {
        kotlin.jvm.internal.o.g(lower, "lower");
        kotlin.jvm.internal.o.g(upper, "upper");
        if (!kotlin.jvm.internal.o.b(lower, wk5.i0.r(upper, "?", "", false)) && (!wk5.i0.l(upper, "?", false) || !kotlin.jvm.internal.o.b(lower.concat("?"), upper))) {
            if (!kotlin.jvm.internal.o.b("(" + lower + ")?", upper)) {
                return false;
            }
        }
        return true;
    }
}
