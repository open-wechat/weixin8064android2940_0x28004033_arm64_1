package l0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public class j0 extends e implements Menu {
    public j0(Context context, z3.a aVar) {
        super(context, aVar);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return c(((r) ((z3.a) this.f294880d)).a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i16, int i17, int i18, ComponentName componentName, Intent[] intentArr, Intent intent, int i19, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = ((r) ((z3.a) this.f294880d)).addIntentOptions(i16, i17, i18, componentName, intentArr, intent, i19, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i26 = 0; i26 < length; i26++) {
                menuItemArr[i26] = c(menuItemArr2[i26]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return ((r) ((z3.a) this.f294880d)).addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public void clear() {
        Object obj = this.f294867f;
        if (obj != null) {
            ((t0.n) obj).clear();
        }
        ((r) ((z3.a) this.f294880d)).clear();
    }

    @Override // android.view.Menu
    public void close() {
        ((r) ((z3.a) this.f294880d)).c(true);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i16) {
        return c(((r) ((z3.a) this.f294880d)).findItem(i16));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i16) {
        return c(((r) ((z3.a) this.f294880d)).getItem(i16));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return ((r) ((z3.a) this.f294880d)).hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i16, KeyEvent keyEvent) {
        return ((r) ((z3.a) this.f294880d)).isShortcutKey(i16, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i16, int i17) {
        return ((r) ((z3.a) this.f294880d)).performIdentifierAction(i16, i17);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i16, KeyEvent keyEvent, int i17) {
        return ((r) ((z3.a) this.f294880d)).performShortcut(i16, keyEvent, i17);
    }

    @Override // android.view.Menu
    public void removeGroup(int i16) {
        Map map = this.f294867f;
        if (map != null) {
            Iterator it = ((t0.j) ((t0.b) map).keySet()).iterator();
            while (true) {
                t0.h hVar = (t0.h) it;
                if (!hVar.hasNext()) {
                    break;
                } else if (i16 == ((MenuItem) hVar.next()).getGroupId()) {
                    hVar.remove();
                }
            }
        }
        ((r) ((z3.a) this.f294880d)).removeGroup(i16);
    }

    @Override // android.view.Menu
    public void removeItem(int i16) {
        Map map = this.f294867f;
        if (map != null) {
            Iterator it = ((t0.j) ((t0.b) map).keySet()).iterator();
            while (true) {
                t0.h hVar = (t0.h) it;
                if (!hVar.hasNext()) {
                    break;
                } else if (i16 == ((MenuItem) hVar.next()).getItemId()) {
                    hVar.remove();
                    break;
                }
            }
        }
        ((r) ((z3.a) this.f294880d)).removeItem(i16);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i16, boolean z16, boolean z17) {
        ((r) ((z3.a) this.f294880d)).setGroupCheckable(i16, z16, z17);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i16, boolean z16) {
        ((r) ((z3.a) this.f294880d)).setGroupEnabled(i16, z16);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i16, boolean z16) {
        ((r) ((z3.a) this.f294880d)).setGroupVisible(i16, z16);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z16) {
        ((z3.a) this.f294880d).setQwertyMode(z16);
    }

    @Override // android.view.Menu
    public int size() {
        return ((r) ((z3.a) this.f294880d)).size();
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16) {
        return ((r) ((z3.a) this.f294880d)).addSubMenu(i16);
    }

    @Override // android.view.Menu
    public MenuItem add(int i16) {
        return c(((r) ((z3.a) this.f294880d)).add(i16));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16, int i17, int i18, CharSequence charSequence) {
        return ((z3.a) this.f294880d).addSubMenu(i16, i17, i18, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i16, int i17, int i18, CharSequence charSequence) {
        return c(((r) ((z3.a) this.f294880d)).a(i16, i17, i18, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16, int i17, int i18, int i19) {
        return ((r) ((z3.a) this.f294880d)).addSubMenu(i16, i17, i18, i19);
    }

    @Override // android.view.Menu
    public MenuItem add(int i16, int i17, int i18, int i19) {
        return c(((r) ((z3.a) this.f294880d)).add(i16, i17, i18, i19));
    }
}
