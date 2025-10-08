package k0;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.q;
import java.lang.ref.WeakReference;
import l0.p;
import l0.r;

/* loaded from: classes12.dex */
public class e extends b implements p {

    /* renamed from: f */
    public final Context f285267f;

    /* renamed from: g */
    public final ActionBarContextView f285268g;

    /* renamed from: h */
    public final a f285269h;

    /* renamed from: i */
    public WeakReference f285270i;

    /* renamed from: m */
    public boolean f285271m;

    /* renamed from: n */
    public final r f285272n;

    public e(Context context, ActionBarContextView actionBarContextView, a aVar, boolean z16) {
        this.f285267f = context;
        this.f285268g = actionBarContextView;
        this.f285269h = aVar;
        r rVar = new r(actionBarContextView.getContext());
        rVar.f294956r = 1;
        this.f285272n = rVar;
        rVar.w(this);
    }

    @Override // k0.b
    public void a() {
        if (this.f285271m) {
            return;
        }
        this.f285271m = true;
        this.f285268g.sendAccessibilityEvent(32);
        this.f285269h.d(this);
    }

    @Override // l0.p
    public boolean b(r rVar, MenuItem menuItem) {
        return this.f285269h.c(this, menuItem);
    }

    @Override // l0.p
    public void c(r rVar) {
        i();
        q qVar = this.f285268g.f5373g;
        if (qVar != null) {
            qVar.o();
        }
    }

    @Override // k0.b
    public View d() {
        WeakReference weakReference = this.f285270i;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // k0.b
    public Menu e() {
        return this.f285272n;
    }

    @Override // k0.b
    public MenuInflater f() {
        return new j(this.f285268g.getContext());
    }

    @Override // k0.b
    public CharSequence g() {
        return this.f285268g.getSubtitle();
    }

    @Override // k0.b
    public CharSequence h() {
        return this.f285268g.getTitle();
    }

    @Override // k0.b
    public void i() {
        this.f285269h.a(this, this.f285272n);
    }

    @Override // k0.b
    public boolean j() {
        return this.f285268g.f5166x;
    }

    @Override // k0.b
    public void k(View view) {
        this.f285268g.setCustomView(view);
        this.f285270i = view != null ? new WeakReference(view) : null;
    }

    @Override // k0.b
    public void l(int i16) {
        m(this.f285267f.getString(i16));
    }

    @Override // k0.b
    public void m(CharSequence charSequence) {
        this.f285268g.setSubtitle(charSequence);
    }

    @Override // k0.b
    public void n(int i16) {
        o(this.f285267f.getString(i16));
    }

    @Override // k0.b
    public void o(CharSequence charSequence) {
        this.f285268g.setTitle(charSequence);
    }

    @Override // k0.b
    public void p(boolean z16) {
        this.f285262e = z16;
        this.f285268g.setTitleOptional(z16);
    }
}
