package y45;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.kk;

/* loaded from: classes6.dex */
public class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f429772d;

    public a4(b4 b4Var) {
        this.f429772d = b4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var = this.f429772d;
        Context context = b4Var.f429783d;
        if ((context instanceof Activity) && (((Activity) context).getWindow() == null || ((Activity) b4Var.f429783d).isFinishing() || ((Activity) b4Var.f429783d).isDestroyed())) {
            return;
        }
        try {
            c4 c4Var = b4Var.f429782c;
            if (c4Var == null || !c4Var.isShowing()) {
                return;
            }
            b4Var.f429782c.dismiss();
        } catch (Exception e16) {
            kk.b("MicroMsg.WeSnackBar", "Exception %s", e16);
        }
    }
}
