package le3;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.Map;

/* loaded from: classes6.dex */
public class m implements p {
    @Override // le3.a
    public Object a(Object obj) {
        String str = (String) ((Map) obj).get(o.f298005m);
        if (TextUtils.isEmpty(str)) {
            m2.e(o.f297999d, "filePath NULL", null);
        } else {
            try {
                r6 r6VarC = b.c(ke3.b.a("\u00b5\u00be\u00b3\u00ec\u00b1\u00ac"), ".zip");
                b.b(new r6(str), r6VarC, null, null);
                o.a(r6VarC);
            } catch (Throwable th6) {
                m2.n(o.f297999d, th6, "[-] faild op %s", str);
            }
        }
        return null;
    }
}
