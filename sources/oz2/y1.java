package oz2;

import android.content.res.Resources;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f323484d;

    public y1(z1 z1Var) {
        this.f323484d = z1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        q3 q3Var;
        z1 z1Var = this.f323484d;
        ContactLabelManagerUI.O6(z1Var.f323491e);
        if (!z1Var.f323490d || (q3Var = z1Var.f323491e.R) == null) {
            return;
        }
        q3Var.removeMessages(5002);
        z1Var.f323491e.R.sendEmptyMessageDelayed(5003, 400L);
    }
}
