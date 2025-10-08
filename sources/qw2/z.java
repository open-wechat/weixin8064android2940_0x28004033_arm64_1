package qw2;

import android.content.Context;
import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes8.dex */
public final class z implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f340667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f340669f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f340670g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l1 f340671h;

    public z(v0 v0Var, String str, Context context, int i16, l1 l1Var) {
        this.f340667d = v0Var;
        this.f340668e = str;
        this.f340669f = context;
        this.f340670g = i16;
        this.f340671h = l1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = this.f340668e;
        v0 v0Var = this.f340667d;
        v0.aa(v0Var, str, this.f340669f, true);
        com.tencent.mm.plugin.appbrand.menu.t[] tVarArr = com.tencent.mm.plugin.appbrand.menu.t.f81028d;
        v0Var.ga(0, this.f340670g, null);
        l1 l1Var = this.f340671h;
        if (l1Var != null) {
            i51.b bVar = (i51.b) l1Var;
            bVar.f266993a.a(bVar.f266994b, bVar.f266995c.o("ok"));
        }
    }
}
