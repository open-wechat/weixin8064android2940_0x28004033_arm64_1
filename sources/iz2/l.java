package iz2;

import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275216d;

    /* renamed from: e */
    public final /* synthetic */ int f275217e;

    public l(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI, int i16) {
        this.f275216d = kidsWatchRegGetInfoUI;
        this.f275217e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = KidsWatchRegGetInfoUI.f134664u;
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275216d;
        Integer numValueOf = Integer.valueOf(kidsWatchRegGetInfoUI.K6().f234343j.getHeight());
        int i17 = this.f275217e;
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "inputContainer.height: %d, screenHeight: %d", numValueOf, Integer.valueOf(i17));
        if (kidsWatchRegGetInfoUI.K6().f234343j.getHeight() > i17) {
            kidsWatchRegGetInfoUI.K6().f234349p.scrollBy(0, kidsWatchRegGetInfoUI.K6().f234343j.getHeight() - i17);
        }
    }
}
