package le3;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class j implements p {
    @Override // le3.a
    public Object a(Object obj) {
        String str = (String) ((Map) obj).get(o.f298003h);
        if (TextUtils.isEmpty(str)) {
            m2.e(o.f297999d, "[-] Explained by src 5.", null);
        } else {
            try {
                r6 r6VarC = b.c(ke3.b.a("\u00a7\u00a7\u00b4\u00a5\u00ec\u00b1\u00ac"), ".zip");
                b.b(b.f(), r6VarC, new i(this, Pattern.compile(str)), null);
                o.a(r6VarC);
            } catch (Throwable th6) {
                m2.n(o.f297999d, th6, "[-] Explained by src 6: %s", str);
            }
        }
        return null;
    }
}
