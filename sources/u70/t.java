package u70;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public final class t implements p53.b1 {
    @Override // p53.b1
    public CharSequence Q9(Map values, String head, Bundle params, WeakReference ui6, WeakReference holdTextView) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(head, "head");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(holdTextView, "holdTextView");
        String str = (String) values.get(head.concat(".remarksend_newxml_info.talker"));
        long jE1 = x8.E1((String) values.get(head.concat(".remarksend_newxml_info.img_msg_id")));
        String str2 = (String) values.get(head.concat(".title"));
        SpannableString spannableString = new SpannableString(str2);
        if (!TextUtils.isEmpty(str2)) {
            s sVar = new s(ui6, str, jE1);
            kotlin.jvm.internal.o.d(str2);
            spannableString.setSpan(sVar, 0, str2.length(), 33);
        }
        return spannableString;
    }
}
