package lr1;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class e extends k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (g.f299317m != 2) {
            return;
        }
        m2.j("Amoeba.AppEventMonitor", "[onAppBackground]", null);
        g.f299316i.m(System.currentTimeMillis(), null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (g.f299317m != 2) {
            return;
        }
        m2.j("Amoeba.AppEventMonitor", "[onAppForeground]", null);
        g.f299316i.l(System.currentTimeMillis(), null);
    }
}
