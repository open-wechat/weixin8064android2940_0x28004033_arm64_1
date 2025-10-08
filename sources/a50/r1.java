package a50;

import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public class r1 implements p53.b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        if (map == null) {
            return null;
        }
        long jE1 = x8.E1((String) map.get(str + ".mmlive.live_id"));
        String string = bundle != null ? bundle.getString("conv_talker_username") : "";
        String str2 = (String) map.get(str + ".des");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(str + ".mmlive.identity_id");
        String str4 = str3 == null ? "" : str3;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new q1(this, 1, null, weakReference, string, str4, jE1), 0, str2.length(), 33);
        return spannableString;
    }
}
