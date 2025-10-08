package a50;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public class n1 implements p53.b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        if (map == null) {
            return null;
        }
        if (map.containsKey(str + ".redpacketinfo")) {
            return "";
        }
        String str2 = (String) map.get(str + ".title");
        boolean z16 = x8.f182599a;
        String str3 = str2 != null ? str2 : "";
        String str4 = (String) map.get(str + ".url");
        SpannableString spannableString = new SpannableString(str3);
        if (!TextUtils.isEmpty(str4)) {
            spannableString.setSpan(new m1(this, 1, null, weakReference, str4), 0, str3.length(), 33);
        }
        return spannableString;
    }
}
