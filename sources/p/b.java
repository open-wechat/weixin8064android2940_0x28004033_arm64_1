package p;

import android.text.TextUtils;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class b extends s.d {
    @Override // s.d
    public int a() {
        return 80;
    }

    @Override // s.d
    public String b(String str, String str2) {
        return TextUtils.isEmpty(str2) ? "" : String.format(Locale.US, "http://%s/d?%s&alg=aes", str, str2);
    }
}
