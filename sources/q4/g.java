package q4;

import android.view.View;
import androidx.gridlayout.widget.GridLayout;

/* loaded from: classes12.dex */
public class g extends n {

    /* renamed from: d, reason: collision with root package name */
    public int f332906d;

    public g(h hVar) {
    }

    @Override // q4.n
    public int a(GridLayout gridLayout, View view, j jVar, int i16, boolean z16) {
        return Math.max(0, super.a(gridLayout, view, jVar, i16, z16));
    }

    @Override // q4.n
    public void b(int i16, int i17) {
        super.b(i16, i17);
        this.f332906d = Math.max(this.f332906d, i16 + i17);
    }

    @Override // q4.n
    public void c() {
        super.c();
        this.f332906d = Integer.MIN_VALUE;
    }

    @Override // q4.n
    public int d(boolean z16) {
        return Math.max(super.d(z16), this.f332906d);
    }
}
