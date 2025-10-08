package tw4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class g4 implements ContextMenu {

    /* renamed from: d, reason: collision with root package name */
    public final List f367632d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f367633e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f367634f;

    public g4(Context context) {
        this.f367634f = context;
    }

    public MenuItem a(int i16, int i17) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367663s = i17;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public MenuItem add(int i16, int i17, int i18, int i19) {
        h4 h4Var = new h4(this.f367634f, i17, i16);
        h4Var.f367663s = i19;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i16, int i17, int i18, ComponentName componentName, Intent[] intentArr, Intent intent, int i19, MenuItem[] menuItemArr) {
        return 0;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16) {
        return null;
    }

    public MenuItem b(int i16, int i17, int i18) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367663s = i17;
        h4Var.setIcon(i18);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem c(int i16, int i17, int i18, CharSequence charSequence, int i19) {
        h4 h4Var = new h4(this.f367634f, i17, i16);
        h4Var.f367656i = charSequence;
        h4Var.setIcon(i19);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public void clear() {
        List list = this.f367632d;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            h4 h4Var = (h4) ((MenuItem) it.next());
            h4Var.f367668x = null;
            h4Var.f367669y = null;
        }
        ((ArrayList) list).clear();
        this.f367633e = null;
    }

    @Override // android.view.ContextMenu
    public void clearHeader() {
    }

    @Override // android.view.Menu
    public void close() {
    }

    public MenuItem d(int i16, int i17, CharSequence charSequence) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new ForegroundColorSpan(i17), 0, spannableString.length(), 0);
        h4Var.f367656i = spannableString;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem e(int i16, int i17, CharSequence charSequence, int i18, int i19, boolean z16) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.d(i18, i19);
        h4Var.f367662r = z16;
        ((ArrayList) this.f367632d).add(i17, h4Var);
        return h4Var;
    }

    public MenuItem f(int i16, CharSequence charSequence) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i16) {
        Iterator it = ((ArrayList) this.f367632d).iterator();
        while (it.hasNext()) {
            MenuItem menuItem = (MenuItem) it.next();
            if (menuItem.getItemId() == i16) {
                return menuItem;
            }
        }
        return null;
    }

    public MenuItem g(int i16, CharSequence charSequence, int i17) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.setIcon(i17);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i16) {
        return (MenuItem) ((ArrayList) this.f367632d).get(i16);
    }

    public MenuItem h(int i16, CharSequence charSequence, int i17, int i18) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.d(i17, i18);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return false;
    }

    public MenuItem i(int i16, CharSequence charSequence, int i17, int i18, int i19) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.f367657m = i17;
        h4Var.d(i18, i19);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i16, KeyEvent keyEvent) {
        return false;
    }

    public MenuItem j(int i16, CharSequence charSequence, int i17, int i18, boolean z16) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.d(i17, i18);
        h4Var.f367662r = z16;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem k(int i16, CharSequence charSequence, int i17, int i18, boolean z16, boolean z17) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.d(i17, i18);
        h4Var.f367651d = z16;
        h4Var.f367652e = z17;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem l(int i16, CharSequence charSequence, int i17, boolean z16) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.setIcon(i17);
        h4Var.f367662r = z16;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem m(int i16, CharSequence charSequence, Drawable drawable) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.setIcon(drawable);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem n(int i16, CharSequence charSequence, Drawable drawable, int i17) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.setIcon(drawable);
        h4Var.e(drawable, i17);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem o(int i16, CharSequence charSequence, CharSequence charSequence2) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.f367660p = charSequence2;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem p(int i16, CharSequence charSequence, CharSequence charSequence2, int i17) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.f367660p = charSequence2;
        h4Var.setIcon(i17);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i16, int i17) {
        return false;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i16, KeyEvent keyEvent, int i17) {
        return false;
    }

    public MenuItem q(int i16, CharSequence charSequence, CharSequence charSequence2, int i17, int i18) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.f367660p = charSequence2;
        h4Var.d(i17, i18);
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem r(int i16, CharSequence charSequence, CharSequence charSequence2, Drawable drawable, int i17, boolean z16) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.f367660p = charSequence2;
        h4Var.e(drawable, i17);
        h4Var.f367662r = z16;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public void removeGroup(int i16) {
    }

    @Override // android.view.Menu
    public void removeItem(int i16) {
        ArrayList arrayList = new ArrayList();
        List list = this.f367632d;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            MenuItem menuItem = (MenuItem) it.next();
            if (menuItem.getItemId() == i16) {
                arrayList.add(menuItem);
            }
        }
        ((ArrayList) list).removeAll(arrayList);
    }

    public MenuItem s(int i16, CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z16) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.f367660p = charSequence2;
        h4Var.setIcon(drawable);
        h4Var.f367662r = z16;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i16, boolean z16, boolean z17) {
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i16, boolean z16) {
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i16, boolean z16) {
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderIcon(int i16) {
        return this;
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderTitle(int i16) {
        String string;
        if (i16 > 0 && (string = this.f367634f.getString(i16)) != null) {
            this.f367633e = string;
        }
        return this;
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderView(View view) {
        return this;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z16) {
    }

    @Override // android.view.Menu
    public int size() {
        List list = this.f367632d;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public MenuItem t(int i16, CharSequence charSequence, boolean z16) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.f367662r = z16;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem u(int i16, CharSequence charSequence, boolean z16, boolean z17) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367651d = z16;
        h4Var.f367652e = z17;
        h4Var.f367656i = charSequence;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem v(MenuItem menuItem) {
        if (menuItem == null) {
            return null;
        }
        ((ArrayList) this.f367632d).add(menuItem);
        return null;
    }

    public MenuItem w(int i16, CharSequence charSequence, int i17) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367656i = charSequence;
        h4Var.setIcon(i17);
        h4Var.D = Boolean.TRUE;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public MenuItem x(int i16, int i17, int i18) {
        h4 h4Var = new h4(this.f367634f, i16, 0);
        h4Var.f367663s = i17;
        h4Var.f367657m = i18;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    public int y(int i16) {
        Iterator it = ((ArrayList) this.f367632d).iterator();
        int i17 = -1;
        while (it.hasNext()) {
            i17++;
            if (((MenuItem) it.next()).getItemId() == i16) {
                return i17;
            }
        }
        return -1;
    }

    public boolean z() {
        return ((ArrayList) this.f367632d).size() == 0;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16, int i17, int i18, int i19) {
        return null;
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderIcon(Drawable drawable) {
        return this;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16, int i17, int i18, CharSequence charSequence) {
        return null;
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderTitle(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        this.f367633e = charSequence;
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(int i16, int i17, int i18, CharSequence charSequence) {
        h4 h4Var = new h4(this.f367634f, i17, i16);
        h4Var.f367656i = charSequence;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public MenuItem add(int i16) {
        h4 h4Var = new h4(this.f367634f, 0, 0);
        h4Var.f367663s = i16;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        h4 h4Var = new h4(this.f367634f, 0, 0);
        h4Var.f367656i = charSequence;
        ((ArrayList) this.f367632d).add(h4Var);
        return h4Var;
    }
}
