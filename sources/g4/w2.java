package g4;

import android.view.View;
import android.view.Window;

/* loaded from: classes12.dex */
public abstract class w2 extends a3 {

    /* renamed from: a, reason: collision with root package name */
    public final Window f235965a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f235966b;

    public w2(Window window, v0 v0Var) {
        this.f235965a = window;
        this.f235966b = v0Var;
    }

    @Override // g4.a3
    public void a(int i16) {
        for (int i17 = 1; i17 <= 256; i17 <<= 1) {
            if ((i16 & i17) != 0) {
                if (i17 == 1) {
                    g(4);
                } else if (i17 == 2) {
                    g(2);
                } else if (i17 == 8) {
                    this.f235966b.f235954a.a();
                }
            }
        }
    }

    @Override // g4.a3
    public void f(int i16) {
        for (int i17 = 1; i17 <= 256; i17 <<= 1) {
            if ((i16 & i17) != 0) {
                if (i17 == 1) {
                    h(4);
                    this.f235965a.clearFlags(1024);
                } else if (i17 == 2) {
                    h(2);
                } else if (i17 == 8) {
                    this.f235966b.f235954a.b();
                }
            }
        }
    }

    public void g(int i16) {
        View decorView = this.f235965a.getDecorView();
        decorView.setSystemUiVisibility(i16 | decorView.getSystemUiVisibility());
    }

    public void h(int i16) {
        View decorView = this.f235965a.getDecorView();
        decorView.setSystemUiVisibility((~i16) & decorView.getSystemUiVisibility());
    }
}
