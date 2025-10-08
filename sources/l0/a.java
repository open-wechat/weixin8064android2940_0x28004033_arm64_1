package l0;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes12.dex */
public class a implements z3.b {

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f294837d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f294838e;

    /* renamed from: f, reason: collision with root package name */
    public Intent f294839f;

    /* renamed from: g, reason: collision with root package name */
    public char f294840g;

    /* renamed from: i, reason: collision with root package name */
    public char f294842i;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f294844n;

    /* renamed from: o, reason: collision with root package name */
    public final Context f294845o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f294846p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f294847q;

    /* renamed from: h, reason: collision with root package name */
    public int f294841h = 4096;

    /* renamed from: m, reason: collision with root package name */
    public int f294843m = 4096;

    /* renamed from: r, reason: collision with root package name */
    public ColorStateList f294848r = null;

    /* renamed from: s, reason: collision with root package name */
    public PorterDuff.Mode f294849s = null;

    /* renamed from: t, reason: collision with root package name */
    public boolean f294850t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f294851u = false;

    /* renamed from: v, reason: collision with root package name */
    public int f294852v = 16;

    public a(Context context, int i16, int i17, int i18, int i19, CharSequence charSequence) {
        this.f294845o = context;
        this.f294837d = charSequence;
    }

    @Override // z3.b
    public z3.b a(g4.f fVar) {
        throw new UnsupportedOperationException();
    }

    @Override // z3.b
    public g4.f b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.f294844n;
        if (drawable != null) {
            if (this.f294850t || this.f294851u) {
                this.f294844n = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f294844n = drawableMutate;
                if (this.f294850t) {
                    y3.b.h(drawableMutate, this.f294848r);
                }
                if (this.f294851u) {
                    y3.b.i(this.f294844n, this.f294849s);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // z3.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f294843m;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f294842i;
    }

    @Override // z3.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f294846p;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f294844n;
    }

    @Override // z3.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f294848r;
    }

    @Override // z3.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f294849s;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f294839f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // z3.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f294841h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f294840g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f294837d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f294838e;
        return charSequence != null ? charSequence : this.f294837d;
    }

    @Override // z3.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f294847q;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f294852v & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f294852v & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f294852v & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f294852v & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c16) {
        this.f294842i = Character.toLowerCase(c16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z16) {
        this.f294852v = (z16 ? 1 : 0) | (this.f294852v & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z16) {
        this.f294852v = (z16 ? 2 : 0) | (this.f294852v & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f294846p = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z16) {
        this.f294852v = (z16 ? 16 : 0) | (this.f294852v & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f294844n = drawable;
        c();
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f294848r = colorStateList;
        this.f294850t = true;
        c();
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f294849s = mode;
        this.f294851u = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f294839f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c16) {
        this.f294840g = c16;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c16, char c17) {
        this.f294840g = c16;
        this.f294842i = Character.toLowerCase(c17);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i16) {
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i16) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f294837d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f294838e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f294847q = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z16) {
        this.f294852v = (this.f294852v & 8) | (z16 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i16) {
        throw new UnsupportedOperationException();
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c16, int i16) {
        this.f294842i = Character.toLowerCase(c16);
        this.f294843m = KeyEvent.normalizeMetaState(i16);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public z3.b setContentDescription(CharSequence charSequence) {
        this.f294846p = charSequence;
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c16, int i16) {
        this.f294840g = c16;
        this.f294841h = KeyEvent.normalizeMetaState(i16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i16) {
        this.f294837d = this.f294845o.getResources().getString(i16);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public z3.b setTooltipText(CharSequence charSequence) {
        this.f294847q = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i16) {
        Object obj = u3.j.f369215a;
        this.f294844n = u3.e.b(this.f294845o, i16);
        c();
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setShortcut(char c16, char c17, int i16, int i17) {
        this.f294840g = c16;
        this.f294841h = KeyEvent.normalizeMetaState(i16);
        this.f294842i = Character.toLowerCase(c17);
        this.f294843m = KeyEvent.normalizeMetaState(i17);
        return this;
    }
}
