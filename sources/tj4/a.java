package tj4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a */
    public static final String f365058a = "https://" + w9.a(R.string.fy9) + "/__tmpl__/";

    public static void a(int i16) {
        b(908, i16, 1, true);
    }

    public static void b(int i16, int i17, int i18, boolean z16) {
        m2.j("ConstantsPreload", "id:%d, key:%d, valye:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        if (i16 > 0) {
            ql3.f.INSTANCE.idkeyStat(i16, i17, i18, false);
        }
        if (z16 && i16 != 908 && i16 != 0) {
            ql3.f.INSTANCE.idkeyStat(908L, i17, i18, false);
        }
        ql3.f.INSTANCE.c(15792, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public static void c(int i16) {
        d(i16, 1L);
    }

    public static void d(int i16, long j16) {
        ql3.f.INSTANCE.t(1009L, i16, j16);
    }
}
