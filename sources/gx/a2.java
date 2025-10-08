package gx;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import java.io.IOException;

@cv4.b
/* loaded from: classes9.dex */
public class a2 extends bv4.w implements hx.y1 {
    public String aa(String str) {
        return com.tencent.mm.plugin.downloader.api.f.a(str);
    }

    public String da(r6 r6Var) {
        try {
            return z2.b(ls1.n.b(r6Var).array());
        } catch (IOException e16) {
            m2.e("gamelog.ApkSignUtil", "containV2Signature, error: %s", e16.getMessage());
            return null;
        } catch (ls1.d unused) {
            m2.e("gamelog.ApkSignUtil", "APK : " + r6Var.o() + " not have apk signature block", null);
            return null;
        }
    }
}
