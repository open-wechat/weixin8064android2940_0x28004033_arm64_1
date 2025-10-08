package hp3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.v;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wxmm.v2helper;
import xb0.t3;
import yb0.c3;

/* loaded from: classes7.dex */
public abstract class e {
    public static float a(Context context) {
        if (r4.H(a3.e()).contains("current_text_size_scale_key")) {
            return r4.H(a3.e()).getFloat("current_text_size_scale_key", 1.0f);
        }
        if (context == null) {
            return 1.0f;
        }
        float f16 = context.getSharedPreferences(a3.e(), 0).getFloat("current_text_size_scale_key", 1.0f);
        r4.H(a3.e()).putFloat("current_text_size_scale_key", f16);
        m2.j("MicroMsg.FontSizeService", "CURRENT_TEXT_SIZE_KEY put result:%s, currentFont:%s", Boolean.TRUE, Float.valueOf(f16));
        return f16;
    }

    public static int b(Context context) {
        if (r4.H(a3.e()).contains("current_text_size_index_key")) {
            return r4.H(a3.e()).getInt("current_text_size_index_key", 1);
        }
        if (context == null) {
            return 1;
        }
        int i16 = context.getSharedPreferences(a3.e(), 0).getInt("current_text_size_index_key", 1);
        r4.H(a3.e()).putInt("current_text_size_index_key", i16);
        m2.j("MicroMsg.FontSizeService", "CURRENT_TEXT_INDEX_KEY put result:%s, currentFont:%s", Boolean.TRUE, Integer.valueOf(i16));
        return i16;
    }

    public static int c(int i16) {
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

    public static void d(Context context, float f16, int i16) {
        is4.a.F(context, f16);
        e(context, f16);
        r4.H(a3.e()).putInt("current_text_size_index_key", i16);
        m2.j("MicroMsg.FontSizeService", "set CURRENT_TEXT_INDEX_KEY result: true", null);
        ((t3) ((c3) n0.c(c3.class))).getClass();
        r4.I("WebViewFontUtil", 2, null).putBoolean("webview_key_font_use_system", true);
    }

    public static void e(Context context, float f16) {
        r4.H(a3.e()).putFloat("current_text_size_scale_key", f16);
        m2.j("MicroMsg.FontSizeService", "CURRENT_TEXT_SIZE_KEY put result:%s, currentFont:%s", Boolean.TRUE, Float.valueOf(f16));
    }
}
