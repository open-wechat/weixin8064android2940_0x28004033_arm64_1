package s94;

import android.app.Activity;
import java.util.Objects;
import s83.i;

/* loaded from: classes6.dex */
public final class b extends i {
    @Override // s83.i, s83.c
    public Activity getActivity() {
        Activity activity = this.f353835d;
        Objects.requireNonNull(activity);
        return activity;
    }

    @Override // s83.i
    public void r(Activity activity) {
        this.f353835d = activity;
    }
}
