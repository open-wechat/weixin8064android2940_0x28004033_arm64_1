package p94;

import android.app.Activity;
import java.util.Objects;
import wh1.t;

/* loaded from: classes6.dex */
public class b extends t {
    @Override // wh1.t, wh1.w
    public int b() {
        return 0;
    }

    @Override // wh1.t, wh1.w
    public Activity getActivity() {
        Activity activity = super.getActivity();
        Objects.requireNonNull(activity);
        return activity;
    }
}
