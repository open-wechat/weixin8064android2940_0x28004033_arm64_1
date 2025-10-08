package rs4;

import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes11.dex */
public class y0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ UpdaterService f349371d;

    public y0(UpdaterService updaterService) {
        this.f349371d = updaterService;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        return !this.f349371d.j();
    }
}
