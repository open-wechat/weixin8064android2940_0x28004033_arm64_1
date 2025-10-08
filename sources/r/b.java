package r;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import java.util.Locale;

/* loaded from: classes8.dex */
public class b extends s.d {
    @Override // s.d
    public int a() {
        return h1.CTRL_INDEX;
    }

    @Override // s.d
    public String b(String str, String str2) {
        return TextUtils.isEmpty(str2) ? "" : String.format(Locale.US, "https://%s/d?%s", str, str2);
    }
}
