package as;

import bs.b0;
import com.tencent.mm.pluginsdk.model.r3;
import java.util.Locale;
import ph5.z;

@cv4.b
/* loaded from: classes13.dex */
public final class u extends bv4.w implements b0 {
    public boolean aa(String str) {
        if (str != null) {
            String[] strArr = r3.f179143a;
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            if (z.E(strArr, lowerCase)) {
                return true;
            }
        }
        return false;
    }
}
