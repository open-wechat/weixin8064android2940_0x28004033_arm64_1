package oz2;

import android.content.res.Resources;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f323267d;

    public a3(c3 c3Var) {
        this.f323267d = c3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        q3 q3Var;
        c3 c3Var = this.f323267d;
        if (c3Var.f323286e.D.size() > 0) {
            ContactLabelSelectUI.N6(c3Var.f323286e);
        } else {
            c3Var.f323286e.C.x();
            c3Var.f323286e.X6(p3.Empty);
        }
        if (c3Var.f323285d && (q3Var = c3Var.f323286e.T) != null) {
            q3Var.removeMessages(5002);
            c3Var.f323286e.T.sendEmptyMessageDelayed(5003, 0L);
        }
        c3Var.f323286e.V6();
    }
}
