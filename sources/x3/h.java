package x3;

import android.content.res.Resources;
import android.os.Build;

/* loaded from: classes11.dex */
public abstract class h {

    /* renamed from: a */
    public static final p f419675a;

    /* renamed from: b */
    public static final t0.g f419676b;

    static {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 29) {
            f419675a = new m();
        } else if (i16 >= 28) {
            f419675a = new l();
        } else if (i16 >= 26) {
            f419675a = new k();
        } else {
            if (j.f419684c != null) {
                f419675a = new j();
            } else {
                f419675a = new i();
            }
        }
        f419676b = new t0.g(16);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Typeface a(android.content.Context r6, w3.f r7, android.content.res.Resources r8, int r9, java.lang.String r10, int r11, int r12, w3.p r13, android.os.Handler r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.h.a(android.content.Context, w3.f, android.content.res.Resources, int, java.lang.String, int, int, w3.p, android.os.Handler, boolean):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i16, String str, int i17, int i18) {
        return resources.getResourcePackageName(i16) + '-' + str + '-' + i17 + '-' + i16 + '-' + i18;
    }
}
