package s5;

import android.os.Build;

/* loaded from: classes6.dex */
public abstract class i extends j {
    @Override // s5.j
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }
}
