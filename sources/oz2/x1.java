package oz2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f323473d;

    public x1(z1 z1Var) {
        this.f323473d = z1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        q3 q3Var;
        z1 z1Var = this.f323473d;
        if (z1Var.f323491e.C.size() > 0) {
            ContactLabelManagerUI.O6(z1Var.f323491e);
        } else {
            z1Var.f323491e.B.x();
            z1Var.f323491e.Y6(m2.Empty);
            z1Var.f323491e.f134774s.setEnabled(false);
            ContactLabelManagerUI contactLabelManagerUI = z1Var.f323491e;
            contactLabelManagerUI.f134774s.setTextColor(contactLabelManagerUI.getResources().getColor(R.color.f35558fb));
        }
        if (z1Var.f323490d && (q3Var = z1Var.f323491e.R) != null) {
            q3Var.removeMessages(5002);
            z1Var.f323491e.R.sendEmptyMessageDelayed(5003, 0L);
        }
        z1Var.f323491e.V6();
    }
}
