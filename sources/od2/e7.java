package od2;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;

/* loaded from: classes3.dex */
public abstract class e7 {
    public static final SpannableString a(String str, String searchKey, int i16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(searchKey, "searchKey");
        SpannableString spannableString = new SpannableString(str);
        vk5.j jVar = new vk5.j((vk5.k) wk5.t.b(new wk5.t(searchKey), str, 0, 2, null));
        while (jVar.hasNext()) {
            wk5.m mVar = (wk5.m) jVar.next();
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i16);
            wk5.q qVar = (wk5.q) mVar;
            int iIntValue = qVar.b().h().intValue();
            int i17 = qVar.b().f280343e;
            if (i17 == Integer.MAX_VALUE) {
                throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
            }
            spannableString.setSpan(foregroundColorSpan, iIntValue, Integer.valueOf(i17 + 1).intValue(), 33);
        }
        return spannableString;
    }
}
