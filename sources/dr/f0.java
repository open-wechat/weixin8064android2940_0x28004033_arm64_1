package dr;

import android.content.Intent;

/* loaded from: classes.dex */
public interface f0 {
    void onActivityResult(int i16, int i17, Intent intent);

    default void onCancel() {
    }
}
