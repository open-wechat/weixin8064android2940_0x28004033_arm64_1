package k0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import g4.c0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import l0.u;
import l0.z;

/* loaded from: classes12.dex */
public class i {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ j E;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f285282a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f285289h;

    /* renamed from: i, reason: collision with root package name */
    public int f285290i;

    /* renamed from: j, reason: collision with root package name */
    public int f285291j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f285292k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f285293l;

    /* renamed from: m, reason: collision with root package name */
    public int f285294m;

    /* renamed from: n, reason: collision with root package name */
    public char f285295n;

    /* renamed from: o, reason: collision with root package name */
    public int f285296o;

    /* renamed from: p, reason: collision with root package name */
    public char f285297p;

    /* renamed from: q, reason: collision with root package name */
    public int f285298q;

    /* renamed from: r, reason: collision with root package name */
    public int f285299r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f285300s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f285301t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f285302u;

    /* renamed from: v, reason: collision with root package name */
    public int f285303v;

    /* renamed from: w, reason: collision with root package name */
    public int f285304w;

    /* renamed from: x, reason: collision with root package name */
    public String f285305x;

    /* renamed from: y, reason: collision with root package name */
    public String f285306y;

    /* renamed from: z, reason: collision with root package name */
    public g4.f f285307z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;

    /* renamed from: b, reason: collision with root package name */
    public int f285283b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f285284c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f285285d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f285286e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f285287f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f285288g = true;

    public i(j jVar, Menu menu) {
        this.E = jVar;
        this.f285282a = menu;
    }

    public final void a(MenuItem menuItem) {
        Object objNewInstance;
        boolean z16 = false;
        menuItem.setChecked(this.f285300s).setVisible(this.f285301t).setEnabled(this.f285302u).setCheckable(this.f285299r >= 1).setTitleCondensed(this.f285293l).setIcon(this.f285294m);
        int i16 = this.f285303v;
        if (i16 >= 0) {
            menuItem.setShowAsAction(i16);
        }
        String str = this.f285306y;
        j jVar = this.E;
        if (str != null) {
            if (jVar.f285312c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (jVar.f285313d == null) {
                jVar.f285313d = jVar.a(jVar.f285312c);
            }
            menuItem.setOnMenuItemClickListener(new h(jVar.f285313d, this.f285306y));
        }
        boolean z17 = menuItem instanceof u;
        if (z17) {
        }
        if (this.f285299r >= 2) {
            if (z17) {
                ((u) menuItem).f(true);
            } else if (menuItem instanceof z) {
                z zVar = (z) menuItem;
                try {
                    Method method = zVar.f294994g;
                    Object obj = zVar.f294880d;
                    if (method == null) {
                        zVar.f294994g = ((z3.b) obj).getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    zVar.f294994g.invoke(obj, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str2 = this.f285305x;
        if (str2 != null) {
            Class<?>[] clsArr = j.f285308e;
            Object[] objArr = jVar.f285310a;
            try {
                Constructor<?> constructor = jVar.f285312c.getClassLoader().loadClass(str2).getConstructor(clsArr);
                constructor.setAccessible(true);
                objNewInstance = constructor.newInstance(objArr);
            } catch (Exception unused2) {
                objNewInstance = null;
            }
            menuItem.setActionView((View) objNewInstance);
            z16 = true;
        }
        int i17 = this.f285304w;
        if (i17 > 0 && !z16) {
            menuItem.setActionView(i17);
        }
        g4.f fVar = this.f285307z;
        if (fVar != null && (menuItem instanceof z3.b)) {
            ((z3.b) menuItem).a(fVar);
        }
        CharSequence charSequence = this.A;
        boolean z18 = menuItem instanceof z3.b;
        if (z18) {
            ((z3.b) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c0.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z18) {
            ((z3.b) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c0.m(menuItem, charSequence2);
        }
        char c16 = this.f285295n;
        int i18 = this.f285296o;
        if (z18) {
            ((z3.b) menuItem).setAlphabeticShortcut(c16, i18);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c0.g(menuItem, c16, i18);
        }
        char c17 = this.f285297p;
        int i19 = this.f285298q;
        if (z18) {
            ((z3.b) menuItem).setNumericShortcut(c17, i19);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c0.k(menuItem, c17, i19);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z18) {
                ((z3.b) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                c0.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z18) {
                ((z3.b) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                c0.i(menuItem, colorStateList);
            }
        }
    }
}
