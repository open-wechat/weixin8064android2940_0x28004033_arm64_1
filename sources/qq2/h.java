package qq2;

import java.util.List;
import wk5.n0;

/* loaded from: classes7.dex */
public abstract class h {
    public static final String a() {
        return "flutter_revision:" + b();
    }

    public static final String b() {
        String str = com.tencent.mm.sdk.platformtools.z.f182630o;
        if (str == null || str.length() == 0) {
            return "";
        }
        String FLUTTER_SDK_VERSION = com.tencent.mm.sdk.platformtools.z.f182630o;
        kotlin.jvm.internal.o.f(FLUTTER_SDK_VERSION, "FLUTTER_SDK_VERSION");
        List listB0 = n0.b0(FLUTTER_SDK_VERSION, new String[]{"-"}, false, 0, 6, null);
        return listB0.size() > 1 ? (String) listB0.get(1) : "";
    }
}
