package l0;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public abstract class z extends e implements MenuItem {

    /* renamed from: g, reason: collision with root package name */
    public Method f294994g;

    public z(Context context, z3.b bVar) {
        super(context, bVar);
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return ((z3.b) this.f294880d).collapseActionView();
    }

    public abstract v d(ActionProvider actionProvider);

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return ((z3.b) this.f294880d).expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        g4.f fVarB = ((z3.b) this.f294880d).b();
        if (fVarB instanceof v) {
            return ((v) fVarB).f294989c;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = ((z3.b) this.f294880d).getActionView();
        return actionView instanceof w ? (View) ((w) actionView).f294991d : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return ((z3.b) this.f294880d).getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return ((z3.b) this.f294880d).getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return ((z3.b) this.f294880d).getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return ((z3.b) this.f294880d).getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return ((z3.b) this.f294880d).getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return ((z3.b) this.f294880d).getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return ((z3.b) this.f294880d).getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return ((z3.b) this.f294880d).getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return ((z3.b) this.f294880d).getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return ((z3.b) this.f294880d).getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return ((z3.b) this.f294880d).getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return ((z3.b) this.f294880d).getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return ((z3.b) this.f294880d).getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return ((z3.b) this.f294880d).getSubMenu();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return ((z3.b) this.f294880d).getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return ((z3.b) this.f294880d).getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return ((z3.b) this.f294880d).getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return ((z3.b) this.f294880d).hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return ((z3.b) this.f294880d).isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return ((z3.b) this.f294880d).isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return ((z3.b) this.f294880d).isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return ((z3.b) this.f294880d).isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return ((z3.b) this.f294880d).isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        ((z3.b) this.f294880d).a(actionProvider != null ? d(actionProvider) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new w(view);
        }
        ((z3.b) this.f294880d).setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c16) {
        ((z3.b) this.f294880d).setAlphabeticShortcut(c16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z16) {
        ((z3.b) this.f294880d).setCheckable(z16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z16) {
        ((z3.b) this.f294880d).setChecked(z16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        ((z3.b) this.f294880d).setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z16) {
        ((z3.b) this.f294880d).setEnabled(z16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        ((z3.b) this.f294880d).setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        ((z3.b) this.f294880d).setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        ((z3.b) this.f294880d).setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        ((z3.b) this.f294880d).setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c16) {
        ((z3.b) this.f294880d).setNumericShortcut(c16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        ((z3.b) this.f294880d).setOnActionExpandListener(onActionExpandListener != null ? new x(this, onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        ((z3.b) this.f294880d).setOnMenuItemClickListener(onMenuItemClickListener != null ? new y(this, onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c16, char c17) {
        ((z3.b) this.f294880d).setShortcut(c16, c17);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i16) {
        ((z3.b) this.f294880d).setShowAsAction(i16);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i16) {
        ((z3.b) this.f294880d).setShowAsActionFlags(i16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        ((z3.b) this.f294880d).setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        ((z3.b) this.f294880d).setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        ((z3.b) this.f294880d).setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z16) {
        return ((z3.b) this.f294880d).setVisible(z16);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c16, int i16) {
        ((z3.b) this.f294880d).setAlphabeticShortcut(c16, i16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i16) {
        ((z3.b) this.f294880d).setIcon(i16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c16, int i16) {
        ((z3.b) this.f294880d).setNumericShortcut(c16, i16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c16, char c17, int i16, int i17) {
        ((z3.b) this.f294880d).setShortcut(c16, c17, i16, i17);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i16) {
        ((z3.b) this.f294880d).setTitle(i16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i16) {
        Object obj = this.f294880d;
        ((z3.b) obj).setActionView(i16);
        View actionView = ((z3.b) obj).getActionView();
        if (actionView instanceof CollapsibleActionView) {
            ((z3.b) obj).setActionView(new w(actionView));
        }
        return this;
    }
}
