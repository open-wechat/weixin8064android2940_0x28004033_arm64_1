package g4;

import android.os.Build;
import android.view.View;

/* loaded from: classes12.dex */
public final class v0 {

    /* renamed from: a */
    public final u0 f235954a;

    public v0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f235954a = new t0(view);
        } else {
            this.f235954a = new s0(view);
        }
    }
}
