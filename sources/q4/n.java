package q4;

import android.util.Printer;
import android.view.View;
import androidx.gridlayout.widget.GridLayout;
import g4.s1;

/* loaded from: classes12.dex */
public class n {

    /* renamed from: a */
    public int f332917a;

    /* renamed from: b */
    public int f332918b;

    /* renamed from: c */
    public int f332919c;

    public n() {
        c();
    }

    public int a(GridLayout gridLayout, View view, j jVar, int i16, boolean z16) {
        return this.f332917a - jVar.a(view, i16, s1.a(gridLayout));
    }

    public void b(int i16, int i17) {
        this.f332917a = Math.max(this.f332917a, i16);
        this.f332918b = Math.max(this.f332918b, i17);
    }

    public void c() {
        this.f332917a = Integer.MIN_VALUE;
        this.f332918b = Integer.MIN_VALUE;
        this.f332919c = 2;
    }

    public int d(boolean z16) {
        if (!z16) {
            int i16 = this.f332919c;
            Printer printer = GridLayout.f7205o;
            if ((i16 & 2) != 0) {
                return 100000;
            }
        }
        return this.f332917a + this.f332918b;
    }

    public String toString() {
        return "Bounds{before=" + this.f332917a + ", after=" + this.f332918b + '}';
    }
}
