package jz4;

import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes.dex */
public class g extends a63.n {
    @Override // a63.n
    public String a() {
        return "link_revoke";
    }

    @Override // a63.n
    public CharSequence b(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        String str2 = (String) map.get(str + ".title");
        LinkedList linkedList = new LinkedList();
        int i16 = 0;
        while (true) {
            String str3 = str + ".usernamelist.username";
            if (i16 != 0) {
                str3 = str3 + i16;
            }
            String str4 = (String) map.get(str3);
            if (x8.K0(str4)) {
                SpannableString spannableString = new SpannableString(str2);
                spannableString.setSpan(new f(this, 1, null, bundle, linkedList, map, weakReference, weakReference2), 0, str2.length(), 33);
                return spannableString;
            }
            linkedList.add(str4);
            i16++;
        }
    }
}
