package t15;

import android.view.MenuItem;
import co.a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.matrix.MatrixBaseLeakResultUI;
import rd5.t0;

/* loaded from: classes7.dex */
public final class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MatrixBaseLeakResultUI f360268d;

    public i(MatrixBaseLeakResultUI matrixBaseLeakResultUI) {
        this.f360268d = matrixBaseLeakResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MatrixBaseLeakResultUI", "confirmed ", null);
        MatrixBaseLeakResultUI matrixBaseLeakResultUI = this.f360268d;
        if (matrixBaseLeakResultUI.e > 0) {
            return false;
        }
        int i16 = matrixBaseLeakResultUI.f - 1;
        matrixBaseLeakResultUI.f = i16;
        if (i16 <= 0) {
            matrixBaseLeakResultUI.finish();
            return false;
        }
        ((t0) t0.f344539d).A("Click-Count-Down");
        a.makeText(this.f360268d.getApplicationContext(), "\u518d\u70b9 " + this.f360268d.f + " \u6b21", 1).show();
        ((t0) t0.f344539d).k(new h(this.f360268d), 5000L, "Click-Count-Down");
        return false;
    }
}
