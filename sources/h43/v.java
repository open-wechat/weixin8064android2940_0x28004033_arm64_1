package h43;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.lang.ref.WeakReference;
import java.util.Map;
import p53.b1;

/* loaded from: classes.dex */
public class v implements b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        long jE1 = x8.E1((String) map.get(str + ".masssend_newxml_info.newmsgid"));
        String str2 = (String) map.get(str + ".title");
        gt gtVar = (gt) ((NeatTextView) weakReference2.get()).getTag();
        String str3 = gtVar != null ? gtVar.f191144b : "";
        SpannableString spannableString = new SpannableString(str2);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new u(this, 1, null, str3, weakReference, jE1), 0, str2.length(), 33);
        }
        return spannableString;
    }
}
