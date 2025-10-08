package g4;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public int f235915a;

    /* renamed from: b, reason: collision with root package name */
    public int f235916b;

    public m0(ViewGroup viewGroup) {
    }

    public void a(View view, View view2, int i16, int i17) {
        if (i17 == 1) {
            this.f235916b = i16;
        } else {
            this.f235915a = i16;
        }
    }

    public void b(View view, int i16) {
        if (i16 == 1) {
            this.f235916b = 0;
        } else {
            this.f235915a = 0;
        }
    }
}
