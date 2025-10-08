package androidx.appcompat.app;

import android.view.Menu;
import android.view.MenuItem;
import g4.b2;
import g4.o1;

/* loaded from: classes12.dex */
public class y implements k0.a {

    /* renamed from: a */
    public final k0.a f5088a;

    /* renamed from: b */
    public final /* synthetic */ g0 f5089b;

    public y(g0 g0Var, k0.a aVar) {
        this.f5089b = g0Var;
        this.f5088a = aVar;
    }

    @Override // k0.a
    public boolean a(k0.b bVar, Menu menu) {
        return this.f5088a.a(bVar, menu);
    }

    @Override // k0.a
    public boolean b(k0.b bVar, Menu menu) {
        return this.f5088a.b(bVar, menu);
    }

    @Override // k0.a
    public boolean c(k0.b bVar, MenuItem menuItem) {
        return this.f5088a.c(bVar, menuItem);
    }

    @Override // k0.a
    public void d(k0.b bVar) {
        this.f5088a.d(bVar);
        g0 g0Var = this.f5089b;
        if (g0Var.f4975u != null) {
            g0Var.f4963f.getDecorView().removeCallbacks(g0Var.f4976v);
        }
        if (g0Var.f4974t != null) {
            b2 b2Var = g0Var.f4977w;
            if (b2Var != null) {
                b2Var.b();
            }
            b2 b2VarA = o1.a(g0Var.f4974t);
            b2VarA.a(0.0f);
            g0Var.f4977w = b2VarA;
            b2VarA.d(new x(this));
        }
        n nVar = g0Var.f4966i;
        if (nVar != null) {
            nVar.onSupportActionModeFinished(g0Var.f4973s);
        }
        g0Var.f4973s = null;
    }
}
