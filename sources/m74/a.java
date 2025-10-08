package m74;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import w90.e;
import x90.x;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f303024a = new a();

    public final String a(TextPaint textPaint, String str, int i16, int i17) {
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        ((e) xVar).getClass();
        SpannableString spannableStringI = a0.i(context, str);
        StaticLayout staticLayout = new StaticLayout(spannableStringI, 0, spannableStringI.length(), textPaint, i16, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (new StaticLayout(spannableStringI, 0, spannableStringI.length(), textPaint, i17, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1) {
            return str;
        }
        String strSubstring = str.substring(0, staticLayout.getLineEnd(0));
        o.f(strSubstring, "substring(...)");
        return strSubstring.concat("...");
    }
}
