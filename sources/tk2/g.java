package tk2;

import di5.l;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class g {
    public g() {
        a("execSql", a.f365176d);
        a("sendGifts", b.f365177d);
        a("redDot", new c(this));
        a("dropFrameTest", new d(this));
        a("audioChange", new e(this));
        a("disableGuide", new f(this));
    }

    public final void a(String cmd, l shell) {
        HashMap map = h.f365182a;
        o.g(cmd, "cmd");
        o.g(shell, "shell");
        HashMap map2 = h.f365182a;
        Locale locale = Locale.getDefault();
        o.f(locale, "getDefault(...)");
        String lowerCase = cmd.toLowerCase(locale);
        o.f(lowerCase, "toLowerCase(...)");
        map2.put(lowerCase, shell);
    }
}
