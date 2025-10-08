package qw2;

import android.content.Context;
import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes8.dex */
public final class k0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f340617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f340619f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f340620g;

    public k0(v0 v0Var, String str, Context context, Runnable runnable) {
        this.f340617d = v0Var;
        this.f340618e = str;
        this.f340619f = context;
        this.f340620g = runnable;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = this.f340618e;
        v0 v0Var = this.f340617d;
        v0.aa(v0Var, str, this.f340619f, false);
        com.tencent.mm.plugin.appbrand.menu.t[] tVarArr = com.tencent.mm.plugin.appbrand.menu.t.f81028d;
        com.tencent.mm.plugin.appbrand.menu.s[] sVarArr = com.tencent.mm.plugin.appbrand.menu.s.f81025d;
        v0Var.ga(0, 2, null);
        this.f340620g.run();
    }
}
