package ew4;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.q;
import androidx.appcompat.widget.z2;
import java.lang.ref.WeakReference;
import l0.p;
import l0.r;

/* loaded from: classes12.dex */
public class j extends k0.b implements p {

    /* renamed from: f */
    public final Context f224420f;

    /* renamed from: g */
    public final r f224421g;

    /* renamed from: h */
    public k0.a f224422h;

    /* renamed from: i */
    public WeakReference f224423i;

    /* renamed from: m */
    public final /* synthetic */ k f224424m;

    public j(k kVar, Context context, k0.a aVar) {
        this.f224424m = kVar;
        this.f224420f = context;
        this.f224422h = aVar;
        r rVar = new r(context);
        rVar.f294956r = 1;
        this.f224421g = rVar;
        rVar.w(this);
    }

    @Override // k0.b
    public void a() {
        k kVar = this.f224424m;
        if (kVar.f224435i != this) {
            return;
        }
        if ((kVar.f224442p || kVar.f224443q) ? false : true) {
            this.f224422h.d(this);
        } else {
            kVar.f224436j = this;
            kVar.f224437k = this.f224422h;
        }
        this.f224422h = null;
        kVar.N(false);
        ActionBarContextView actionBarContextView = kVar.f224432f;
        if (actionBarContextView.f5159q == null) {
            actionBarContextView.removeAllViews();
            actionBarContextView.f5160r = null;
            actionBarContextView.f5372f = null;
        }
        ((z2) kVar.f224431e).f5606a.sendAccessibilityEvent(32);
        kVar.f224435i = null;
    }

    @Override // l0.p
    public boolean b(r rVar, MenuItem menuItem) {
        k0.a aVar = this.f224422h;
        if (aVar != null) {
            return aVar.c(this, menuItem);
        }
        return false;
    }

    @Override // l0.p
    public void c(r rVar) {
        if (this.f224422h == null) {
            return;
        }
        i();
        q qVar = this.f224424m.f224432f.f5373g;
        if (qVar != null) {
            qVar.o();
        }
    }

    @Override // k0.b
    public View d() {
        WeakReference weakReference = this.f224423i;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // k0.b
    public Menu e() {
        return this.f224421g;
    }

    @Override // k0.b
    public MenuInflater f() {
        return new k0.j(this.f224420f);
    }

    @Override // k0.b
    public CharSequence g() {
        return this.f224424m.f224432f.getSubtitle();
    }

    @Override // k0.b
    public CharSequence h() {
        return this.f224424m.f224432f.getTitle();
    }

    @Override // k0.b
    public void i() {
        if (this.f224424m.f224435i != this) {
            return;
        }
        r rVar = this.f224421g;
        rVar.z();
        try {
            this.f224422h.a(this, rVar);
        } finally {
            rVar.y();
        }
    }

    @Override // k0.b
    public boolean j() {
        return this.f224424m.f224432f.f5166x;
    }

    @Override // k0.b
    public void k(View view) {
        this.f224424m.f224432f.setCustomView(view);
        this.f224423i = new WeakReference(view);
    }

    @Override // k0.b
    public void l(int i16) {
        m(this.f224424m.f224427a.getResources().getString(i16));
    }

    @Override // k0.b
    public void m(CharSequence charSequence) {
        this.f224424m.f224432f.setSubtitle(charSequence);
    }

    @Override // k0.b
    public void n(int i16) {
        o(this.f224424m.f224427a.getResources().getString(i16));
    }

    @Override // k0.b
    public void o(CharSequence charSequence) {
        this.f224424m.f224432f.setTitle(charSequence);
    }

    @Override // k0.b
    public void p(boolean z16) {
        this.f285262e = z16;
        this.f224424m.f224432f.setTitleOptional(z16);
    }
}
