package ce2;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class e0 extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ce2.a
    public boolean M3() {
        return !getIntent().getBooleanExtra("KEY_PARAMS_IS_TEST_LIVE", false);
    }

    public void N3(boolean z16) {
        if (!z16) {
            ViewGroup viewGroup = this.f23169d;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            C3();
            return;
        }
        K3();
        L3();
        ViewGroup viewGroup2 = this.f23169d;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }
}
