package k0;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import l0.j0;

/* loaded from: classes12.dex */
public class g extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f285277a;

    /* renamed from: b, reason: collision with root package name */
    public final b f285278b;

    public g(Context context, b bVar) {
        this.f285277a = context;
        this.f285278b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f285278b.a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f285278b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new j0(this.f285277a, (z3.a) this.f285278b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f285278b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f285278b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f285278b.f285261d;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f285278b.h();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f285278b.f285262e;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f285278b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f285278b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f285278b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f285278b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f285278b.f285261d = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f285278b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z16) {
        this.f285278b.p(z16);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i16) {
        this.f285278b.l(i16);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i16) {
        this.f285278b.n(i16);
    }
}
