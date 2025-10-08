package hz4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public interface z {
    void a(hy4.m mVar, boolean z16, Bundle bundle);

    void b(hy4.m mVar, boolean z16);

    default boolean isLoading() {
        return false;
    }

    void onCancel();
}
