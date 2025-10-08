package vz0;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import p53.b1;

/* loaded from: classes.dex */
public class t implements b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        String str2 = (String) map.get(str + ".title");
        SpannableString spannableString = new SpannableString(str2);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new s(this, 1, null, weakReference), 0, str2.length(), 33);
        }
        return spannableString;
    }
}
