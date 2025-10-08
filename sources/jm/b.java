package jm;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;
import p53.b1;
import x90.x;

/* loaded from: classes.dex */
public class b implements b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = (String) map.get(str + ".title");
        if (x8.K0(str2)) {
            return "";
        }
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        ((w90.e) xVar).getClass();
        SpannableString spannableStringI = a0.i(context, str2);
        spannableStringI.setSpan(new a(this, 1, null, weakReference, bundle, map, weakReference2), 0, str2.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableStringI);
        return spannableStringBuilder;
    }
}
