package h21;

import android.content.Context;

/* loaded from: classes6.dex */
public abstract class j2 {
    public static final String a(Context context, String str) {
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        if (str == null) {
            str = "";
        }
        String strA = zc1.o0.a(context, str, (zc1.n0) uc.f.a(zc1.n0.class));
        kotlin.jvm.internal.o.d(strA);
        if (!wk5.n0.y(strA, "MiniProgramEnv/android", false)) {
            strA = strA.concat(" MiniProgramEnv/android");
        }
        kotlin.jvm.internal.o.d(strA);
        return strA;
    }
}
