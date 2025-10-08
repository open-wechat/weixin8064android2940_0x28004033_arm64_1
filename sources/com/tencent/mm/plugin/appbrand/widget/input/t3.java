package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.ui.ma;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class t3 extends LinearLayout implements i2, t4 {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public boolean B;

    /* renamed from: d */
    public final List f86403d;

    /* renamed from: e */
    public int f86404e;

    /* renamed from: f */
    public final Runnable f86405f;

    /* renamed from: g */
    public p3 f86406g;

    /* renamed from: h */
    public n3 f86407h;

    /* renamed from: i */
    public boolean f86408i;

    /* renamed from: m */
    public q3 f86409m;

    /* renamed from: n */
    public int f86410n;

    /* renamed from: o */
    public final com.tencent.mm.sdk.platformtools.q3 f86411o;

    /* renamed from: p */
    public fe1.o f86412p;

    /* renamed from: q */
    public View f86413q;

    /* renamed from: r */
    public View f86414r;

    /* renamed from: s */
    public ImageButton f86415s;

    /* renamed from: t */
    public boolean f86416t;

    /* renamed from: u */
    public View f86417u;

    /* renamed from: v */
    public boolean f86418v;

    /* renamed from: w */
    public EditText f86419w;

    /* renamed from: x */
    public Context f86420x;

    /* renamed from: y */
    public final w4 f86421y;

    /* renamed from: z */
    public x81.b f86422z;

    static {
        new r3(null);
    }

    public t3(Context context, x81.b bVar, boolean z16) {
        super(context);
        this.f86403d = new ArrayList();
        this.f86404e = 0;
        this.f86405f = new g3(this);
        this.f86408i = false;
        this.f86410n = 2;
        this.f86411o = new i3(this, Looper.getMainLooper());
        this.f86422z = null;
        this.A = false;
        this.B = false;
        this.f86420x = context;
        w4 w4VarA = v4.a(context);
        this.f86421y = w4VarA == null ? new ce1.a() : w4VarA;
        this.f86422z = bVar;
        B(z16);
    }

    public static t3 G(View view, Context context, x81.b bVar) {
        g1 g1VarD = g1.d(view);
        if (g1VarD == null) {
            return null;
        }
        g1.e(view);
        t3 t3VarY = y(view);
        if (t3VarY == null) {
            Context contextA = mt4.a.a(view.getContext());
            if (contextA == null) {
                contextA = s35.n.g(view.getContext());
            }
            if (contextA != null) {
                context = contextA;
            }
            t3VarY = view instanceof t3 ? (t3) view : new t3(context, bVar, false);
        }
        g1VarD.a(t3VarY, false);
        if (t3VarY.f86422z != bVar) {
            t3VarY.f86422z = bVar;
        }
        return t3VarY;
    }

    public void setPanelHeightImpl(int i16) {
        if (this.f86412p.n(i16)) {
            ((g3) this.f86405f).run();
        }
    }

    public static void w(t3 t3Var) {
        t3Var.f86412p.onResume();
        if (ma.k(t3Var)) {
            t3Var.K(8);
            t3Var.J();
        } else {
            if (t3Var.isShown()) {
                View view = t3Var.f86413q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$PanImpl", "show", "(Lcom/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$PanImpl", "show", "(Lcom/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (t3Var.f86416t) {
                t3Var.f86412p.o();
            } else {
                t3Var.f86412p.s(true);
            }
        }
        ImageButton imageButton = t3Var.f86415s;
        if (imageButton != null) {
            imageButton.setSelected(true);
        }
        t3Var.f86411o.obtainMessage(1, new l3(t3Var, 1, t3Var.f86408i)).sendToTarget();
    }

    public static t3 y(View view) {
        return (t3) view.getRootView().findViewById(R.id.y9);
    }

    public final void A() {
        this.f86412p.onPause();
        if (isShown()) {
            View view = this.f86413q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$PanImpl", "hide", "(Lcom/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$PanImpl", "hide", "(Lcom/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f86412p.s(!this.f86416t);
        ImageButton imageButton = this.f86415s;
        if (imageButton != null) {
            imageButton.setSelected(false);
        }
        this.f86411o.obtainMessage(1, new l3(this, 0, this.f86408i)).sendToTarget();
    }

    public final void B(boolean z16) {
        ViewGroup viewGroup;
        super.setId(u());
        setOrientation(1);
        if (this.A) {
            this.f86414r = this.f86422z;
        } else {
            this.f86414r = x();
        }
        View view = this.f86414r;
        if (view != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSoftKeyboardPanel", "toolbar is already existed in a layout,the class of the parent is %s  the id is : %d", viewGroup.getClass().toString(), Integer.valueOf(viewGroup.getId()));
            viewGroup.removeView(this.f86414r);
        }
        addView(this.f86414r);
        this.B = false;
        fe1.c cVar = ((fe1.n) bv4.n0.c(fe1.n.class)) == null ? null : new fe1.c(this.f86420x, z16);
        this.f86412p = cVar;
        if (cVar == null) {
            this.f86412p = new fe1.m(this.f86420x);
        }
        int iC = k2.c(getContext());
        if (ma.k(this)) {
            K(8);
        } else if (this.f86413q != null && iC > 0) {
            setPanelHeightImpl(iC);
        }
        View panelView = this.f86412p.getPanelView();
        this.f86413q = panelView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(panelView, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        panelView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(panelView, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f86413q.setBackgroundColor(0);
        addView(this.f86413q);
        L();
    }

    public void C() {
    }

    public void D() {
        setCanSmileyInput(this.f86416t);
        setShowDoneButton(this.f86418v);
        L();
    }

    public void E() {
        G(this, null, this.f86422z);
    }

    public void F(View view) {
        ViewGroup viewGroup;
        if (view == null || (viewGroup = (ViewGroup) view.getParent()) == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public final ImageButton H(View view) {
        ImageButton imageButton;
        if (view == null || (imageButton = (ImageButton) view.findViewById(R.id.n15)) == null) {
            return null;
        }
        imageButton.setSelected(false);
        imageButton.setOnClickListener(new k3(this));
        return imageButton;
    }

    public void I() {
        if (this.f86419w != null) {
            J();
        }
        D();
        if (isShown()) {
            return;
        }
        K(0);
    }

    public final void J() {
        A();
        EditText editText = this.f86419w;
        if (editText == null) {
            this.f86421y.showVKB();
            return;
        }
        InputMethodManager inputMethodManagerB = l5.b(editText);
        if (inputMethodManagerB.showSoftInput(this.f86419w, 1)) {
            return;
        }
        inputMethodManagerB.showSoftInput(this.f86419w, 2);
    }

    public void K(int i16) {
        if (i16 == 0 && ma.k(this)) {
            i16 = 8;
        }
        if (getVisibility() == i16) {
            return;
        }
        super.setVisibility(i16);
        if (i16 != 0) {
            g1 g1VarD = g1.d(this);
            if (g1VarD == null || g1VarD.getOnLayoutListener() == null) {
                return;
            }
            ((k2) g1VarD.getOnLayoutListener()).f86263h = null;
            return;
        }
        E();
        g1 g1VarD2 = g1.d(this);
        if (g1VarD2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandSoftKeyboardPanel", "registerSystemSoftKeyboardHeightListener get null rootLayout", null);
        } else {
            ((k2) g1VarD2.getOnLayoutListener()).f86263h = this;
        }
    }

    public void L() {
        KeyEvent.Callback callback = this.f86414r;
        if (callback != null && (callback instanceof m3)) {
            m3 m3Var = (m3) callback;
            boolean z16 = true;
            if (!((!this.f86416t) & (!this.f86418v)) && !ma.k(this)) {
                z16 = false;
            }
            m3Var.a(z16);
        }
    }

    public void M() {
        View view;
        View view2 = this.f86414r;
        if (view2 == null) {
            return;
        }
        if (this.B) {
            F(view2);
            if (this.A) {
                this.f86414r = this.f86422z;
            } else {
                this.f86414r = x();
            }
            F(this.f86414r);
            addView(this.f86414r, 0);
            this.B = false;
        }
        if (this.A && (view = this.f86414r) != this.f86422z) {
            F(view);
            x81.b bVar = this.f86422z;
            this.f86414r = bVar;
            F(bVar);
            addView(this.f86414r, 0);
        }
        if (!this.A || this.f86414r.getParent() == this) {
            return;
        }
        F(this.f86414r);
        addView(this.f86414r, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSoftKeyboardPanel", "onKeyboardStateChanged, kbShown = %b", Boolean.valueOf(z16));
        if (z16) {
            K(0);
            A();
        } else if (isShown()) {
            f3 f3Var = new f3(this);
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f86411o;
            if (q3Var.hasMessages(1)) {
                q3Var.post(f3Var);
            } else {
                f3Var.run();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        if (ma.k(this)) {
            K(8);
        } else {
            if (this.f86413q == null || i16 <= 0) {
                return;
            }
            setPanelHeightImpl(i16);
        }
    }

    public boolean f(EditText editText) {
        if (editText != this.f86419w) {
            return false;
        }
        this.f86419w = null;
        return true;
    }

    public EditText getAttachedEditText() {
        return this.f86419w;
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        View view;
        x81.b bVar;
        if (getVisibility() != 0 || ((view = this.f86414r) != null && (view.getVisibility() != 0 || (this.f86414r.getMeasuredWidth() == 0 && this.f86414r.getMeasuredHeight() == 0)))) {
            return 0;
        }
        if (!this.A || (bVar = this.f86422z) == null) {
            return is4.a.b(getContext(), 48);
        }
        ba customViewContainer = bVar.getCustomViewContainer();
        if (customViewContainer != null) {
            ViewGroup viewGroup = customViewContainer.f81391a;
            if ((viewGroup instanceof ViewGroup) && viewGroup.getChildCount() > 0 && viewGroup.getChildAt(0).getLayoutParams() != null) {
                return Math.max(viewGroup.getChildAt(0).getLayoutParams().height, 0);
            }
        }
        return 0;
    }

    public void k(o3 o3Var) {
        List list = this.f86403d;
        if (((ArrayList) list).contains(o3Var)) {
            return;
        }
        ((ArrayList) list).add(o3Var);
    }

    public void m(o3 o3Var) {
        ((ArrayList) this.f86403d).remove(o3Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        E();
        g1 g1VarD = g1.d(this);
        if (g1VarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandSoftKeyboardPanel", "registerSystemSoftKeyboardHeightListener get null rootLayout", null);
        } else {
            ((k2) g1VarD.getOnLayoutListener()).f86263h = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        K(8);
        if (this.f86420x != null) {
            EditText editText = this.f86419w;
            w4 w4Var = this.f86421y;
            if (editText != null) {
                w4Var.hideVKB(editText);
            } else {
                w4Var.hideVKB();
            }
        }
        this.f86412p.onDestroy();
        ImageButton imageButton = this.f86415s;
        if (imageButton != null) {
            imageButton.setOnClickListener(null);
        }
        this.f86406g = null;
        removeAllViews();
        this.f86420x = null;
        ((ArrayList) this.f86403d).clear();
        g1 g1VarD = g1.d(this);
        if (g1VarD == null || g1VarD.getOnLayoutListener() == null) {
            return;
        }
        ((k2) g1VarD.getOnLayoutListener()).f86263h = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int measuredHeight = getMeasuredHeight();
        int i26 = this.f86404e;
        if (measuredHeight != i26) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSoftKeyboardPanel", "update panel height from %d to %d", Integer.valueOf(i26), Integer.valueOf(measuredHeight));
            this.f86404e = measuredHeight;
            Iterator it = ((ArrayList) this.f86403d).iterator();
            while (it.hasNext()) {
                o3 o3Var = (o3) it.next();
                if (o3Var != null && o3Var.b() == this.f86419w) {
                    o3Var.a(this.f86404e);
                }
            }
        }
        getMeasuredHeight();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        return this.f86412p.q();
    }

    public void setCanSmileyInput(boolean z16) {
        boolean z17 = z16 && this.f86412p.l();
        this.B = (this.f86416t != z17) | this.B;
        this.f86416t = z17;
        M();
        ImageButton imageButton = this.f86415s;
        if (imageButton != null) {
            imageButton.setVisibility(this.f86416t ? 0 : 8);
        }
        L();
    }

    public void setComponentView(boolean z16) {
        if (this.A != z16) {
            this.A = z16;
            this.B = true;
        }
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    public void setOnDoneListener(n3 n3Var) {
        this.f86407h = n3Var;
    }

    public void setOnSmileyChosenListener(p3 p3Var) {
        boolean z16 = p3Var != this.f86406g;
        this.f86406g = p3Var;
        if (z16) {
            this.f86412p.setOnTextOperationListener(new h3(this));
        }
    }

    public void setOnVisibilityChangedListener(q3 q3Var) {
        this.f86409m = q3Var;
    }

    public void setShowDoneButton(boolean z16) {
        M();
        this.f86418v = z16;
        View view = this.f86417u;
        if (view != null) {
            int i16 = z16 ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel", "setShowDoneButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel", "setShowDoneButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        L();
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        n3 n3Var;
        if (i16 != 8) {
            if (i16 == 0) {
                I();
                return;
            } else {
                K(i16);
                return;
            }
        }
        if (getVisibility() != i16 && !this.f86408i && (n3Var = this.f86407h) != null) {
            this.f86408i = true;
            n3Var.a(false);
            this.f86408i = false;
        }
        z();
    }

    public int u() {
        return R.id.y9;
    }

    public View x() {
        s3 s3Var = new s3(getContext());
        ImageButton imageButtonH = H(s3Var);
        this.f86415s = imageButtonH;
        if (imageButtonH != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, com.tencent.mm.sdk.platformtools.a3.f181964e.getDrawable(R.drawable.cge));
            stateListDrawable.addState(new int[0], com.tencent.mm.sdk.platformtools.a3.f181964e.getDrawable(R.drawable.cgd));
            this.f86415s.setImageDrawable(stateListDrawable);
        }
        View viewFindViewById = s3Var.findViewById(R.id.n14);
        this.f86417u = viewFindViewById;
        viewFindViewById.setOnClickListener(new j3(this));
        return s3Var;
    }

    public void z() {
        if (isShown()) {
            K(8);
            if (this.f86419w != null && !this.f86421y.hideVKBHavingResult()) {
                try {
                    l5.b(this).hideSoftInputFromWindow(getWindowToken(), 0);
                } catch (Exception unused) {
                }
            }
            A();
            C();
        }
    }
}
