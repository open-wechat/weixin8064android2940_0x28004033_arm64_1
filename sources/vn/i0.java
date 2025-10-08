package vn;

import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class i0 extends r0 {
    @Override // vn.r0
    public String b() {
        boolean z16 = x8.f182599a;
        if (w0.f384951a) {
            return Build.VERSION.SDK_INT < 26 ? Build.SERIAL : Platform.UNKNOWN;
        }
        return null;
    }
}
