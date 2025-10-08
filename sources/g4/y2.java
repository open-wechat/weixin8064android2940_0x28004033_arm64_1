package g4;

import android.view.Window;

/* loaded from: classes12.dex */
public class y2 extends x2 {
    @Override // g4.a3
    public boolean b() {
        return (this.f235965a.getDecorView().getSystemUiVisibility() & 16) != 0;
    }

    @Override // g4.a3
    public void d(boolean z16) {
        if (!z16) {
            h(16);
            return;
        }
        Window window = this.f235965a;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        g(16);
    }
}
