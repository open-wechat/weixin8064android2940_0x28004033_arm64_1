package vk4;

import android.content.Context;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class b0 {
    public static int a(Context context) {
        context.getSharedPreferences(a3.e(), 0);
        float fB = js4.b.b(context);
        if (fB == is4.a.y(context) || fB == 0.8f) {
            return 1;
        }
        is4.a.x(context);
        if (fB == 1.0f || fB == 1.0f) {
            return 2;
        }
        if (fB == is4.a.w(context) || fB == 1.1f) {
            return 3;
        }
        if (fB == is4.a.z(context) || fB == 1.12f) {
            return 4;
        }
        if (fB == is4.a.s(context) || fB == 1.125f) {
            return 5;
        }
        if (fB == is4.a.t(context) || fB == 1.4f) {
            return 6;
        }
        if (fB == is4.a.u(context) || fB == 1.55f) {
            return 7;
        }
        return (fB == is4.a.v(context) || fB == 1.65f) ? 8 : 2;
    }

    public static int b(Context context, v0 v0Var, String str) {
        r4 r4VarI;
        boolean z16;
        int i16 = 2;
        try {
            r4VarI = r4.I("WebViewFontUtil", 2, null);
            z16 = r4VarI.getBoolean("webview_key_font_use_system", false);
            m2.j("MicroMsg.WebViewFontUtil", "useSystemFont = %b", Boolean.valueOf(z16));
        } catch (Exception e16) {
            e = e16;
        }
        if (z16) {
            return a(context);
        }
        boolean z17 = r4VarI.getBoolean("webview_key_font_has_set", false);
        if (x8.K0(str) || !vi4.a.f382815a.matcher(str).matches()) {
            int iHe = v0Var.He(16384, 2);
            try {
                if (iHe == 2 && !z17) {
                    return a(context);
                }
                if (r4VarI.getBoolean("webview_key_has_transfer_reader", false)) {
                    return iHe;
                }
                if (iHe == 1) {
                    i16 = 1;
                } else if (iHe != 2) {
                    if (iHe == 3) {
                        i16 = 4;
                    } else if (iHe == 4) {
                        i16 = 6;
                    }
                }
                r4VarI.putBoolean("webview_key_has_transfer_reader", true);
                v0Var.jh(16384, i16);
                return i16;
            } catch (Exception e17) {
                e = e17;
                i16 = iHe;
            }
        } else {
            int iHe2 = v0Var.He(16388, 2);
            try {
                if (iHe2 == 2 && !z17) {
                    return a(context);
                }
                if (r4VarI.getBoolean("webview_key_has_transfer_mp", false)) {
                    return iHe2;
                }
                if (iHe2 == 1) {
                    i16 = 1;
                } else if (iHe2 != 2) {
                    if (iHe2 == 3) {
                        i16 = 4;
                    } else if (iHe2 == 4) {
                        i16 = 6;
                    }
                }
                r4VarI.putBoolean("webview_key_has_transfer_mp", true);
                v0Var.jh(16388, i16);
                return i16;
            } catch (Exception e18) {
                e = e18;
                i16 = iHe2;
            }
        }
        m2.e("MicroMsg.WebViewFontUtil", "onLoadJsApiFinished, ex = " + e.getMessage(), null);
        return i16;
    }
}
