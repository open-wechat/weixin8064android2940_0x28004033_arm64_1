package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.os.Build;
import android.text.Spanned;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.Locale;

/* loaded from: classes8.dex */
public enum l5 {
    ;


    /* renamed from: d */
    public static final Class f86278d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("android.view.inputmethod.ComposingText");
        } catch (ClassNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.InputUtil", "class for ComposingText e = %s", e16);
            cls = null;
        }
        f86278d = cls;
    }

    public static void a(View view) {
        String str;
        if (Build.VERSION.SDK_INT >= 30) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.InputUtil", "dumpImmDebugInfo skip >=30", null);
            return;
        }
        InputMethodManager inputMethodManagerB = b(view);
        if (inputMethodManagerB == null) {
            str = "NULL Imm";
        } else {
            try {
                str = String.format(Locale.US, "mServedView=%s, mNextServedView=%s", (View) hn5.b.h(inputMethodManagerB).f("mServedView"), (View) hn5.b.h(inputMethodManagerB).f("mNextServedView"));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.InputUtil", "dumpImmDebugInfo reflect failed %s", e16);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.InputUtil", "dumpImmDebugInfo: %s", str);
    }

    public static InputMethodManager b(View view) {
        Context context;
        if (view == null || (context = view.getContext()) == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        return (InputMethodManager) context.getSystemService("input_method");
    }

    public static boolean c(Boolean bool) {
        return bool != null && bool.booleanValue();
    }

    public static boolean d(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) charSequence;
        Object[] spans = spanned.getSpans(0, spanned.length(), f86278d);
        return spans != null && spans.length > 0;
    }

    public static l5 valueOf(String str) {
        s.e.a(Enum.valueOf(l5.class, str));
        return null;
    }
}
