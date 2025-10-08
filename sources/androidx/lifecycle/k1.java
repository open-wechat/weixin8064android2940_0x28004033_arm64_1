package androidx.lifecycle;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public abstract class k1 {
    public static j1 a(FragmentActivity fragmentActivity, f1 f1Var) {
        Application application = fragmentActivity.getApplication();
        if (application == null) {
            throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
        }
        if (f1Var == null) {
            if (e1.f7296c == null) {
                e1.f7296c = new e1(application);
            }
            f1Var = e1.f7296c;
        }
        return new j1(fragmentActivity.getViewModel(), f1Var);
    }
}
