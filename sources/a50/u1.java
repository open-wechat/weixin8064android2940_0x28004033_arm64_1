package a50;

import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public class u1 implements p53.b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        if (map == null) {
            return null;
        }
        String str2 = (String) map.get(str + ".plain");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        return new SpannableString(str2);
    }
}
