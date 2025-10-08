package au0;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class z {
    public z(kotlin.jvm.internal.i iVar) {
    }

    public static final String a(z zVar, long j16, String str) {
        zVar.getClass();
        if (j16 > 0) {
            String str2 = new SimpleDateFormat(str, Locale.getDefault()).format(new Date(j16));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            return str2;
        }
        return j16 + "ms";
    }
}
