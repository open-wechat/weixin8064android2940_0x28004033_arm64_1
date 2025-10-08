package g4;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class c1 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public v2 f235878d = null;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f235879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f235880f;

    public c1(View view, n0 n0Var) {
        this.f235879e = view;
        this.f235880f = n0Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        v2 v2VarH = v2.h(windowInsets, view);
        int i16 = Build.VERSION.SDK_INT;
        n0 n0Var = this.f235880f;
        if (i16 < 30) {
            d1.a(windowInsets, this.f235879e);
            if (v2VarH.equals(this.f235878d)) {
                return n0Var.a(view, v2VarH).g();
            }
        }
        this.f235878d = v2VarH;
        v2 v2VarA = n0Var.a(view, v2VarH);
        if (i16 >= 30) {
            return v2VarA.g();
        }
        WeakHashMap weakHashMap = o1.f235921a;
        b1.c(view);
        return v2VarA.g();
    }
}
