package g4;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes12.dex */
public class z2 extends a3 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f235981a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f235982b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f235983c;

    public z2(Window window, b3 b3Var, v0 v0Var) {
        this.f235981a = window.getInsetsController();
        this.f235982b = v0Var;
        this.f235983c = window;
    }

    @Override // g4.a3
    public void a(int i16) {
        if ((i16 & 8) != 0) {
            this.f235982b.f235954a.a();
        }
        this.f235981a.hide(i16 & (-9));
    }

    @Override // g4.a3
    public boolean b() {
        return (this.f235981a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // g4.a3
    public boolean c() {
        return (this.f235981a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // g4.a3
    public void d(boolean z16) {
        WindowInsetsController windowInsetsController = this.f235981a;
        Window window = this.f235983c;
        if (z16) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        windowInsetsController.setSystemBarsAppearance(0, 16);
    }

    @Override // g4.a3
    public void e(boolean z16) {
        WindowInsetsController windowInsetsController = this.f235981a;
        Window window = this.f235983c;
        if (z16) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        windowInsetsController.setSystemBarsAppearance(0, 8);
    }

    @Override // g4.a3
    public void f(int i16) {
        if ((i16 & 8) != 0) {
            this.f235982b.f235954a.b();
        }
        this.f235981a.show(i16 & (-9));
    }
}
