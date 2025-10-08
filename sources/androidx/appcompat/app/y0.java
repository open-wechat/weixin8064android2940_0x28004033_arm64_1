package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.u2;
import androidx.appcompat.widget.z2;
import g4.a1;
import g4.b1;
import g4.b2;
import g4.d1;
import g4.e2;
import g4.g2;
import g4.o1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class y0 extends b implements androidx.appcompat.widget.h {
    public static final Interpolator A = new AccelerateInterpolator();
    public static final Interpolator B = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    public Context f5090a;

    /* renamed from: b, reason: collision with root package name */
    public Context f5091b;

    /* renamed from: c, reason: collision with root package name */
    public final Activity f5092c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarOverlayLayout f5093d;

    /* renamed from: e, reason: collision with root package name */
    public ActionBarContainer f5094e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.appcompat.widget.x0 f5095f;

    /* renamed from: g, reason: collision with root package name */
    public ActionBarContextView f5096g;

    /* renamed from: h, reason: collision with root package name */
    public final View f5097h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f5098i;

    /* renamed from: j, reason: collision with root package name */
    public x0 f5099j;

    /* renamed from: k, reason: collision with root package name */
    public k0.b f5100k;

    /* renamed from: l, reason: collision with root package name */
    public k0.a f5101l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5102m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f5103n;

    /* renamed from: o, reason: collision with root package name */
    public int f5104o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5105p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5106q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5107r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5108s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5109t;

    /* renamed from: u, reason: collision with root package name */
    public k0.l f5110u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f5111v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5112w;

    /* renamed from: x, reason: collision with root package name */
    public final e2 f5113x;

    /* renamed from: y, reason: collision with root package name */
    public final e2 f5114y;

    /* renamed from: z, reason: collision with root package name */
    public final g2 f5115z;

    public y0(Activity activity, boolean z16) {
        new ArrayList();
        this.f5103n = new ArrayList();
        this.f5104o = 0;
        this.f5105p = true;
        this.f5109t = true;
        this.f5113x = new u0(this);
        this.f5114y = new v0(this);
        this.f5115z = new w0(this);
        this.f5092c = activity;
        View decorView = activity.getWindow().getDecorView();
        O(decorView);
        if (z16) {
            return;
        }
        this.f5097h = decorView.findViewById(R.id.content);
    }

    @Override // androidx.appcompat.app.b
    public void A(boolean z16) {
        if (this.f5098i) {
            return;
        }
        B(z16);
    }

    @Override // androidx.appcompat.app.b
    public void B(boolean z16) {
        P(z16 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.b
    public void C(int i16) {
        if ((i16 & 4) != 0) {
            this.f5098i = true;
        }
        ((z2) this.f5095f).d(i16);
    }

    @Override // androidx.appcompat.app.b
    public void D(boolean z16) {
        P(z16 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.b
    public void E(boolean z16) {
        P(z16 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.b
    public void F(boolean z16) {
        P(z16 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.b
    public void G(float f16) {
        ActionBarContainer actionBarContainer = this.f5094e;
        WeakHashMap weakHashMap = o1.f235921a;
        d1.s(actionBarContainer, f16);
    }

    @Override // androidx.appcompat.app.b
    public void H(int i16) {
        ((z2) this.f5095f).e(i16);
    }

    @Override // androidx.appcompat.app.b
    public void I(Drawable drawable) {
        z2 z2Var = (z2) this.f5095f;
        z2Var.f5611f = drawable;
        z2Var.h();
    }

    @Override // androidx.appcompat.app.b
    public void J(boolean z16) {
        k0.l lVar;
        this.f5111v = z16;
        if (z16 || (lVar = this.f5110u) == null) {
            return;
        }
        lVar.a();
    }

    @Override // androidx.appcompat.app.b
    public void K(CharSequence charSequence) {
        z2 z2Var = (z2) this.f5095f;
        if (z2Var.f5613h) {
            return;
        }
        z2Var.f5614i = charSequence;
        if ((z2Var.f5607b & 8) != 0) {
            z2Var.f5606a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.app.b
    public void L() {
        if (this.f5106q) {
            this.f5106q = false;
            R(false);
        }
    }

    @Override // androidx.appcompat.app.b
    public k0.b M(k0.a aVar) {
        x0 x0Var = this.f5099j;
        if (x0Var != null) {
            x0Var.a();
        }
        this.f5093d.setHideOnContentScrollEnabled(false);
        ActionBarContextView actionBarContextView = this.f5096g;
        actionBarContextView.removeAllViews();
        actionBarContextView.f5160r = null;
        actionBarContextView.f5372f = null;
        x0 x0Var2 = new x0(this, this.f5096g.getContext(), aVar);
        l0.r rVar = x0Var2.f5084g;
        rVar.z();
        try {
            if (!x0Var2.f5085h.b(x0Var2, rVar)) {
                return null;
            }
            this.f5099j = x0Var2;
            x0Var2.i();
            this.f5096g.f(x0Var2);
            N(true);
            this.f5096g.sendAccessibilityEvent(32);
            return x0Var2;
        } finally {
            rVar.y();
        }
    }

    public void N(boolean z16) {
        b2 b2VarG;
        b2 b2VarE;
        if (z16) {
            if (!this.f5108s) {
                this.f5108s = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f5093d;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                R(false);
            }
        } else if (this.f5108s) {
            this.f5108s = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f5093d;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            R(false);
        }
        ActionBarContainer actionBarContainer = this.f5094e;
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.c(actionBarContainer)) {
            if (z16) {
                ((z2) this.f5095f).f5606a.setVisibility(4);
                this.f5096g.setVisibility(0);
                return;
            } else {
                ((z2) this.f5095f).f5606a.setVisibility(0);
                this.f5096g.setVisibility(8);
                return;
            }
        }
        if (z16) {
            b2VarE = ((z2) this.f5095f).g(4, 100L);
            b2VarG = this.f5096g.e(0, 200L);
        } else {
            b2VarG = ((z2) this.f5095f).g(0, 200L);
            b2VarE = this.f5096g.e(8, 100L);
        }
        k0.l lVar = new k0.l();
        lVar.c(b2VarE, b2VarG);
        lVar.d();
    }

    public final void O(View view) {
        androidx.appcompat.widget.x0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.tencent.mm.R.id.crd);
        this.f5093d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.tencent.mm.R.id.f39173ef);
        if (callbackFindViewById instanceof androidx.appcompat.widget.x0) {
            wrapper = (androidx.appcompat.widget.x0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f5095f = wrapper;
        this.f5096g = (ActionBarContextView) view.findViewById(com.tencent.mm.R.id.f39200f3);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.tencent.mm.R.id.f39176ei);
        this.f5094e = actionBarContainer;
        androidx.appcompat.widget.x0 x0Var = this.f5095f;
        if (x0Var == null || this.f5096g == null || actionBarContainer == null) {
            throw new IllegalStateException(y0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context contextA = ((z2) x0Var).a();
        this.f5090a = contextA;
        if ((((z2) this.f5095f).f5607b & 4) != 0) {
            this.f5098i = true;
        }
        if (contextA.getApplicationInfo().targetSdkVersion < 14) {
        }
        this.f5095f.getClass();
        Q(contextA.getResources().getBoolean(com.tencent.mm.R.bool.f35324a));
        TypedArray typedArrayObtainStyledAttributes = this.f5090a.obtainStyledAttributes(null, g0.a.f234455a, com.tencent.mm.R.attr.f34907o, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f5093d;
            if (!actionBarOverlayLayout2.f5175n) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f5112w = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            G(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void P(int i16, int i17) {
        androidx.appcompat.widget.x0 x0Var = this.f5095f;
        int i18 = ((z2) x0Var).f5607b;
        if ((i17 & 4) != 0) {
            this.f5098i = true;
        }
        ((z2) x0Var).d((i16 & i17) | ((~i17) & i18));
    }

    public final void Q(boolean z16) {
        if (z16) {
            this.f5094e.setTabContainer(null);
            z2 z2Var = (z2) this.f5095f;
            View view = z2Var.f5608c;
            if (view != null) {
                ViewParent parent = view.getParent();
                Toolbar toolbar = z2Var.f5606a;
                if (parent == toolbar) {
                    toolbar.removeView(z2Var.f5608c);
                }
            }
            z2Var.f5608c = null;
        } else {
            z2 z2Var2 = (z2) this.f5095f;
            View view2 = z2Var2.f5608c;
            if (view2 != null) {
                ViewParent parent2 = view2.getParent();
                Toolbar toolbar2 = z2Var2.f5606a;
                if (parent2 == toolbar2) {
                    toolbar2.removeView(z2Var2.f5608c);
                }
            }
            z2Var2.f5608c = null;
            this.f5094e.setTabContainer(null);
        }
        this.f5095f.getClass();
        ((z2) this.f5095f).f5606a.setCollapsible(false);
        this.f5093d.setHasNonEmbeddedTabs(false);
    }

    public final void R(boolean z16) {
        boolean z17 = this.f5108s || !(this.f5106q || this.f5107r);
        g2 g2Var = this.f5115z;
        View view = this.f5097h;
        if (!z17) {
            if (this.f5109t) {
                this.f5109t = false;
                k0.l lVar = this.f5110u;
                if (lVar != null) {
                    lVar.a();
                }
                int i16 = this.f5104o;
                e2 e2Var = this.f5113x;
                if (i16 != 0 || (!this.f5111v && !z16)) {
                    ((u0) e2Var).b(null);
                    return;
                }
                this.f5094e.setAlpha(1.0f);
                this.f5094e.setTransitioning(true);
                k0.l lVar2 = new k0.l();
                float f16 = -this.f5094e.getHeight();
                if (z16) {
                    this.f5094e.getLocationInWindow(new int[]{0, 0});
                    f16 -= r12[1];
                }
                b2 b2VarA = o1.a(this.f5094e);
                b2VarA.g(f16);
                b2VarA.e(g2Var);
                lVar2.b(b2VarA);
                if (this.f5105p && view != null) {
                    b2 b2VarA2 = o1.a(view);
                    b2VarA2.g(f16);
                    lVar2.b(b2VarA2);
                }
                Interpolator interpolator = A;
                boolean z18 = lVar2.f285321e;
                if (!z18) {
                    lVar2.f285319c = interpolator;
                }
                if (!z18) {
                    lVar2.f285318b = 250L;
                }
                if (!z18) {
                    lVar2.f285320d = e2Var;
                }
                this.f5110u = lVar2;
                lVar2.d();
                return;
            }
            return;
        }
        if (this.f5109t) {
            return;
        }
        this.f5109t = true;
        k0.l lVar3 = this.f5110u;
        if (lVar3 != null) {
            lVar3.a();
        }
        this.f5094e.setVisibility(0);
        int i17 = this.f5104o;
        e2 e2Var2 = this.f5114y;
        if (i17 == 0 && (this.f5111v || z16)) {
            this.f5094e.setTranslationY(0.0f);
            float f17 = -this.f5094e.getHeight();
            if (z16) {
                this.f5094e.getLocationInWindow(new int[]{0, 0});
                f17 -= r12[1];
            }
            this.f5094e.setTranslationY(f17);
            k0.l lVar4 = new k0.l();
            b2 b2VarA3 = o1.a(this.f5094e);
            b2VarA3.g(0.0f);
            b2VarA3.e(g2Var);
            lVar4.b(b2VarA3);
            if (this.f5105p && view != null) {
                view.setTranslationY(f17);
                b2 b2VarA4 = o1.a(view);
                b2VarA4.g(0.0f);
                lVar4.b(b2VarA4);
            }
            Interpolator interpolator2 = B;
            boolean z19 = lVar4.f285321e;
            if (!z19) {
                lVar4.f285319c = interpolator2;
            }
            if (!z19) {
                lVar4.f285318b = 250L;
            }
            if (!z19) {
                lVar4.f285320d = e2Var2;
            }
            this.f5110u = lVar4;
            lVar4.d();
        } else {
            this.f5094e.setAlpha(1.0f);
            this.f5094e.setTranslationY(0.0f);
            if (this.f5105p && view != null) {
                view.setTranslationY(0.0f);
            }
            ((v0) e2Var2).b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5093d;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            b1.c(actionBarOverlayLayout);
        }
    }

    @Override // androidx.appcompat.widget.h
    public void a() {
        if (this.f5107r) {
            this.f5107r = false;
            R(true);
        }
    }

    @Override // androidx.appcompat.widget.h
    public void b() {
    }

    @Override // androidx.appcompat.widget.h
    public void c() {
        if (this.f5107r) {
            return;
        }
        this.f5107r = true;
        R(true);
    }

    @Override // androidx.appcompat.widget.h
    public void d() {
        k0.l lVar = this.f5110u;
        if (lVar != null) {
            lVar.a();
            this.f5110u = null;
        }
    }

    @Override // androidx.appcompat.widget.h
    public void e(int i16) {
        this.f5104o = i16;
    }

    @Override // androidx.appcompat.widget.h
    public void f(boolean z16) {
        this.f5105p = z16;
    }

    @Override // androidx.appcompat.app.b
    public boolean h() {
        androidx.appcompat.widget.x0 x0Var = this.f5095f;
        if (x0Var != null) {
            u2 u2Var = ((z2) x0Var).f5606a.R;
            if ((u2Var == null || u2Var.f5588e == null) ? false : true) {
                u2 u2Var2 = ((z2) x0Var).f5606a.R;
                l0.u uVar = u2Var2 == null ? null : u2Var2.f5588e;
                if (uVar != null) {
                    uVar.collapseActionView();
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.b
    public void i(boolean z16) {
        if (z16 == this.f5102m) {
            return;
        }
        this.f5102m = z16;
        ArrayList arrayList = this.f5103n;
        if (arrayList.size() <= 0) {
            return;
        }
        s.e.a(arrayList.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.b
    public View j() {
        return ((z2) this.f5095f).f5609d;
    }

    @Override // androidx.appcompat.app.b
    public int k() {
        return ((z2) this.f5095f).f5607b;
    }

    @Override // androidx.appcompat.app.b
    public int l() {
        return this.f5094e.getHeight();
    }

    @Override // androidx.appcompat.app.b
    public Context m() {
        if (this.f5091b == null) {
            TypedValue typedValue = new TypedValue();
            this.f5090a.getTheme().resolveAttribute(com.tencent.mm.R.attr.f34912t, typedValue, true);
            int i16 = typedValue.resourceId;
            if (i16 != 0) {
                this.f5091b = new ContextThemeWrapper(this.f5090a, i16);
            } else {
                this.f5091b = this.f5090a;
            }
        }
        return this.f5091b;
    }

    @Override // androidx.appcompat.app.b
    public CharSequence n() {
        return ((z2) this.f5095f).f5606a.getTitle();
    }

    @Override // androidx.appcompat.app.b
    public void o() {
        if (this.f5106q) {
            return;
        }
        this.f5106q = true;
        R(false);
    }

    @Override // androidx.appcompat.app.b
    public boolean q() {
        int iL = l();
        return this.f5109t && (iL == 0 || this.f5093d.getActionBarHideOffset() < iL);
    }

    @Override // androidx.appcompat.app.b
    public void r(Configuration configuration) {
        Q(this.f5090a.getResources().getBoolean(com.tencent.mm.R.bool.f35324a));
    }

    @Override // androidx.appcompat.app.b
    public boolean t(int i16, KeyEvent keyEvent) {
        l0.r rVar;
        x0 x0Var = this.f5099j;
        if (x0Var == null || (rVar = x0Var.f5084g) == null) {
            return false;
        }
        rVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return rVar.performShortcut(i16, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.b
    public void w(Drawable drawable) {
        this.f5094e.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.b
    public void x(int i16) {
        y(LayoutInflater.from(m()).inflate(i16, (ViewGroup) ((z2) this.f5095f).f5606a, false));
    }

    @Override // androidx.appcompat.app.b
    public void y(View view) {
        ((z2) this.f5095f).c(view);
    }

    @Override // androidx.appcompat.app.b
    public void z(View view, ActionBar$LayoutParams actionBar$LayoutParams) {
        view.setLayoutParams(actionBar$LayoutParams);
        ((z2) this.f5095f).c(view);
    }

    public y0(Dialog dialog) {
        new ArrayList();
        this.f5103n = new ArrayList();
        this.f5104o = 0;
        this.f5105p = true;
        this.f5109t = true;
        this.f5113x = new u0(this);
        this.f5114y = new v0(this);
        this.f5115z = new w0(this);
        O(dialog.getWindow().getDecorView());
    }
}
