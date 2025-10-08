package py1;

import java.util.regex.Pattern;
import kotlin.jvm.internal.q;
import vn.t;
import wk5.n0;

/* loaded from: classes6.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f331840d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str = (String) t.c().get("Hardware");
        if ((str == null || n0.K(str)) || !n0.A(str, ",", false, 2, null)) {
            return str;
        }
        Pattern patternCompile = Pattern.compile(",");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll(" ");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }
}
