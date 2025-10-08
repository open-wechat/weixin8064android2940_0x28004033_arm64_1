package wk;

import android.view.accessibility.AccessibilityManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class p implements d4 {
    public p(t tVar) {
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.MMAudioRecorder", "Acc try interrupt read", null);
        try {
            ((AccessibilityManager) a3.f181960a.getSystemService("accessibility")).interrupt();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
