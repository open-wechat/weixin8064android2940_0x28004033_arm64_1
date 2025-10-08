package g4;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* loaded from: classes12.dex */
public final class b3 {

    /* renamed from: a */
    public final a3 f235877a;

    public b3(Window window, View view) {
        v0 v0Var = new v0(view);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 30) {
            this.f235877a = new z2(window, this, v0Var);
        } else if (i16 >= 26) {
            this.f235877a = new y2(window, v0Var);
        } else {
            this.f235877a = new x2(window, v0Var);
        }
    }
}
