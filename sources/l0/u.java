package l0;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class u implements z3.b {
    public int E;
    public View F;
    public g4.f G;
    public MenuItem.OnActionExpandListener H;

    /* renamed from: d, reason: collision with root package name */
    public final int f294969d;

    /* renamed from: e, reason: collision with root package name */
    public final int f294970e;

    /* renamed from: f, reason: collision with root package name */
    public final int f294971f;

    /* renamed from: g, reason: collision with root package name */
    public final int f294972g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f294973h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f294974i;

    /* renamed from: m, reason: collision with root package name */
    public Intent f294975m;

    /* renamed from: n, reason: collision with root package name */
    public char f294976n;

    /* renamed from: p, reason: collision with root package name */
    public char f294978p;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f294980r;

    /* renamed from: t, reason: collision with root package name */
    public final r f294982t;

    /* renamed from: u, reason: collision with root package name */
    public o0 f294983u;

    /* renamed from: v, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f294984v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f294985w;

    /* renamed from: x, reason: collision with root package name */
    public CharSequence f294986x;

    /* renamed from: o, reason: collision with root package name */
    public int f294977o = 4096;

    /* renamed from: q, reason: collision with root package name */
    public int f294979q = 4096;

    /* renamed from: s, reason: collision with root package name */
    public int f294981s = 0;

    /* renamed from: y, reason: collision with root package name */
    public ColorStateList f294987y = null;

    /* renamed from: z, reason: collision with root package name */
    public PorterDuff.Mode f294988z = null;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public int D = 16;
    public boolean I = false;

    public u(r rVar, int i16, int i17, int i18, int i19, CharSequence charSequence, int i26) {
        this.f294982t = rVar;
        this.f294969d = i17;
        this.f294970e = i16;
        this.f294971f = i18;
        this.f294972g = i19;
        this.f294973h = charSequence;
        this.E = i26;
    }

    public static void c(StringBuilder sb6, int i16, int i17, String str) {
        if ((i16 & i17) == i17) {
            sb6.append(str);
        }
    }

    @Override // z3.b
    public z3.b a(g4.f fVar) {
        g4.f fVar2 = this.G;
        if (fVar2 != null) {
            fVar2.getClass();
            fVar2.f235884b = null;
        }
        this.F = null;
        this.G = fVar;
        this.f294982t.p(true);
        g4.f fVar3 = this.G;
        if (fVar3 != null) {
            fVar3.d(new t(this));
        }
        return this;
    }

    @Override // z3.b
    public g4.f b() {
        return this.G;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.E & 8) == 0) {
            return false;
        }
        if (this.F == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.H;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f294982t.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.C && (this.A || this.B)) {
            drawable = drawable.mutate();
            if (this.A) {
                y3.b.h(drawable, this.f294987y);
            }
            if (this.B) {
                y3.b.i(drawable, this.f294988z);
            }
            this.C = false;
        }
        return drawable;
    }

    public boolean e() {
        g4.f fVar;
        if ((this.E & 8) == 0) {
            return false;
        }
        if (this.F == null && (fVar = this.G) != null) {
            this.F = fVar.b(this);
        }
        return this.F != null;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.H;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f294982t.f(this);
        }
        return false;
    }

    public void f(boolean z16) {
        this.D = (z16 ? 4 : 0) | (this.D & (-5));
    }

    public void g(boolean z16) {
        if (z16) {
            this.D |= 32;
        } else {
            this.D &= -33;
        }
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View view = this.F;
        if (view != null) {
            return view;
        }
        g4.f fVar = this.G;
        if (fVar == null) {
            return null;
        }
        View viewB = fVar.b(this);
        this.F = viewB;
        return viewB;
    }

    @Override // z3.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f294979q;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f294978p;
    }

    @Override // z3.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f294985w;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f294970e;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f294980r;
        if (drawable != null) {
            return d(drawable);
        }
        int i16 = this.f294981s;
        if (i16 == 0) {
            return null;
        }
        Drawable drawableA = h0.a.a(this.f294982t.f294945d, i16);
        this.f294981s = 0;
        this.f294980r = drawableA;
        return d(drawableA);
    }

    @Override // z3.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f294987y;
    }

    @Override // z3.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f294988z;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f294975m;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f294969d;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // z3.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f294977o;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f294976n;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f294971f;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f294983u;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f294973h;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f294974i;
        return charSequence != null ? charSequence : this.f294973h;
    }

    @Override // z3.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f294986x;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f294983u != null;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.I;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.D & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.D & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.D & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        g4.f fVar = this.G;
        return (fVar == null || !fVar.c()) ? (this.D & 8) == 0 : (this.D & 8) == 0 && this.G.a();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        int i16;
        this.F = view;
        this.G = null;
        if (view != null && view.getId() == -1 && (i16 = this.f294969d) > 0) {
            view.setId(i16);
        }
        r rVar = this.f294982t;
        rVar.f294955q = true;
        rVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c16) {
        if (this.f294978p == c16) {
            return this;
        }
        this.f294978p = Character.toLowerCase(c16);
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z16) {
        int i16 = this.D;
        int i17 = (z16 ? 1 : 0) | (i16 & (-2));
        this.D = i17;
        if (i16 != i17) {
            this.f294982t.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z16) {
        int i16 = this.D;
        int i17 = i16 & 4;
        r rVar = this.f294982t;
        if (i17 != 0) {
            rVar.getClass();
            ArrayList arrayList = rVar.f294950i;
            int size = arrayList.size();
            rVar.z();
            for (int i18 = 0; i18 < size; i18++) {
                u uVar = (u) arrayList.get(i18);
                if (uVar.f294970e == this.f294970e) {
                    if (((uVar.D & 4) != 0) && uVar.isCheckable()) {
                        boolean z17 = uVar == this;
                        int i19 = uVar.D;
                        int i26 = (z17 ? 2 : 0) | (i19 & (-3));
                        uVar.D = i26;
                        if (i19 != i26) {
                            uVar.f294982t.p(false);
                        }
                    }
                }
            }
            rVar.y();
        } else {
            int i27 = (z16 ? 2 : 0) | (i16 & (-3));
            this.D = i27;
            if (i16 != i27) {
                rVar.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z16) {
        if (z16) {
            this.D |= 16;
        } else {
            this.D &= -17;
        }
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f294981s = 0;
        this.f294980r = drawable;
        this.C = true;
        this.f294982t.p(false);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f294987y = colorStateList;
        this.A = true;
        this.C = true;
        this.f294982t.p(false);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f294988z = mode;
        this.B = true;
        this.C = true;
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f294975m = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c16) {
        if (this.f294976n == c16) {
            return this;
        }
        this.f294976n = c16;
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.H = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f294984v = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c16, char c17) {
        this.f294976n = c16;
        this.f294978p = Character.toLowerCase(c17);
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i16) {
        int i17 = i16 & 3;
        if (i17 != 0 && i17 != 1 && i17 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.E = i16;
        r rVar = this.f294982t;
        rVar.f294955q = true;
        rVar.p(true);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i16) {
        setShowAsAction(i16);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f294973h = charSequence;
        this.f294982t.p(false);
        o0 o0Var = this.f294983u;
        if (o0Var != null) {
            o0Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f294974i = charSequence;
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z16) {
        int i16 = this.D;
        int i17 = (z16 ? 0 : 8) | (i16 & (-9));
        this.D = i17;
        if (i16 != i17) {
            r rVar = this.f294982t;
            rVar.f294952n = true;
            rVar.p(true);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f294973h;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // z3.b, android.view.MenuItem
    public z3.b setContentDescription(CharSequence charSequence) {
        this.f294985w = charSequence;
        this.f294982t.p(false);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public z3.b setTooltipText(CharSequence charSequence) {
        this.f294986x = charSequence;
        this.f294982t.p(false);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c16, int i16) {
        if (this.f294978p == c16 && this.f294979q == i16) {
            return this;
        }
        this.f294978p = Character.toLowerCase(c16);
        this.f294979q = KeyEvent.normalizeMetaState(i16);
        this.f294982t.p(false);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c16, int i16) {
        if (this.f294976n == c16 && this.f294977o == i16) {
            return this;
        }
        this.f294976n = c16;
        this.f294977o = KeyEvent.normalizeMetaState(i16);
        this.f294982t.p(false);
        return this;
    }

    @Override // z3.b, android.view.MenuItem
    public MenuItem setShortcut(char c16, char c17, int i16, int i17) {
        this.f294976n = c16;
        this.f294977o = KeyEvent.normalizeMetaState(i16);
        this.f294978p = Character.toLowerCase(c17);
        this.f294979q = KeyEvent.normalizeMetaState(i17);
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i16) {
        this.f294980r = null;
        this.f294981s = i16;
        this.C = true;
        this.f294982t.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i16) {
        setTitle(this.f294982t.f294945d.getString(i16));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i16) {
        int i17;
        r rVar = this.f294982t;
        Context context = rVar.f294945d;
        View viewInflate = LayoutInflater.from(context).inflate(i16, (ViewGroup) new LinearLayout(context), false);
        this.F = viewInflate;
        this.G = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i17 = this.f294969d) > 0) {
            viewInflate.setId(i17);
        }
        rVar.f294955q = true;
        rVar.p(true);
        return this;
    }
}
