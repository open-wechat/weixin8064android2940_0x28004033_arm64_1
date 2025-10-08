package js4;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.v;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wxmm.v2helper;

/* loaded from: classes7.dex */
public abstract class b {
    public static float a(int i16) {
        switch (i16) {
            case 0:
                return 0.8f;
            case 1:
            default:
                return 1.0f;
            case 2:
                return 1.1f;
            case 3:
                return 1.12f;
            case 4:
                return 1.125f;
            case 5:
                return 1.4f;
            case 6:
                return 1.55f;
            case 7:
                return 1.65f;
        }
    }

    public static float b(Context context) {
        if (r4.H(a3.e()).contains("current_text_size_scale_key")) {
            return r4.H(a3.e()).getFloat("current_text_size_scale_key", 1.0f);
        }
        if (context == null) {
            return 1.0f;
        }
        float f16 = context.getSharedPreferences(a3.e(), 0).getFloat("current_text_size_scale_key", 1.0f);
        r4.H(a3.e()).putFloat("current_text_size_scale_key", f16);
        m2.j("MicroMsg.FontUtil", "CURRENT_TEXT_SIZE_KEY put result:%s, currentFont:%s", Boolean.TRUE, Float.valueOf(f16));
        return f16;
    }

    public static float c(Context context) {
        if (r4.H(a3.e()).contains("before_care_mode_text_size_scale_key")) {
            return r4.H(a3.e()).getFloat("before_care_mode_text_size_scale_key", 1.0f);
        }
        if (context == null) {
            return 1.0f;
        }
        float f16 = context.getSharedPreferences(a3.e(), 0).getFloat("before_care_mode_text_size_scale_key", 1.0f);
        r4.H(a3.e()).putFloat("before_care_mode_text_size_scale_key", f16);
        m2.j("MicroMsg.FontUtil", "TEXT_SIZE_BEFOR_CARE_MODE_KEY put result:%s, currentFont:%s", Boolean.TRUE, Float.valueOf(f16));
        return f16;
    }

    public static int d(Context context) {
        if (r4.H(a3.e()).contains("before_care_mode_text_size_index_key")) {
            return r4.H(a3.e()).getInt("before_care_mode_text_size_index_key", 1);
        }
        if (context == null) {
            return 1;
        }
        int i16 = context.getSharedPreferences(a3.e(), 0).getInt("before_care_mode_text_size_index_key", 1);
        r4.H(a3.e()).putInt("before_care_mode_text_size_index_key", i16);
        m2.j("MicroMsg.FontUtil", "TEXT_INDEX_BEFOR_CARE_MODE_KEY put result:%s, currentFont:%s", Boolean.TRUE, Integer.valueOf(i16));
        return i16;
    }

    public static int e(float f16) {
        if (f16 < is4.a.y(a3.f181960a) || f16 > is4.a.v(a3.f181960a)) {
            f16 = is4.a.y(a3.f181960a);
        }
        if (is4.a.C(f16, is4.a.y(a3.f181960a))) {
            return 0;
        }
        if (is4.a.C(f16, is4.a.w(a3.f181960a))) {
            return 2;
        }
        if (is4.a.C(f16, is4.a.z(a3.f181960a))) {
            return 3;
        }
        if (is4.a.C(f16, is4.a.s(a3.f181960a))) {
            return 4;
        }
        if (is4.a.C(f16, is4.a.t(a3.f181960a))) {
            return 5;
        }
        if (is4.a.C(f16, is4.a.u(a3.f181960a))) {
            return 6;
        }
        return is4.a.C(f16, is4.a.v(a3.f181960a)) ? 7 : 1;
    }

    public static int f(int i16) {
        switch (i16) {
            case 0:
                return v.CTRL_INDEX;
            case 1:
            default:
                return 400;
            case 2:
            case 3:
                return v2helper.VOIP_ENC_HEIGHT_LV1;
            case 4:
            case 5:
            case 6:
            case 7:
                return 340;
        }
    }

    public static void g(int i16) {
        float fA = a(i16);
        is4.a.F(a3.f181960a, fA);
        m2.j("MicroMsg.FontUtil", "setFontSize currentIndex:%s, currentFont:%s ", Integer.valueOf(i16), Float.valueOf(fA));
        r4.H(a3.e()).putFloat("current_text_size_scale_key", fA);
        r4.H(a3.e()).putInt("current_text_size_index_key", i16);
        e.k(f(i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h() {
        /*
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L14
            r1 = 0
            goto L68
        L14:
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1
            if (r1 != 0) goto L1b
        L19:
            r1 = r2
            goto L68
        L1b:
            r3 = 4607632778762754458(0x3ff199999999999a, double:1.1)
            if (r1 <= 0) goto L29
            double r5 = (double) r0
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 > 0) goto L29
            r1 = 2
            goto L68
        L29:
            double r5 = (double) r0
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            r3 = 4608083138725491507(0x3ff3333333333333, double:1.2)
            if (r1 <= 0) goto L39
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 > 0) goto L39
            r1 = 3
            goto L68
        L39:
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            r3 = 4608533498688228557(0x3ff4cccccccccccd, double:1.3)
            if (r1 <= 0) goto L48
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 > 0) goto L48
            r1 = 4
            goto L68
        L48:
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            r3 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            if (r1 <= 0) goto L57
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 > 0) goto L57
            r1 = 5
            goto L68
        L57:
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            r3 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            if (r1 <= 0) goto L63
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 > 0) goto L63
            r1 = 6
            goto L68
        L63:
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto L19
            r1 = 7
        L68:
            float r2 = a(r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.Float r4 = java.lang.Float.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3, r4}
            java.lang.String r3 = "MicroMsg.FontUtil"
            java.lang.String r4 = "updateFont systemfont:%s, currentIndex:%s, currentFont:%s "
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r0)
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            is4.a.F(r0, r2)
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.a3.e()
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.H(r0)
            java.lang.String r3 = "current_text_size_scale_key"
            r0.putFloat(r3, r2)
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.a3.e()
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.H(r0)
            java.lang.String r2 = "current_text_size_index_key"
            r0.putInt(r2, r1)
            int r0 = f(r1)
            js4.e.k(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: js4.b.h():void");
    }
}
