package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.b0;
import ao0.f0;
import ao0.g0;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import g4.e1;
import g4.o1;
import g4.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001*B'\b\u0007\u0012\u0006\u00108\u001a\u000207\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\b\b\u0002\u0010;\u001a\u00020\u0018\u00a2\u0006\u0004\b<\u0010=J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0001H\u0002J\b\u0010\u0007\u001a\u00020\u0001H\u0002J\b\u0010\b\u001a\u00020\u0001H\u0002J&\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\n*\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00000\u000bH\u0017J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0006\u0010\u001a\u001a\u00020\u0018J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\u0006\u0010!\u001a\u00020 J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0016J\u000e\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%J\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\tR$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00106\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105\u00a8\u0006>"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/BaseComposingPanel;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/q;", "Landroidx/lifecycle/y;", "Lyo0/e;", "getParentPanelNavigation", "getHeaderLayout", "getCenterLayout", "getFooterLayout", "", ExifInterface.GPS_DIRECTION_TRUE, "", "", "args", "Loh5/f0;", "setArguments", "Landroidx/lifecycle/o;", "getLifecycle", "Landroid/view/View;", "getPanelContainer", "Lkq0/b;", "getEntrance", "Lkq0/d;", "getPanelLevel", "", "getPanelHeight", "getNavigationBarHeight", "Landroid/graphics/drawable/Drawable;", "getPanelBackground", "Landroid/graphics/Rect;", "getRootViewMargin", "getOutsideBackground", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/p;", "getState", "Lso0/j;", "panelAnim", "setPanelAnimation", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/o;", "resultListener", "setPanelResultListener", "result", "setResult", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/a;", "d", "Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/a;", "getOnEditOperationClickListener", "()Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/a;", "setOnEditOperationClickListener", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/a;)V", "onEditOperationClickListener", "h", "Loh5/g;", "getChildPanelNavigation", "()Lyo0/e;", "childPanelNavigation", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class BaseComposingPanel extends FrameLayout implements q, androidx.lifecycle.y {

    /* renamed from: z */
    public static final /* synthetic */ int f65121z = 0;

    /* renamed from: d, reason: from kotlin metadata */
    public a onEditOperationClickListener;

    /* renamed from: e */
    public p f65123e;

    /* renamed from: f */
    public ViewGroup f65124f;

    /* renamed from: g */
    public final yo0.e[] f65125g;

    /* renamed from: h, reason: from kotlin metadata */
    public final oh5.g childPanelNavigation;

    /* renamed from: i */
    public final ArrayList f65127i;

    /* renamed from: m */
    public final ArrayList f65128m;

    /* renamed from: n */
    public final FrameLayout f65129n;

    /* renamed from: o */
    public final LinearLayout f65130o;

    /* renamed from: p */
    public final FrameLayout f65131p;

    /* renamed from: q */
    public final FrameLayout f65132q;

    /* renamed from: r */
    public final FrameLayout f65133r;

    /* renamed from: s */
    public so0.j f65134s;

    /* renamed from: t */
    public Object f65135t;

    /* renamed from: u */
    public o f65136u;

    /* renamed from: v */
    public final HashMap f65137v;

    /* renamed from: w */
    public final ArrayList f65138w;

    /* renamed from: x */
    public final HashMap f65139x;

    /* renamed from: y */
    public b0 f65140y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseComposingPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static void f(BaseComposingPanel baseComposingPanel, boolean z16, boolean z17, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeInternal");
        }
        if ((i16 & 4) != 0) {
            aVar = null;
        }
        if (baseComposingPanel.getParentPanelNavigation() == null) {
            baseComposingPanel.h(false, "ParentPanelNavigation is null, why ?");
            return;
        }
        p pVar = baseComposingPanel.f65123e;
        if (pVar == p.f65165i) {
            return;
        }
        if (z17 && pVar == p.f65167n) {
            return;
        }
        if (z17 && pVar == p.f65168o) {
            return;
        }
        p pVar2 = p.f65164h;
        baseComposingPanel.h(pVar == pVar2, "current state is " + baseComposingPanel.f65123e + " , state should is " + pVar2);
        if (baseComposingPanel.f65123e == pVar2) {
            b0 b0Var = baseComposingPanel.f65140y;
            if (b0Var == null) {
                kotlin.jvm.internal.o.o("lifecycleRegistry");
                throw null;
            }
            b0Var.f(androidx.lifecycle.m.ON_PAUSE);
            baseComposingPanel.y();
            Iterator it = baseComposingPanel.f65128m.iterator();
            while (it.hasNext()) {
                ((n) it.next()).U1(baseComposingPanel);
            }
            baseComposingPanel.f65123e = p.f65165i;
            if (z16) {
                baseComposingPanel.i(new c(aVar, baseComposingPanel, z17));
                return;
            }
            if (aVar != null) {
                aVar.invoke();
            }
            baseComposingPanel.v(z17);
        }
    }

    /* renamed from: getCenterLayout, reason: from getter */
    private final FrameLayout getF65132q() {
        return this.f65132q;
    }

    /* renamed from: getFooterLayout, reason: from getter */
    private final FrameLayout getF65133r() {
        return this.f65133r;
    }

    /* renamed from: getHeaderLayout, reason: from getter */
    private final FrameLayout getF65131p() {
        return this.f65131p;
    }

    private final yo0.e getParentPanelNavigation() {
        return (yo0.e) ph5.z.Q(this.f65125g, 0);
    }

    public static /* synthetic */ Object k(BaseComposingPanel baseComposingPanel, String str, Object obj, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getArguments");
        }
        if ((i16 & 2) != 0) {
            obj = null;
        }
        return baseComposingPanel.j(str, obj);
    }

    public final void A(boolean z16, boolean z17, kq0.e panelEntrance) {
        int iIndexOfChild;
        kotlin.jvm.internal.o.g(panelEntrance, "panelEntrance");
        if (getParentPanelNavigation() == null) {
            h(false, "parentPanelNavigation is null, why ?, is Attached ?");
            return;
        }
        if (z17) {
            w();
            return;
        }
        b0 b0Var = this.f65140y;
        kq0.d dVar = null;
        if (b0Var == null) {
            kotlin.jvm.internal.o.o("lifecycleRegistry");
            throw null;
        }
        b0Var.f(androidx.lifecycle.m.ON_START);
        z();
        Iterator it = this.f65128m.iterator();
        while (it.hasNext()) {
            ((n) it.next()).d3(this);
        }
        this.f65123e = p.f65163g;
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && (iIndexOfChild = viewGroup.indexOfChild(this)) >= 0 && iIndexOfChild + 1 < viewGroup.getChildCount()) {
            viewGroup.removeView(this);
            viewGroup.addView(this, viewGroup.getChildCount(), new ViewGroup.LayoutParams(-1, -1));
        }
        HashMap map = this.f65139x;
        map.put("KEY_ENTRANCE", panelEntrance.f293558a);
        kq0.d dVar2 = panelEntrance.f293559b;
        kotlin.jvm.internal.o.g(dVar2, "<this>");
        kq0.c cVar = kq0.d.f293553e;
        int i16 = dVar2.f293557d + 1;
        cVar.getClass();
        kq0.d[] dVarArrValues = kq0.d.values();
        int length = dVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                break;
            }
            kq0.d dVar3 = dVarArrValues[i17];
            if (dVar3.f293557d == i16) {
                dVar = dVar3;
                break;
            }
            i17++;
        }
        if (dVar == null) {
            dVar = kq0.d.f293554f;
        }
        map.put("KEY_ENTRANCE_LEVEL", dVar);
        setVisibility(0);
        if (z16) {
            i(new e(this));
        } else {
            w();
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public g0 b() {
        return new f0(false);
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        this.f65130o.clearAnimation();
    }

    public final void d(ViewGroup parent, yo0.e parentPanelNavigation) {
        p pVar;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(parentPanelNavigation, "parentPanelNavigation");
        p pVar2 = this.f65123e;
        p pVar3 = p.f65160d;
        boolean z16 = false;
        if (pVar2 != pVar3 && pVar2 != (pVar = p.f65168o)) {
            h(false, "current state is " + this.f65123e + " , state should is " + pVar3 + " or " + pVar);
            return;
        }
        if (isAttachedToWindow()) {
            h(false, "why isAttachedToWindow == true ?");
            return;
        }
        this.f65124f = parent;
        this.f65125g[0] = parentPanelNavigation;
        this.f65123e = p.f65161e;
        setVisibility(8);
        parent.addView(this, parent.getChildCount(), new ViewGroup.LayoutParams(-1, -1));
        if (getChildCount() == 0) {
            View view = this.f65129n;
            addView(view, new FrameLayout.LayoutParams(-1, -1));
            view.setBackground(getOutsideBackground());
            view.setOnTouchListener(new d(this, new Rect()));
            Rect rootViewMargin = getRootViewMargin();
            LinearLayout linearLayout = this.f65130o;
            linearLayout.setBackground(getPanelBackground());
            int panelHeight = getPanelHeight();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, panelHeight);
            layoutParams.gravity = 80;
            layoutParams.setMargins(rootViewMargin.left, rootViewMargin.top, rootViewMargin.right, rootViewMargin.bottom);
            addView(linearLayout, layoutParams);
            if (linearLayout.getHeight() != panelHeight) {
                linearLayout.getLayoutParams().height = panelHeight;
            }
            linearLayout.addView(this.f65131p, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = this.f65132q;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
            layoutParams2.weight = 1.0f;
            linearLayout.addView(frameLayout, layoutParams2);
            linearLayout.addView(this.f65133r, new FrameLayout.LayoutParams(-1, -2));
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            r(context, getF65131p());
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            c(context2, getF65132q());
            kotlin.jvm.internal.o.f(getContext(), "getContext(...)");
            FrameLayout footerContainerLayout = getF65133r();
            kotlin.jvm.internal.o.g(footerContainerLayout, "footerContainerLayout");
        }
        this.f65123e = p.f65162f;
        b0 b0Var = this.f65140y;
        if (b0Var == null) {
            kotlin.jvm.internal.o.o("lifecycleRegistry");
            throw null;
        }
        b0Var.f(androidx.lifecycle.m.ON_CREATE);
        ArrayList arrayList = this.f65138w;
        if (arrayList.size() == 0) {
            arrayList.add(Boolean.TRUE);
        } else {
            arrayList.set(0, Boolean.FALSE);
        }
        if (arrayList.size() == 1) {
            Object obj = arrayList.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            if (((Boolean) obj).booleanValue()) {
                z16 = true;
            }
        }
        ArrayList arrayList2 = this.f65128m;
        if (z16) {
            u(this);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((n) it.next()).G(this);
            }
        }
        p();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            ((n) it5.next()).V0(this);
        }
    }

    public final void e(boolean z16, boolean z17) {
        yo0.e parentPanelNavigation = getParentPanelNavigation();
        if (parentPanelNavigation != null) {
            yo0.e.a(parentPanelNavigation, this, z16, false, 4, null);
        }
    }

    public final void g() {
        p pVar;
        p pVar2;
        p pVar3;
        if (getParentPanelNavigation() == null || (pVar = this.f65123e) == (pVar2 = p.f65167n) || pVar == (pVar3 = p.f65168o) || getParent() == null) {
            return;
        }
        this.f65123e = pVar2;
        setVisibility(8);
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        this.f65123e = pVar3;
        b0 b0Var = this.f65140y;
        if (b0Var == null) {
            kotlin.jvm.internal.o.o("lifecycleRegistry");
            throw null;
        }
        b0Var.f(androidx.lifecycle.m.ON_DESTROY);
        t();
        Iterator it = this.f65128m.iterator();
        while (it.hasNext()) {
            ((n) it.next()).u(this);
        }
        l();
    }

    public final yo0.e getChildPanelNavigation() {
        return (yo0.e) ((oh5.n) this.childPanelNavigation).getValue();
    }

    public final kq0.b getEntrance() {
        Object obj = this.f65139x.get("KEY_ENTRANCE");
        kq0.b bVar = obj instanceof kq0.b ? (kq0.b) obj : null;
        return bVar == null ? kq0.b.f293544e : bVar;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        b0 b0Var = this.f65140y;
        if (b0Var != null) {
            return b0Var;
        }
        kotlin.jvm.internal.o.o("lifecycleRegistry");
        throw null;
    }

    public final int getNavigationBarHeight() {
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2VarA = e1.a(this);
        x3.d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        Objects.toString(dVarA);
        return dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(getContext());
    }

    public final a getOnEditOperationClickListener() {
        return this.onEditOperationClickListener;
    }

    public Drawable getOutsideBackground() {
        return new ColorDrawable(0);
    }

    public Drawable getPanelBackground() {
        return new ColorDrawable(js4.m.a(getContext()).getColor(R.color.ad6, null));
    }

    public final View getPanelContainer() {
        return this.f65130o;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public int getPanelHeight() {
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2VarA = e1.a(this);
        x3.d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        int iC = (dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(getContext())) - js4.m.a(getContext()).getDimensionPixelSize(R.dimen.ajd);
        if (iC < 0) {
            iC = 0;
        }
        return js4.m.a(getContext()).getDimensionPixelSize(R.dimen.ags) + iC;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public kq0.d getPanelLevel() {
        Object obj = this.f65139x.get("KEY_ENTRANCE_LEVEL");
        kq0.d dVar = obj instanceof kq0.d ? (kq0.d) obj : null;
        return dVar == null ? kq0.d.f293554f : dVar;
    }

    public Rect getRootViewMargin() {
        return new Rect(0, 0, 0, 0);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    /* renamed from: getState, reason: from getter */
    public final p getF65123e() {
        return this.f65123e;
    }

    public final void h(boolean z16, String message) {
        kotlin.jvm.internal.o.g(message, "message");
        if (z16) {
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public final void i(di5.a aVar) {
        animate().cancel();
        LinearLayout linearLayout = this.f65130o;
        linearLayout.animate().cancel();
        clearAnimation();
        p pVar = this.f65123e;
        p pVar2 = p.f65163g;
        FrameLayout frameLayout = this.f65129n;
        if (pVar == pVar2) {
            this.f65134s.b(this, linearLayout, frameLayout, new h(this), new i(aVar));
        }
        if (this.f65123e == p.f65165i) {
            this.f65134s.a(this, linearLayout, frameLayout, new f(this), new g(aVar));
        }
    }

    @Override // android.view.View
    public final boolean isShown() {
        return super.isShown() && this.f65123e == p.f65164h;
    }

    public final Object j(String key, Object obj) {
        kotlin.jvm.internal.o.g(key, "key");
        Object obj2 = this.f65137v.get(key);
        if (obj2 == null) {
            obj2 = null;
        }
        return obj2 == null ? obj : obj2;
    }

    public final void l() {
        b0 b0Var = new b0(this);
        this.f65140y = b0Var;
        b0Var.a(new androidx.lifecycle.v() { // from class: com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel$initLifecycle$1
            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
                kotlin.jvm.internal.o.g(source, "source");
                kotlin.jvm.internal.o.g(event, "event");
                if (event == androidx.lifecycle.m.ON_STOP) {
                    BaseComposingPanel baseComposingPanel = this.f65141d;
                    if (baseComposingPanel.f65124f != null) {
                        baseComposingPanel.cancelPendingInputEvents();
                    }
                }
            }
        });
        this.f65137v.clear();
        this.f65139x.clear();
        this.f65135t = null;
        this.f65136u = null;
        this.f65127i.clear();
        this.f65123e = p.f65160d;
    }

    public boolean m() {
        return true;
    }

    public boolean n(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    public boolean o() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p pVar = this.f65123e;
        if (pVar == p.f65167n || pVar == p.f65168o) {
            return;
        }
        if (pVar == p.f65164h) {
            q.a(this, false, false, 2, null);
        }
        if (this.f65123e == p.f65166m) {
            g();
        }
    }

    public void p() {
    }

    public boolean q() {
        if (((yo0.b) getChildPanelNavigation()).e(true)) {
            return true;
        }
        if (!isShown()) {
            return false;
        }
        yo0.e parentPanelNavigation = getParentPanelNavigation();
        if (parentPanelNavigation != null) {
            yo0.e.b(parentPanelNavigation, false, 1, null);
        }
        return true;
    }

    public void r(Context context, FrameLayout headerContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(headerContainerLayout, "headerContainerLayout");
        if (o()) {
            headerContainerLayout.setVisibility(0);
        } else {
            headerContainerLayout.setVisibility(8);
        }
    }

    public void s() {
    }

    public <T> void setArguments(Map<String, ? extends T> args) {
        kotlin.jvm.internal.o.g(args, "args");
        HashMap map = this.f65137v;
        map.clear();
        map.putAll(args);
    }

    public final void setOnEditOperationClickListener(a aVar) {
        this.onEditOperationClickListener = aVar;
    }

    public void setPanelAnimation(so0.j panelAnim) {
        kotlin.jvm.internal.o.g(panelAnim, "panelAnim");
        this.f65134s = panelAnim;
    }

    public final void setPanelResultListener(o resultListener) {
        kotlin.jvm.internal.o.g(resultListener, "resultListener");
        this.f65136u = resultListener;
    }

    public final void setResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f65135t = result;
    }

    public void t() {
    }

    public void u(q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
    }

    public final void v(boolean z16) {
        o oVar;
        this.f65123e = p.f65166m;
        if (isAttachedToWindow()) {
            setVisibility(8);
        }
        b0 b0Var = this.f65140y;
        if (b0Var == null) {
            kotlin.jvm.internal.o.o("lifecycleRegistry");
            throw null;
        }
        b0Var.f(androidx.lifecycle.m.ON_STOP);
        s();
        Iterator it = this.f65128m.iterator();
        while (it.hasNext()) {
            ((n) it.next()).M2(this);
        }
        Object obj = this.f65135t;
        if (obj != null && (oVar = this.f65136u) != null) {
            oVar.onResult(obj);
        }
        if (z16) {
            g();
        }
    }

    public final void w() {
        this.f65123e = p.f65164h;
        b0 b0Var = this.f65140y;
        if (b0Var == null) {
            kotlin.jvm.internal.o.o("lifecycleRegistry");
            throw null;
        }
        b0Var.f(androidx.lifecycle.m.ON_RESUME);
        x();
        Iterator it = this.f65128m.iterator();
        while (it.hasNext()) {
            ((n) it.next()).A1(this);
        }
    }

    public void x() {
    }

    public void y() {
    }

    public void z() {
    }

    public /* synthetic */ BaseComposingPanel(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseComposingPanel(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f65123e = p.f65160d;
        this.f65125g = new yo0.e[1];
        this.childPanelNavigation = oh5.h.a(b.f65143d);
        this.f65127i = new ArrayList();
        this.f65128m = new ArrayList();
        this.f65129n = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f65130o = linearLayout;
        this.f65131p = new FrameLayout(context);
        this.f65132q = new FrameLayout(context);
        this.f65133r = new FrameLayout(context);
        this.f65134s = new so0.e();
        this.f65137v = new HashMap();
        this.f65138w = new ArrayList();
        this.f65139x = new HashMap();
        l();
        linearLayout.setOrientation(1);
    }
}
