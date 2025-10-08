package a50;

import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public class y1 implements p53.b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        if (map == null) {
            return null;
        }
        String string = bundle != null ? bundle.getString("conv_talker_username") : "";
        ((o53.r) bv4.n0.c(o53.r.class)).Na(map, str, bundle, weakReference, string, false);
        String str2 = (String) map.get(str + ".title");
        boolean z16 = x8.f182599a;
        String str3 = str2 == null ? "" : str2;
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new x1(this, 1, null, map, str, bundle, weakReference, string, weakReference2), 0, str3.length(), 33);
        return spannableString;
    }
}
