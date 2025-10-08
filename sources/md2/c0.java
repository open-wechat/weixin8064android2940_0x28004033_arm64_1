package md2;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import wq4.d24;

/* loaded from: classes.dex */
public final class c0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f303973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f303974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f303975f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d24 f303976g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f303977h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d24 f303978i;

    public c0(LifecycleScope lifecycleScope, com.tencent.mm.ui.widget.dialog.i1 i1Var, us4.n nVar, d24 d24Var, AppCompatActivity appCompatActivity, d24 d24Var2) {
        this.f303973d = lifecycleScope;
        this.f303974e = i1Var;
        this.f303975f = nVar;
        this.f303976g = d24Var;
        this.f303977h = appCompatActivity;
        this.f303978i = d24Var2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        us4.i.c(this.f303973d, null, new b0(this.f303974e, menuItem, this.f303975f, this.f303976g, this.f303977h, this.f303978i, null), 1, null);
    }
}
