package com.tencent.mm.plugin.appbrand.widget.desktop;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import l44.a0;
import td1.k0;
import td1.m;
import td1.n;
import td1.n0;
import td1.o0;
import td1.p;
import td1.p0;
import td1.r;
import td1.u;
import td1.x;
import td1.y;

/* loaded from: classes9.dex */
public class AppBrandDesktopView extends DragRecyclerView implements p0 {
    public static final int X0 = a.b(a3.f181960a, 100);
    public final t2 A2;
    public final int X1;
    public o0 Y1;
    public y Z1;

    /* renamed from: a2, reason: collision with root package name */
    public final ArrayList f85826a2;

    /* renamed from: b2, reason: collision with root package name */
    public Context f85827b2;

    /* renamed from: c2, reason: collision with root package name */
    public x f85828c2;

    /* renamed from: d2, reason: collision with root package name */
    public boolean f85829d2;

    /* renamed from: e2, reason: collision with root package name */
    public boolean f85830e2;

    /* renamed from: f2, reason: collision with root package name */
    public ThreeDotsLoadingView f85831f2;

    /* renamed from: g2, reason: collision with root package name */
    public Toast f85832g2;

    /* renamed from: h2, reason: collision with root package name */
    public boolean f85833h2;

    /* renamed from: i2, reason: collision with root package name */
    public int f85834i2;

    /* renamed from: j2, reason: collision with root package name */
    public c2 f85835j2;

    /* renamed from: k2, reason: collision with root package name */
    public AppBrandDesktopDragView f85836k2;

    /* renamed from: l2, reason: collision with root package name */
    public int f85837l2;

    /* renamed from: m2, reason: collision with root package name */
    public int f85838m2;

    /* renamed from: n2, reason: collision with root package name */
    public int f85839n2;

    /* renamed from: o2, reason: collision with root package name */
    public int f85840o2;

    /* renamed from: p2, reason: collision with root package name */
    public boolean f85841p2;

    /* renamed from: q2, reason: collision with root package name */
    public final int f85842q2;

    /* renamed from: r2, reason: collision with root package name */
    public View f85843r2;

    /* renamed from: s2, reason: collision with root package name */
    public String f85844s2;

    /* renamed from: t2, reason: collision with root package name */
    public final k0 f85845t2;

    /* renamed from: u2, reason: collision with root package name */
    public final int f85846u2;

    /* renamed from: v2, reason: collision with root package name */
    public float f85847v2;

    /* renamed from: w2, reason: collision with root package name */
    public float f85848w2;

    /* renamed from: x2, reason: collision with root package name */
    public boolean f85849x2;

    /* renamed from: y2, reason: collision with root package name */
    public boolean f85850y2;

    /* renamed from: z2, reason: collision with root package name */
    public final Interpolator f85851z2;

    public AppBrandDesktopView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.X1 = 4;
        this.f85826a2 = new ArrayList();
        this.f85828c2 = null;
        this.f85829d2 = true;
        this.f85830e2 = false;
        this.f85837l2 = 0;
        this.f85838m2 = -1;
        this.f85839n2 = -1;
        this.f85841p2 = false;
        this.f85842q2 = a.f(getContext(), R.dimen.f36466bo);
        this.f85844s2 = "";
        this.f85845t2 = new m(this);
        this.f85846u2 = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();
        this.f85847v2 = 0.0f;
        this.f85848w2 = 0.0f;
        this.f85849x2 = false;
        this.f85850y2 = false;
        this.f85851z2 = new DecelerateInterpolator();
        this.A2 = new n(this);
        i1(context);
    }

    public static void f1(AppBrandDesktopView appBrandDesktopView, boolean z16) {
        Toast toast = appBrandDesktopView.f85832g2;
        if (toast != null) {
            toast.cancel();
        }
        appBrandDesktopView.f85832g2 = co.a.makeText(appBrandDesktopView.getContext(), "", 0);
        View viewInflate = View.inflate(appBrandDesktopView.getContext(), R.layout.f44481rq, null);
        appBrandDesktopView.f85832g2.setGravity(17, 0, 0);
        appBrandDesktopView.f85832g2.setView(viewInflate);
        ((TextView) appBrandDesktopView.f85832g2.getView().findViewById(R.id.f43533oe3)).setText(z16 ? R.string.f46302rz : R.string.f46081l3);
        appBrandDesktopView.f85832g2.show();
    }

    private int getCollectionDataSize() {
        return (this.f85826a2.size() - (this.f85829d2 ? 1 : 0)) - 1;
    }

    private void i1(Context context) throws Resources.NotFoundException {
        this.f85827b2 = context;
        n1();
        m1();
        setVerticalFadingEdgeEnabled(false);
        setNestedScrollingEnabled(true);
        setBackgroundColor(getContext().getResources().getColor(R.color.a9e));
        x xVar = new x(context, this.X1, 1, false);
        this.f85828c2 = xVar;
        xVar.B = new p(this);
        setLayoutManager(this.f85828c2);
        setOverScrollMode(2);
        f(this.A2);
        u uVar = new u(this, null);
        this.f85835j2 = uVar;
        setAdapter(uVar);
        m2.j("MicroMsg.AppBrandDesktopView", "DesktopView init %d", Integer.valueOf(hashCode()));
        l1(a.B(getContext()));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0088  */
    @Override // com.tencent.mm.plugin.appbrand.widget.desktop.DragRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void g1() {
        boolean zC = this.Z1.c();
        ArrayList arrayList = this.f85826a2;
        if (zC) {
            m2.j("MicroMsg.AppBrandDesktopView", "add more footer", null);
            arrayList.add(new n0(6));
        } else {
            m2.j("MicroMsg.AppBrandDesktopView", "add normal footer", null);
            arrayList.add(new n0(3));
        }
    }

    public RecyclerView getRecyclerView() {
        return this;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // td1.p0
    public y getViewModel() {
        return this.Z1;
    }

    public final void h1() {
        m2.j("MicroMsg.AppBrandDesktopView", "checkTriggerLoadMore", null);
        if (this.Z1.c() && this.f85828c2.y() == this.f85826a2.size() - 1) {
            m2.j("MicroMsg.AppBrandDesktopView", "start load more hasMore:%b isLoading:%b", Boolean.valueOf(this.Z1.c()), Boolean.valueOf(this.f85830e2));
            if (!this.Z1.c() || this.f85830e2) {
                return;
            }
            this.f85830e2 = true;
            this.Z1.b(new r(this));
        }
    }

    public final void j1() {
        m2.j("MicroMsg.AppBrandDesktopView", "notifyDataChanged", null);
        c2 c2Var = this.f85835j2;
        if (c2Var != null) {
            c2Var.notifyDataSetChanged();
        }
    }

    public void k1(boolean z16) {
        m2.j("MicroMsg.AppBrandDesktopView", "reset", null);
        AppBrandDesktopDragView appBrandDesktopDragView = this.f85836k2;
        if (appBrandDesktopDragView != null && appBrandDesktopDragView.f85870y) {
            m2.j("MicroMsg.DragFeatureView", "resetIfNeeded trigger", null);
            appBrandDesktopDragView.j(false);
        }
        this.f85838m2 = -1;
        this.f85839n2 = -1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView", "reset", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(this, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView", "reset", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        setTranslationY(0.0f);
        o0 o0Var = this.Y1;
        if (o0Var != null) {
            o0Var.l(z16, this.f85841p2);
        }
        this.f85841p2 = false;
    }

    public final void l1(int i16) throws Resources.NotFoundException {
        vd1.c.f380968a.a(this, a.b(getContext(), 37), i16, a.f(getContext(), R.dimen.f36520d1), this.f85829d2 ? 1 : 0, a.f(getContext(), R.dimen.f36526d7));
    }

    public final void m1() {
        n0 n0Var;
        boolean z16 = !this.f85833h2;
        this.f85829d2 = z16;
        m2.j("MicroMsg.AppBrandDesktopView", "updateShowSearchStatus showSearch: %b", Boolean.valueOf(z16));
        boolean z17 = this.f85829d2;
        ArrayList arrayList = this.f85826a2;
        if (!z17) {
            if (arrayList.size() <= 0 || (n0Var = (n0) arrayList.get(0)) == null || n0Var.f363665b != 4) {
                return;
            }
            m2.j("MicroMsg.AppBrandDesktopView", "remove search", null);
            arrayList.remove(0);
            j1();
            return;
        }
        if (arrayList.size() == 0) {
            m2.j("MicroMsg.AppBrandDesktopView", "showSearch, dataListSize = 0", null);
            arrayList.add(0, new n0(4));
            j1();
            return;
        }
        n0 n0Var2 = (n0) arrayList.get(0);
        if (n0Var2 == null || n0Var2.f363665b != 4) {
            m2.j("MicroMsg.AppBrandDesktopView", "showSearch, insert search", null);
            arrayList.add(0, new n0(4));
            j1();
        }
    }

    public final void n1() {
        this.f85833h2 = ((a0) bv4.n0.c(a0.class)).isTeenMode();
        this.f85834i2 = ((a0) bv4.n0.c(a0.class)).Ob();
        m2.j("MicroMsg.AppBrandDesktopView", "updateTeenModeStatus isTeenMode: %b, miniProgramOption: %d", Boolean.valueOf(this.f85833h2), Integer.valueOf(this.f85834i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        super.onMeasure(i16, i17);
        int size = View.MeasureSpec.getSize(i16);
        View.MeasureSpec.getSize(i17);
        if (size != this.f85837l2) {
            this.f85837l2 = size;
            l1(size);
        }
        AppBrandDesktopDragView appBrandDesktopDragView = this.f85836k2;
        if (appBrandDesktopDragView != null) {
            appBrandDesktopDragView.setViewWidth(this.f85837l2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32768) {
            if (v0(view).getAdapterPosition() >= this.f85828c2.y() - 4) {
                int iY = this.f85828c2.y() + 1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(iY));
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView", "onRequestSendAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "Undefined", "scrollToPosition", "(I)V");
                Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(this, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView", "onRequestSendAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "Undefined", "scrollToPosition", "(I)V");
                h1();
            } else if (v0(view).getAdapterPosition() == this.f85828c2.w()) {
                int iW = this.f85828c2.w() - 1;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(Integer.valueOf(iW));
                Collections.reverse(arrayList2);
                ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView", "onRequestSendAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "Undefined", "scrollToPosition", "(I)V");
                Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(this, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView", "onRequestSendAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        return super.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // td1.p0
    public void setCallback(o0 o0Var) {
        this.Y1 = o0Var;
    }

    public AppBrandDesktopView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.X1 = 4;
        this.f85826a2 = new ArrayList();
        this.f85828c2 = null;
        this.f85829d2 = true;
        this.f85830e2 = false;
        this.f85837l2 = 0;
        this.f85838m2 = -1;
        this.f85839n2 = -1;
        this.f85841p2 = false;
        this.f85842q2 = a.f(getContext(), R.dimen.f36466bo);
        this.f85844s2 = "";
        this.f85845t2 = new m(this);
        this.f85846u2 = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();
        this.f85847v2 = 0.0f;
        this.f85848w2 = 0.0f;
        this.f85849x2 = false;
        this.f85850y2 = false;
        this.f85851z2 = new DecelerateInterpolator();
        this.A2 = new n(this);
        i1(context);
    }
}
