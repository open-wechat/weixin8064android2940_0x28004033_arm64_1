package iz2;

import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes12.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275218d;

    public m(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        this.f275218d = kidsWatchRegGetInfoUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = this.f275218d.f134675r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
