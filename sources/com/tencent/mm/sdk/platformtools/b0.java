package com.tencent.mm.sdk.platformtools;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* loaded from: classes12.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static int f181980a;

    /* renamed from: b, reason: collision with root package name */
    public static long f181981b;

    /* renamed from: c, reason: collision with root package name */
    public static CharSequence f181982c;

    public static CharSequence a() {
        return b(a3.f181960a);
    }

    public static CharSequence b(Context context) {
        ClipData.Item itemAt;
        if (System.currentTimeMillis() - f181981b < 1000 && !x8.J0(f181982c)) {
            return f181982c;
        }
        f181981b = System.currentTimeMillis();
        ClipData primaryClip = ((ClipboardManager) a3.f181960a.getSystemService("clipboard")).getPrimaryClip();
        CharSequence text = (primaryClip == null || primaryClip.getItemCount() <= 0 || (itemAt = primaryClip.getItemAt(0)) == null) ? null : itemAt.getText();
        f181982c = text;
        if (text != null) {
            return text;
        }
        m2.j("ClipboardHelper", "getText null", null);
        return "";
    }

    public static boolean c(CharSequence charSequence) {
        return (x8.J0(charSequence) || f181980a == 0 || charSequence.toString().hashCode() != f181980a) ? false : true;
    }

    public static void d(Context context, CharSequence charSequence, CharSequence charSequence2, String str) {
        f181981b = 0L;
        ClipboardManager clipboardManager = (ClipboardManager) a3.f181960a.getSystemService("clipboard");
        if (x8.K0(str)) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(charSequence, charSequence2));
        } else {
            clipboardManager.setPrimaryClip(ClipData.newHtmlText(charSequence, charSequence2, str));
        }
        if (charSequence2 != null) {
            f181980a = charSequence2.toString().hashCode();
        }
    }

    public static void e(CharSequence charSequence) {
        d(a3.f181960a, null, charSequence, null);
    }

    public static boolean f(CharSequence charSequence) {
        try {
            d(a3.f181960a, null, charSequence, null);
            return true;
        } catch (Throwable th6) {
            m2.n("MicroMsg.ClipboardHelper", th6, "", new Object[0]);
            return false;
        }
    }
}
