package g4;

import android.view.Window;

/* loaded from: classes12.dex */
public class x2 extends w2 {
    @Override // g4.a3
    public boolean c() {
        return (this.f235965a.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // g4.a3
    public void e(boolean z16) {
        if (!z16) {
            h(8192);
            return;
        }
        Window window = this.f235965a;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        g(8192);
    }
}
