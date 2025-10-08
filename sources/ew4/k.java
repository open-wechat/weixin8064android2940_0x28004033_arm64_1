package ew4;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.ActionBar$LayoutParams;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.u2;
import androidx.appcompat.widget.x0;
import androidx.appcompat.widget.z2;
import com.tencent.mm.R;
import g4.b2;
import g4.d1;
import g4.e2;
import g4.g2;
import g4.o1;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k0.l;
import l0.r;
import l0.u;

/* loaded from: classes12.dex */
public class k extends androidx.appcompat.app.b implements androidx.appcompat.widget.h {

    /* renamed from: a, reason: collision with root package name */
    public Context f224427a;

    /* renamed from: b, reason: collision with root package name */
    public Context f224428b;

    /* renamed from: c, reason: collision with root package name */
    public final Activity f224429c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f224430d;

    /* renamed from: e, reason: collision with root package name */
    public x0 f224431e;

    /* renamed from: f, reason: collision with root package name */
    public ActionBarContextView f224432f;

    /* renamed from: g, reason: collision with root package name */
    public final View f224433g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f224434h;

    /* renamed from: i, reason: collision with root package name */
    public j f224435i;

    /* renamed from: j, reason: collision with root package name */
    public k0.b f224436j;

    /* renamed from: k, reason: collision with root package name */
    public k0.a f224437k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f224438l;

    /* renamed from: p, reason: collision with root package name */
    public boolean f224442p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f224443q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f224444r;

    /* renamed from: t, reason: collision with root package name */
    public l f224446t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f224447u;

    /* renamed from: y, reason: collision with root package name */
    public static final Interpolator f224425y = new AccelerateInterpolator();

    /* renamed from: z, reason: collision with root package name */
    public static final Interpolator f224426z = new DecelerateInterpolator();
    public static final boolean A = true;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f224439m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public int f224440n = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f224441o = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f224445s = true;

    /* renamed from: v, reason: collision with root package name */
    public final e2 f224448v = new g(this);

    /* renamed from: w, reason: collision with root package name */
    public final e2 f224449w = new h(this);

    /* renamed from: x, reason: collision with root package name */
    public final g2 f224450x = new i(this);

    public k(Activity activity, ViewGroup viewGroup, View view) {
        x0 wrapper;
        this.f224429c = activity;
        Object objFindViewById = viewGroup.findViewById(R.id.f39173ef);
        if (objFindViewById instanceof x0) {
            wrapper = (x0) objFindViewById;
        } else {
            if (!(objFindViewById instanceof Toolbar)) {
                StringBuilder sb6 = new StringBuilder("Can't make a decor toolbar out of ");
                sb6.append(objFindViewById);
                throw new IllegalStateException(sb6.toString() != null ? objFindViewById.getClass().getSimpleName() : "null");
            }
            wrapper = ((Toolbar) objFindViewById).getWrapper();
        }
        this.f224431e = wrapper;
        this.f224432f = (ActionBarContextView) viewGroup.findViewById(R.id.f39200f3);
        ActionBarContainer actionBarContainer = (ActionBarContainer) viewGroup.findViewById(R.id.f39176ei);
        this.f224430d = actionBarContainer;
        x0 x0Var = this.f224431e;
        if (x0Var == null || this.f224432f == null || actionBarContainer == null) {
            throw new IllegalStateException(k.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context contextA = ((z2) x0Var).a();
        this.f224427a = contextA;
        if ((((z2) this.f224431e).f5607b & 4) != 0) {
            this.f224434h = true;
        }
        int i16 = contextA.getApplicationInfo().targetSdkVersion;
        this.f224431e.getClass();
        TypedArray typedArrayObtainStyledAttributes = this.f224427a.obtainStyledAttributes(null, g0.a.f234455a, R.attr.f34907o, 0);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            G(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f224433g = view;
    }

    @Override // androidx.appcompat.app.b
    public void A(boolean z16) {
        if (this.f224434h) {
            return;
        }
        B(z16);
    }

    @Override // androidx.appcompat.app.b
    public void B(boolean z16) {
        O(z16 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.b
    public void C(int i16) {
        if ((i16 & 4) != 0) {
            this.f224434h = true;
        }
        ((z2) this.f224431e).d(i16);
    }

    @Override // androidx.appcompat.app.b
    public void D(boolean z16) {
        O(z16 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.b
    public void E(boolean z16) {
        O(z16 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.b
    public void F(boolean z16) {
        O(z16 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.b
    public void G(float f16) {
        ActionBarContainer actionBarContainer = this.f224430d;
        WeakHashMap weakHashMap = o1.f235921a;
        d1.s(actionBarContainer, f16);
    }

    @Override // androidx.appcompat.app.b
    public void H(int i16) {
        ((z2) this.f224431e).e(i16);
    }

    @Override // androidx.appcompat.app.b
    public void I(Drawable drawable) {
        z2 z2Var = (z2) this.f224431e;
        z2Var.f5611f = drawable;
        z2Var.h();
    }

    @Override // androidx.appcompat.app.b
    public void J(boolean z16) {
        l lVar;
        this.f224447u = z16;
        if (z16 || (lVar = this.f224446t) == null) {
            return;
        }
        lVar.a();
    }

    @Override // androidx.appcompat.app.b
    public void K(CharSequence charSequence) {
        z2 z2Var = (z2) this.f224431e;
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
        if (this.f224442p) {
            this.f224442p = false;
            P(false);
        }
    }

    @Override // androidx.appcompat.app.b
    public k0.b M(k0.a aVar) {
        j jVar = this.f224435i;
        if (jVar != null) {
            jVar.a();
        }
        ActionBarContextView actionBarContextView = this.f224432f;
        actionBarContextView.removeAllViews();
        actionBarContextView.f5160r = null;
        actionBarContextView.f5372f = null;
        j jVar2 = new j(this, this.f224432f.getContext(), aVar);
        r rVar = jVar2.f224421g;
        rVar.z();
        try {
            if (!jVar2.f224422h.b(jVar2, rVar)) {
                return null;
            }
            jVar2.i();
            this.f224432f.f(jVar2);
            N(true);
            this.f224432f.sendAccessibilityEvent(32);
            this.f224435i = jVar2;
            return jVar2;
        } finally {
            rVar.y();
        }
    }

    public void N(boolean z16) {
        b2 b2VarG;
        b2 b2VarE;
        if (z16) {
            if (!this.f224444r) {
                this.f224444r = true;
                P(false);
            }
        } else if (this.f224444r) {
            this.f224444r = false;
            P(false);
        }
        if (z16) {
            b2VarE = ((z2) this.f224431e).g(8, 100L);
            b2VarG = this.f224432f.e(0, 200L);
        } else {
            b2VarG = ((z2) this.f224431e).g(0, 200L);
            b2VarE = this.f224432f.e(8, 100L);
        }
        l lVar = new l();
        lVar.c(b2VarE, b2VarG);
        lVar.d();
    }

    public void O(int i16, int i17) {
        x0 x0Var = this.f224431e;
        int i18 = ((z2) x0Var).f5607b;
        if ((i17 & 4) != 0) {
            this.f224434h = true;
        }
        ((z2) x0Var).d((i16 & i17) | ((~i17) & i18));
    }

    public final void P(boolean z16) {
        boolean z17 = this.f224444r || !(this.f224442p || this.f224443q);
        g2 g2Var = this.f224450x;
        View view = this.f224433g;
        boolean z18 = A;
        if (!z17) {
            if (this.f224445s) {
                this.f224445s = false;
                l lVar = this.f224446t;
                if (lVar != null) {
                    lVar.a();
                }
                int i16 = this.f224440n;
                e2 e2Var = this.f224448v;
                if (i16 != 0 || !z18 || (!this.f224447u && !z16)) {
                    ((g) e2Var).b(null);
                    return;
                }
                o1.m(this.f224430d, 1.0f);
                this.f224430d.setTransitioning(true);
                l lVar2 = new l();
                float f16 = -this.f224430d.getHeight();
                if (z16) {
                    this.f224430d.getLocationInWindow(new int[]{0, 0});
                    f16 -= r13[1];
                }
                b2 b2VarA = o1.a(this.f224430d);
                b2VarA.g(f16);
                b2VarA.e(g2Var);
                lVar2.b(b2VarA);
                if (this.f224441o && view != null) {
                    b2 b2VarA2 = o1.a(view);
                    b2VarA2.g(f16);
                    lVar2.b(b2VarA2);
                }
                Interpolator interpolator = f224425y;
                boolean z19 = lVar2.f285321e;
                if (!z19) {
                    lVar2.f285319c = interpolator;
                }
                if (!z19) {
                    lVar2.f285318b = 250L;
                }
                if (!z19) {
                    lVar2.f285320d = e2Var;
                }
                this.f224446t = lVar2;
                lVar2.d();
                return;
            }
            return;
        }
        if (this.f224445s) {
            return;
        }
        this.f224445s = true;
        l lVar3 = this.f224446t;
        if (lVar3 != null) {
            lVar3.a();
        }
        this.f224430d.setVisibility(0);
        int i17 = this.f224440n;
        e2 e2Var2 = this.f224449w;
        if (i17 != 0 || !z18 || (!this.f224447u && !z16)) {
            o1.m(this.f224430d, 1.0f);
            this.f224430d.setTranslationY(0.0f);
            if (this.f224441o && view != null) {
                view.setTranslationY(0.0f);
            }
            ((h) e2Var2).b(null);
            return;
        }
        ActionBarContainer actionBarContainer = this.f224430d;
        WeakHashMap weakHashMap = o1.f235921a;
        actionBarContainer.setTranslationY(0.0f);
        float f17 = -this.f224430d.getHeight();
        if (z16) {
            this.f224430d.getLocationInWindow(new int[]{0, 0});
            f17 -= r13[1];
        }
        this.f224430d.setTranslationY(f17);
        l lVar4 = new l();
        b2 b2VarA3 = o1.a(this.f224430d);
        b2VarA3.g(0.0f);
        b2VarA3.e(g2Var);
        lVar4.b(b2VarA3);
        if (this.f224441o && view != null) {
            view.setTranslationY(f17);
            b2 b2VarA4 = o1.a(view);
            b2VarA4.g(0.0f);
            lVar4.b(b2VarA4);
        }
        Interpolator interpolator2 = f224426z;
        boolean z26 = lVar4.f285321e;
        if (!z26) {
            lVar4.f285319c = interpolator2;
        }
        if (!z26) {
            lVar4.f285318b = 250L;
        }
        if (!z26) {
            lVar4.f285320d = e2Var2;
        }
        this.f224446t = lVar4;
        lVar4.d();
    }

    @Override // androidx.appcompat.widget.h
    public void a() {
        if (this.f224443q) {
            this.f224443q = false;
            P(true);
        }
    }

    @Override // androidx.appcompat.widget.h
    public void b() {
    }

    @Override // androidx.appcompat.widget.h
    public void c() {
        if (this.f224443q) {
            return;
        }
        this.f224443q = true;
        P(true);
    }

    @Override // androidx.appcompat.widget.h
    public void d() {
        l lVar = this.f224446t;
        if (lVar != null) {
            lVar.a();
            this.f224446t = null;
        }
    }

    @Override // androidx.appcompat.widget.h
    public void e(int i16) {
        this.f224440n = i16;
    }

    @Override // androidx.appcompat.widget.h
    public void f(boolean z16) {
        this.f224441o = z16;
    }

    @Override // androidx.appcompat.app.b
    public boolean h() {
        x0 x0Var = this.f224431e;
        if (x0Var != null) {
            u2 u2Var = ((z2) x0Var).f5606a.R;
            if ((u2Var == null || u2Var.f5588e == null) ? false : true) {
                u2 u2Var2 = ((z2) x0Var).f5606a.R;
                u uVar = u2Var2 == null ? null : u2Var2.f5588e;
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
        if (z16 == this.f224438l) {
            return;
        }
        this.f224438l = z16;
        ArrayList arrayList = this.f224439m;
        if (arrayList.size() <= 0) {
            return;
        }
        s.e.a(arrayList.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.b
    public View j() {
        return ((z2) this.f224431e).f5609d;
    }

    @Override // androidx.appcompat.app.b
    public int k() {
        return ((z2) this.f224431e).f5607b;
    }

    @Override // androidx.appcompat.app.b
    public int l() {
        return this.f224430d.getHeight();
    }

    @Override // androidx.appcompat.app.b
    public Context m() {
        if (this.f224428b == null) {
            TypedValue typedValue = new TypedValue();
            this.f224427a.getTheme().resolveAttribute(R.attr.f34912t, typedValue, true);
            int i16 = typedValue.resourceId;
            if (i16 != 0) {
                this.f224428b = new ContextThemeWrapper(this.f224427a, i16);
            } else {
                this.f224428b = this.f224427a;
            }
        }
        return this.f224428b;
    }

    @Override // androidx.appcompat.app.b
    public CharSequence n() {
        return ((z2) this.f224431e).f5606a.getTitle();
    }

    @Override // androidx.appcompat.app.b
    public void o() {
        if (this.f224442p) {
            return;
        }
        this.f224442p = true;
        P(false);
    }

    @Override // androidx.appcompat.app.b
    public boolean q() {
        int iL = l();
        return this.f224445s && (iL == 0 || iL > 0);
    }

    @Override // androidx.appcompat.app.b
    public void r(Configuration configuration) {
        ViewGroup.LayoutParams layoutParams = ((z2) this.f224431e).f5606a.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = eo.a.c(this.f224429c);
        }
        ((z2) this.f224431e).f5606a.setLayoutParams(layoutParams);
    }

    @Override // androidx.appcompat.app.b
    public void w(Drawable drawable) {
        this.f224430d.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.b
    public void x(int i16) {
        y(LayoutInflater.from(m()).inflate(i16, (ViewGroup) ((z2) this.f224431e).f5606a, false));
    }

    @Override // androidx.appcompat.app.b
    public void y(View view) {
        ((z2) this.f224431e).c(view);
    }

    @Override // androidx.appcompat.app.b
    public void z(View view, ActionBar$LayoutParams actionBar$LayoutParams) {
        view.setLayoutParams(actionBar$LayoutParams);
        ((z2) this.f224431e).c(view);
    }
}
