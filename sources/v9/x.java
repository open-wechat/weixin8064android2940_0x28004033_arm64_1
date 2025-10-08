package v9;

import android.graphics.Rect;
import android.view.View;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import g4.n0;
import g4.o1;
import g4.t2;
import g4.v2;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class x implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrimInsetsFrameLayout f380334a;

    public x(ScrimInsetsFrameLayout scrimInsetsFrameLayout) {
        this.f380334a = scrimInsetsFrameLayout;
    }

    @Override // g4.n0
    public v2 a(View view, v2 v2Var) {
        ScrimInsetsFrameLayout scrimInsetsFrameLayout = this.f380334a;
        if (scrimInsetsFrameLayout.f26152e == null) {
            scrimInsetsFrameLayout.f26152e = new Rect();
        }
        scrimInsetsFrameLayout.f26152e.set(v2Var.c(), v2Var.e(), v2Var.d(), v2Var.b());
        scrimInsetsFrameLayout.a(v2Var);
        t2 t2Var = v2Var.f235962a;
        boolean z16 = true;
        if ((!t2Var.l().equals(x3.d.f419667e)) && scrimInsetsFrameLayout.f26151d != null) {
            z16 = false;
        }
        scrimInsetsFrameLayout.setWillNotDraw(z16);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(scrimInsetsFrameLayout);
        return t2Var.c();
    }
}
