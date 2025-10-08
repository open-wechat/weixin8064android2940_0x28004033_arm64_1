package l0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import com.eclipsesource.mmv8.Platform;
import g4.q1;
import g4.r1;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public class r implements z3.a {
    public static final int[] E = {1, 4, 5, 3, 2, 0};
    public u B;
    public boolean D;

    /* renamed from: d */
    public final Context f294945d;

    /* renamed from: e */
    public final Resources f294946e;

    /* renamed from: f */
    public boolean f294947f;

    /* renamed from: g */
    public boolean f294948g;

    /* renamed from: h */
    public p f294949h;

    /* renamed from: i */
    public final ArrayList f294950i;

    /* renamed from: m */
    public final ArrayList f294951m;

    /* renamed from: n */
    public boolean f294952n;

    /* renamed from: o */
    public final ArrayList f294953o;

    /* renamed from: p */
    public final ArrayList f294954p;

    /* renamed from: q */
    public boolean f294955q;

    /* renamed from: s */
    public CharSequence f294957s;

    /* renamed from: t */
    public Drawable f294958t;

    /* renamed from: u */
    public View f294959u;

    /* renamed from: r */
    public int f294956r = 0;

    /* renamed from: v */
    public boolean f294960v = false;

    /* renamed from: w */
    public boolean f294961w = false;

    /* renamed from: x */
    public boolean f294962x = false;

    /* renamed from: y */
    public boolean f294963y = false;

    /* renamed from: z */
    public final ArrayList f294964z = new ArrayList();
    public final CopyOnWriteArrayList A = new CopyOnWriteArrayList();
    public boolean C = false;

    public r(Context context) {
        boolean zB;
        boolean z16 = false;
        this.f294945d = context;
        Resources resources = context.getResources();
        this.f294946e = resources;
        this.f294950i = new ArrayList();
        this.f294951m = new ArrayList();
        this.f294952n = true;
        this.f294953o = new ArrayList();
        this.f294954p = new ArrayList();
        this.f294955q = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = r1.f235940a;
            if (Build.VERSION.SDK_INT >= 28) {
                zB = q1.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", Platform.ANDROID);
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z16 = true;
            }
        }
        this.f294948g = z16;
    }

    public MenuItem a(int i16, int i17, int i18, CharSequence charSequence) {
        int i19;
        int i26 = ((-65536) & i18) >> 16;
        if (i26 < 0 || i26 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i27 = (E[i26] << 16) | (65535 & i18);
        u uVar = new u(this, i16, i17, i18, i27, charSequence, this.f294956r);
        ArrayList arrayList = this.f294950i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                i19 = 0;
                break;
            }
            if (((u) arrayList.get(size)).f294972g <= i27) {
                i19 = size + 1;
                break;
            }
        }
        arrayList.add(i19, uVar);
        p(true);
        return uVar;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i16, int i17, int i18, ComponentName componentName, Intent[] intentArr, Intent intent, int i19, MenuItem[] menuItemArr) {
        int i26;
        PackageManager packageManager = this.f294945d.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i19 & 1) == 0) {
            removeGroup(i16);
        }
        for (int i27 = 0; i27 < size; i27++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i27);
            int i28 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i28 < 0 ? intent : intentArr[i28]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = a(i16, i17, i18, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i26 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i26] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(g0 g0Var, Context context) {
        this.A.add(new WeakReference(g0Var));
        g0Var.b(context, this);
        this.f294955q = true;
    }

    public final void c(boolean z16) {
        if (this.f294963y) {
            return;
        }
        this.f294963y = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.A;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            g0 g0Var = (g0) weakReference.get();
            if (g0Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                g0Var.a(this, z16);
            }
        }
        this.f294963y = false;
    }

    @Override // android.view.Menu
    public void clear() {
        u uVar = this.B;
        if (uVar != null) {
            d(uVar);
        }
        this.f294950i.clear();
        p(true);
    }

    public void clearHeader() {
        this.f294958t = null;
        this.f294957s = null;
        this.f294959u = null;
        p(false);
    }

    @Override // android.view.Menu
    public void close() {
        c(true);
    }

    public boolean d(u uVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A;
        boolean zI = false;
        if (!copyOnWriteArrayList.isEmpty() && this.B == uVar) {
            z();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                g0 g0Var = (g0) weakReference.get();
                if (g0Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zI = g0Var.i(this, uVar);
                    if (zI) {
                        break;
                    }
                }
            }
            y();
            if (zI) {
                this.B = null;
            }
        }
        return zI;
    }

    public boolean e(r rVar, MenuItem menuItem) {
        p pVar = this.f294949h;
        return pVar != null && pVar.b(rVar, menuItem);
    }

    public boolean f(u uVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A;
        boolean zJ = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        z();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            g0 g0Var = (g0) weakReference.get();
            if (g0Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zJ = g0Var.j(this, uVar);
                if (zJ) {
                    break;
                }
            }
        }
        y();
        if (zJ) {
            this.B = uVar;
        }
        return zJ;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i16) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i17 = 0; i17 < size; i17++) {
            u uVar = (u) this.f294950i.get(i17);
            if (uVar.f294969d == i16) {
                return uVar;
            }
            if (uVar.hasSubMenu() && (menuItemFindItem = uVar.f294983u.findItem(i16)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public u g(int i16, KeyEvent keyEvent) {
        ArrayList arrayList = this.f294964z;
        arrayList.clear();
        h(arrayList, i16, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (u) arrayList.get(0);
        }
        boolean zN = n();
        for (int i17 = 0; i17 < size; i17++) {
            u uVar = (u) arrayList.get(i17);
            char c16 = zN ? uVar.f294978p : uVar.f294976n;
            char[] cArr = keyData.meta;
            if ((c16 == cArr[0] && (metaState & 2) == 0) || ((c16 == cArr[2] && (metaState & 2) != 0) || (zN && c16 == '\b' && i16 == 67))) {
                return uVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i16) {
        return (MenuItem) this.f294950i.get(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(java.util.List r17, int r18, android.view.KeyEvent r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r16.n()
            int r4 = r19.getModifiers()
            android.view.KeyCharacterMap$KeyData r5 = new android.view.KeyCharacterMap$KeyData
            r5.<init>()
            boolean r6 = r2.getKeyData(r5)
            r7 = 67
            if (r6 != 0) goto L1e
            if (r1 == r7) goto L1e
            return
        L1e:
            r6 = r16
            java.util.ArrayList r8 = r6.f294950i
            int r9 = r8.size()
            r10 = 0
            r11 = r10
        L28:
            if (r11 >= r9) goto L7f
            java.lang.Object r12 = r8.get(r11)
            l0.u r12 = (l0.u) r12
            boolean r13 = r12.hasSubMenu()
            if (r13 == 0) goto L3b
            l0.o0 r13 = r12.f294983u
            r13.h(r0, r1, r2)
        L3b:
            if (r3 == 0) goto L40
            char r13 = r12.f294978p
            goto L42
        L40:
            char r13 = r12.f294976n
        L42:
            if (r3 == 0) goto L47
            int r14 = r12.f294979q
            goto L49
        L47:
            int r14 = r12.f294977o
        L49:
            r15 = 69647(0x1100f, float:9.7596E-41)
            r7 = r4 & r15
            r14 = r14 & r15
            if (r7 != r14) goto L53
            r7 = 1
            goto L54
        L53:
            r7 = r10
        L54:
            if (r7 == 0) goto L7a
            if (r13 == 0) goto L7a
            char[] r7 = r5.meta
            char r14 = r7[r10]
            if (r13 == r14) goto L6e
            r14 = 2
            char r7 = r7[r14]
            if (r13 == r7) goto L6e
            if (r3 == 0) goto L7a
            r7 = 8
            if (r13 != r7) goto L7a
            r7 = 67
            if (r1 != r7) goto L7c
            goto L70
        L6e:
            r7 = 67
        L70:
            boolean r13 = r12.isEnabled()
            if (r13 == 0) goto L7c
            r0.add(r12)
            goto L7c
        L7a:
            r7 = 67
        L7c:
            int r11 = r11 + 1
            goto L28
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.r.h(java.util.List, int, android.view.KeyEvent):void");
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.D) {
            return true;
        }
        int size = size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((u) this.f294950i.get(i16)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i() {
        ArrayList arrayListL = l();
        if (this.f294955q) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.A;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean zF = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                g0 g0Var = (g0) weakReference.get();
                if (g0Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zF |= g0Var.f();
                }
            }
            ArrayList arrayList = this.f294953o;
            ArrayList arrayList2 = this.f294954p;
            if (zF) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i16 = 0; i16 < size; i16++) {
                    u uVar = (u) arrayListL.get(i16);
                    if ((uVar.D & 32) == 32) {
                        arrayList.add(uVar);
                    } else {
                        arrayList2.add(uVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.f294955q = false;
        }
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i16, KeyEvent keyEvent) {
        return g(i16, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public r k() {
        return this;
    }

    public ArrayList l() {
        boolean z16 = this.f294952n;
        ArrayList arrayList = this.f294951m;
        if (!z16) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f294950i;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            u uVar = (u) arrayList2.get(i16);
            if (uVar.isVisible()) {
                arrayList.add(uVar);
            }
        }
        this.f294952n = false;
        this.f294955q = true;
        return arrayList;
    }

    public boolean m() {
        return this.C;
    }

    public boolean n() {
        return this.f294947f;
    }

    public boolean o() {
        return this.f294948g;
    }

    public void p(boolean z16) {
        if (this.f294960v) {
            this.f294961w = true;
            if (z16) {
                this.f294962x = true;
                return;
            }
            return;
        }
        if (z16) {
            this.f294952n = true;
            this.f294955q = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.A;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        z();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            g0 g0Var = (g0) weakReference.get();
            if (g0Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                g0Var.e(z16);
            }
        }
        y();
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i16, int i17) {
        return q(findItem(i16), null, i17);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i16, KeyEvent keyEvent, int i17) {
        u uVarG = g(i16, keyEvent);
        boolean zQ = uVarG != null ? q(uVarG, null, i17) : false;
        if ((i17 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q(android.view.MenuItem r17, l0.g0 r18, int r19) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.r.q(android.view.MenuItem, l0.g0, int):boolean");
    }

    public void r(g0 g0Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            g0 g0Var2 = (g0) weakReference.get();
            if (g0Var2 == null || g0Var2 == g0Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i16) {
        ArrayList arrayList;
        int size = size();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            arrayList = this.f294950i;
            if (i18 >= size) {
                i18 = -1;
                break;
            } else if (((u) arrayList.get(i18)).f294970e == i16) {
                break;
            } else {
                i18++;
            }
        }
        if (i18 >= 0) {
            int size2 = arrayList.size() - i18;
            while (true) {
                int i19 = i17 + 1;
                if (i17 >= size2 || ((u) arrayList.get(i18)).f294970e != i16) {
                    break;
                }
                if (i18 >= 0 && i18 < arrayList.size()) {
                    arrayList.remove(i18);
                }
                i17 = i19;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i16) {
        ArrayList arrayList;
        int size = size();
        int i17 = 0;
        while (true) {
            arrayList = this.f294950i;
            if (i17 >= size) {
                i17 = -1;
                break;
            } else if (((u) arrayList.get(i17)).f294969d == i16) {
                break;
            } else {
                i17++;
            }
        }
        if (i17 < 0 || i17 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i17);
        p(true);
    }

    public void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = size();
        for (int i16 = 0; i16 < size; i16++) {
            MenuItem item = getItem(i16);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((o0) item.getSubMenu()).s(bundle);
            }
        }
        int i17 = bundle.getInt("android:menu:expandedactionview");
        if (i17 <= 0 || (menuItemFindItem = findItem(i17)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i16, boolean z16, boolean z17) {
        ArrayList arrayList = this.f294950i;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            u uVar = (u) arrayList.get(i17);
            if (uVar.f294970e == i16) {
                uVar.f(z17);
                uVar.setCheckable(z16);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z16) {
        this.C = z16;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i16, boolean z16) {
        ArrayList arrayList = this.f294950i;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            u uVar = (u) arrayList.get(i17);
            if (uVar.f294970e == i16) {
                uVar.setEnabled(z16);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i16, boolean z16) {
        ArrayList arrayList = this.f294950i;
        int size = arrayList.size();
        boolean z17 = false;
        for (int i17 = 0; i17 < size; i17++) {
            u uVar = (u) arrayList.get(i17);
            if (uVar.f294970e == i16) {
                int i18 = uVar.D;
                int i19 = (i18 & (-9)) | (z16 ? 0 : 8);
                uVar.D = i19;
                if (i18 != i19) {
                    z17 = true;
                }
            }
        }
        if (z17) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z16) {
        this.f294947f = z16;
        p(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f294950i.size();
    }

    public void t(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.A;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                g0 g0Var = (g0) weakReference.get();
                if (g0Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id6 = g0Var.getId();
                    if (id6 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id6)) != null) {
                        g0Var.h(parcelable);
                    }
                }
            }
        }
    }

    public void u(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i16 = 0; i16 < size; i16++) {
            MenuItem item = getItem(i16);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((o0) item.getSubMenu()).u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public void v(Bundle bundle) {
        Parcelable parcelableD;
        CopyOnWriteArrayList copyOnWriteArrayList = this.A;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            g0 g0Var = (g0) weakReference.get();
            if (g0Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id6 = g0Var.getId();
                if (id6 > 0 && (parcelableD = g0Var.d()) != null) {
                    sparseArray.put(id6, parcelableD);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public void w(p pVar) {
        this.f294949h = pVar;
    }

    public final void x(int i16, CharSequence charSequence, int i17, Drawable drawable, View view) {
        if (view != null) {
            this.f294959u = view;
            this.f294957s = null;
            this.f294958t = null;
        } else {
            if (i16 > 0) {
                this.f294957s = this.f294946e.getText(i16);
            } else if (charSequence != null) {
                this.f294957s = charSequence;
            }
            if (i17 > 0) {
                Object obj = u3.j.f369215a;
                this.f294958t = u3.e.b(this.f294945d, i17);
            } else if (drawable != null) {
                this.f294958t = drawable;
            }
            this.f294959u = null;
        }
        p(false);
    }

    public void y() {
        this.f294960v = false;
        if (this.f294961w) {
            this.f294961w = false;
            p(this.f294962x);
        }
    }

    public void z() {
        if (this.f294960v) {
            return;
        }
        this.f294960v = true;
        this.f294961w = false;
        this.f294962x = false;
    }

    @Override // android.view.Menu
    public MenuItem add(int i16) {
        return a(0, 0, 0, this.f294946e.getString(i16));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16) {
        return addSubMenu(0, 0, 0, this.f294946e.getString(i16));
    }

    @Override // android.view.Menu
    public MenuItem add(int i16, int i17, int i18, CharSequence charSequence) {
        return a(i16, i17, i18, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16, int i17, int i18, CharSequence charSequence) {
        u uVar = (u) a(i16, i17, i18, charSequence);
        o0 o0Var = new o0(this.f294945d, this, uVar);
        uVar.f294983u = o0Var;
        o0Var.setHeaderTitle(uVar.f294973h);
        return o0Var;
    }

    @Override // android.view.Menu
    public MenuItem add(int i16, int i17, int i18, int i19) {
        return a(i16, i17, i18, this.f294946e.getString(i19));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i16, int i17, int i18, int i19) {
        return addSubMenu(i16, i17, i18, this.f294946e.getString(i19));
    }
}
