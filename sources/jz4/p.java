package jz4;

import android.os.Bundle;
import android.text.SpannableString;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public class p extends a63.n {
    @Override // a63.n
    public String a() {
        return "link_revoke_qrcode";
    }

    @Override // a63.n
    public CharSequence b(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        String str2 = (String) map.get(str + ".title");
        a63.l lVar = new a63.l(this);
        lVar.f1445a = (String) map.get(str + ".username");
        lVar.f1446b = (String) map.get(str + ".qrcode");
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new o(this, 1, null, lVar, map, bundle, weakReference, weakReference2), 0, str2.length(), 33);
        return spannableString;
    }
}
