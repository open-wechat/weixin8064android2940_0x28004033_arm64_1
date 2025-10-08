package eq3;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import pa0.z2;
import vj.q8;

@cv4.b
/* loaded from: classes4.dex */
public final class b0 extends bv4.w implements k90.j {
    public void aa(Context context, Intent intent, boolean z16) {
        if (((z2) ((q8) n0.c(q8.class))).Ca()) {
            boolean z17 = true;
            if (z16 && intent != null) {
                intent.putExtra("shake_music", true);
            }
            if (!z16) {
                if (!(intent != null ? intent.getBooleanExtra("shake_music", false) : false)) {
                    z17 = false;
                }
            }
            if (!z17) {
                m2.s("MicroMsg.ShakeUIService", "startShakeUI enableTingDiscoverEntry not shake music, ignore", null);
                return;
            }
        }
        oq4.l.j(context, "shake", ".ui.ShakeReportUI", intent, null);
    }
}
