package cd3;

import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class x implements Runnable {
    public x(z zVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            yo3.l.INSTANCE.Z6(540999711, AudioModeStatus.a());
        } catch (Throwable th6) {
            m2.e("MicroMsg.CSM", "report cai failed: " + th6, null);
        }
    }
}
