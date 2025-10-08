package androidx.appcompat.app;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.z2;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class x0 extends k0.b implements l0.p {

    /* renamed from: f */
    public final Context f5083f;

    /* renamed from: g */
    public final l0.r f5084g;

    /* renamed from: h */
    public k0.a f5085h;

    /* renamed from: i */
    public WeakReference f5086i;

    /* renamed from: m */
    public final /* synthetic */ y0 f5087m;

    public x0(y0 y0Var, Context context, k0.a aVar) {
        this.f5087m = y0Var;
        this.f5083f = context;
        this.f5085h = aVar;
        l0.r rVar = new l0.r(context);
        rVar.f294956r = 1;
        this.f5084g = rVar;
        rVar.w(this);
    }

    @Override // k0.b
    public void a() {
        y0 y0Var = this.f5087m;
        if (y0Var.f5099j != this) {
            return;
        }
        if ((y0Var.f5106q || y0Var.f5107r) ? false : true) {
            this.f5085h.d(this);
        } else {
            y0Var.f5100k = this;
            y0Var.f5101l = this.f5085h;
        }
        this.f5085h = null;
        y0Var.N(false);
        ActionBarContextView actionBarContextView = y0Var.f5096g;
        if (actionBarContextView.f5159q == null) {
            actionBarContextView.removeAllViews();
            actionBarContextView.f5160r = null;
            actionBarContextView.f5372f = null;
        }
        ((z2) y0Var.f5095f).f5606a.sendAccessibilityEvent(32);
        y0Var.f5093d.setHideOnContentScrollEnabled(y0Var.f5112w);
        y0Var.f5099j = null;
    }

    @Override // l0.p
    public boolean b(l0.r rVar, MenuItem menuItem) {
        k0.a aVar = this.f5085h;
        if (aVar != null) {
            return aVar.c(this, menuItem);
        }
        return false;
    }

    @Override // l0.p
    public void c(l0.r rVar) {
        if (this.f5085h == null) {
            return;
        }
        i();
        androidx.appcompat.widget.q qVar = this.f5087m.f5096g.f5373g;
        if (qVar != null) {
            qVar.o();
        }
    }

    @Override // k0.b
    public View d() {
        WeakReference weakReference = this.f5086i;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // k0.b
    public Menu e() {
        return this.f5084g;
    }

    @Override // k0.b
    public MenuInflater f() {
        return new k0.j(this.f5083f);
    }

    @Override // k0.b
    public CharSequence g() {
        return this.f5087m.f5096g.getSubtitle();
    }

    @Override // k0.b
    public CharSequence h() {
        return this.f5087m.f5096g.getTitle();
    }

    @Override // k0.b
    public void i() {
        if (this.f5087m.f5099j != this) {
            return;
        }
        l0.r rVar = this.f5084g;
        rVar.z();
        try {
            this.f5085h.a(this, rVar);
        } finally {
            rVar.y();
        }
    }

    @Override // k0.b
    public boolean j() {
        return this.f5087m.f5096g.f5166x;
    }

    @Override // k0.b
    public void k(View view) {
        this.f5087m.f5096g.setCustomView(view);
        this.f5086i = new WeakReference(view);
    }

    @Override // k0.b
    public void l(int i16) {
        m(this.f5087m.f5090a.getResources().getString(i16));
    }

    @Override // k0.b
    public void m(CharSequence charSequence) {
        this.f5087m.f5096g.setSubtitle(charSequence);
    }

    @Override // k0.b
    public void n(int i16) {
        o(this.f5087m.f5090a.getResources().getString(i16));
    }

    @Override // k0.b
    public void o(CharSequence charSequence) {
        this.f5087m.f5096g.setTitle(charSequence);
    }

    @Override // k0.b
    public void p(boolean z16) {
        this.f285262e = z16;
        this.f5087m.f5096g.setTitleOptional(z16);
    }
}
