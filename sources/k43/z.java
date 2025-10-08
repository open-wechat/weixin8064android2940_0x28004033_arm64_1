package k43;

import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.vas.VASActivity;
import eo.e0;

/* loaded from: classes3.dex */
public final class z extends k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        getActivity().getWindow().clearFlags(2048);
        AppCompatActivity activity = getActivity();
        VASActivity vASActivity = activity instanceof VASActivity ? (VASActivity) activity : null;
        if (vASActivity != null) {
            if (vASActivity.isVASValid()) {
                Window window = vASActivity.getWindow();
                if (e0.c() || e0.i() || e0.e()) {
                    window.setFlags(134218752, 134218752);
                } else {
                    window.setFlags(134217728, 134217728);
                }
                vASActivity.setActionbarColor(0);
                View decorView = vASActivity.getWindow().getDecorView();
                kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
                decorView.getSystemUiVisibility();
                decorView.setSystemUiVisibility(1028);
                androidx.appcompat.app.b supportActionBar = vASActivity.getSupportActionBar();
                kotlin.jvm.internal.o.d(supportActionBar);
                supportActionBar.o();
            } else {
                if (eo.h.c(19)) {
                    vASActivity.getWindow().setFlags(201327616, 201327616);
                } else {
                    vASActivity.getWindow().setFlags(1024, 1024);
                }
                vASActivity.setLightNavigationbarIcon();
            }
            vASActivity.getController().J();
        }
    }
}
