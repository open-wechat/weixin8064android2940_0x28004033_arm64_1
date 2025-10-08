package le3;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes6.dex */
public class l implements p {
    @Override // le3.a
    public Object a(Object obj) {
        String str;
        String str2 = (String) ((Map) obj).get(o.f298004i);
        if (str2 == null) {
            str2 = "";
        }
        String strE = o.e(str2, ':', true);
        try {
            if (TextUtils.isEmpty(strE)) {
                str = o.f298011s;
            } else {
                str = o.f298011s + ":" + strE;
            }
            Context context = a3.f181960a;
            String str3 = n.f297994a;
            Intent intent = new Intent(n.f297995b);
            intent.putExtra("op", 2);
            intent.putExtra(n.f297996c, str);
            intent.setPackage(a3.f181961b);
            context.sendBroadcast(intent, n.f297994a);
            return null;
        } catch (Throwable th6) {
            m2.n(o.f297999d, th6, "[-] Explained by src 8: %s", strE);
            return null;
        }
    }
}
