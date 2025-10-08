package tw4;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class h4 implements MenuItem {
    public Intent A;
    public final Context B;

    /* renamed from: d */
    public boolean f367651d;

    /* renamed from: e */
    public boolean f367652e;

    /* renamed from: g */
    public final int f367654g;

    /* renamed from: h */
    public final int f367655h;

    /* renamed from: i */
    public CharSequence f367656i;

    /* renamed from: m */
    public int f367657m;

    /* renamed from: n */
    public CharSequence f367658n;

    /* renamed from: o */
    public TextUtils.TruncateAt f367659o;

    /* renamed from: q */
    public int f367661q;

    /* renamed from: s */
    public int f367663s;

    /* renamed from: t */
    public int f367664t;

    /* renamed from: u */
    public int f367665u;

    /* renamed from: v */
    public Drawable f367666v;

    /* renamed from: x */
    public ContextMenu.ContextMenuInfo f367668x;

    /* renamed from: y */
    public MenuItem.OnMenuItemClickListener f367669y;

    /* renamed from: z */
    public String f367670z;

    /* renamed from: f */
    public boolean f367653f = false;

    /* renamed from: p */
    public CharSequence f367660p = null;

    /* renamed from: r */
    public boolean f367662r = false;

    /* renamed from: w */
    public boolean f367667w = true;
    public boolean C = false;
    public Boolean D = Boolean.FALSE;
    public Drawable E = null;
    public m4 F = null;
    public v4 G = null;
    public u4 H = null;

    public h4(Context context, int i16, int i17) {
        this.B = context;
        this.f367654g = i16;
        this.f367655h = i17;
        this.f367665u = context.getResources().getColor(R.color.FG_0);
    }

    public boolean c() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f367669y;
        if (onMenuItemClickListener != null) {
            return onMenuItemClickListener.onMenuItemClick(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    public MenuItem d(int i16, int i17) {
        this.f367664t = i16;
        this.f367665u = i17;
        m4 m4Var = this.F;
        if (m4Var != null) {
            ((com.tencent.mm.ui.widget.dialog.f1) m4Var).a(this);
        }
        return this;
    }

    public MenuItem e(Drawable drawable, int i16) {
        this.f367666v = drawable;
        this.f367665u = i16;
        m4 m4Var = this.F;
        if (m4Var != null) {
            ((com.tencent.mm.ui.widget.dialog.f1) m4Var).a(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return (char) 0;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f367655h;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Context context;
        Drawable drawable = this.f367666v;
        if (drawable != null) {
            return drawable;
        }
        if (this.f367664t == 0 || (context = this.B) == null) {
            return null;
        }
        return context.getResources().getDrawable(this.f367664t);
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.A;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f367654g;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f367668x;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return (char) 0;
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
        Context context;
        CharSequence charSequence = this.f367656i;
        if (charSequence != null) {
            return charSequence;
        }
        int i16 = this.f367663s;
        if (i16 == 0 || (context = this.B) == null) {
            return null;
        }
        return context.getString(i16);
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return null;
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
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return true;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return true;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        return null;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i16) {
        return null;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c16) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z16) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z16) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z16) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f367666v = drawable;
        m4 m4Var = this.F;
        if (m4Var != null) {
            ((com.tencent.mm.ui.widget.dialog.f1) m4Var).a(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.A = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c16) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        return null;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f367669y = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c16, char c17) {
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i16) {
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i16) {
        return null;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f367656i = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z16) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        return null;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i16) {
        this.f367663s = i16;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i16) {
        this.f367664t = i16;
        m4 m4Var = this.F;
        if (m4Var != null) {
            ((com.tencent.mm.ui.widget.dialog.f1) m4Var).a(this);
        }
        return this;
    }
}
