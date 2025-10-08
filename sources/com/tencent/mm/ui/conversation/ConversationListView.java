package com.tencent.mm.ui.conversation;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MultiWindowModeChangedEvent;
import com.tencent.mm.plugin.taskbar.ui.TaskBarContainer;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.FrostedContentView;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public class ConversationListView extends ListView implements AbsListView.OnScrollListener, com.tencent.mm.plugin.appbrand.widget.recent.k0, View.OnTouchListener, com.tencent.mm.plugin.taskbar.ui.q {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f194369x0 = 0;
    public Runnable A;
    public View B;
    public View C;
    public p55.j D;
    public int E;
    public View F;
    public final int G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f194370J;
    public final Rect K;
    public Paint L;
    public boolean M;
    public final IListener N;
    public final View.OnLayoutChangeListener P;
    public View.OnTouchListener Q;
    public int R;
    public boolean S;
    public View T;
    public boolean U;
    public boolean V;
    public AdapterView.OnItemLongClickListener W;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f194371d;

    /* renamed from: e, reason: collision with root package name */
    public AbsListView.OnScrollListener f194372e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnTouchListener f194373f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f194374g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f194375h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.taskbar.ui.s f194376i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.taskbar.ui.r f194377m;

    /* renamed from: n, reason: collision with root package name */
    public o5 f194378n;

    /* renamed from: o, reason: collision with root package name */
    public int f194379o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f194380p;

    /* renamed from: p0, reason: collision with root package name */
    public AdapterView.OnItemClickListener f194381p0;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f194382q;

    /* renamed from: r, reason: collision with root package name */
    public int f194383r;

    /* renamed from: s, reason: collision with root package name */
    public int f194384s;

    /* renamed from: t, reason: collision with root package name */
    public int f194385t;

    /* renamed from: u, reason: collision with root package name */
    public int f194386u;

    /* renamed from: v, reason: collision with root package name */
    public MMFragmentActivity f194387v;

    /* renamed from: w, reason: collision with root package name */
    public int f194388w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f194389x;

    /* renamed from: y, reason: collision with root package name */
    public y34.a f194390y;

    /* renamed from: z, reason: collision with root package name */
    public Runnable f194391z;

    public ConversationListView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f194371d = new LinkedList();
        this.f194374g = true;
        this.f194375h = false;
        this.f194380p = new Paint(1);
        this.f194382q = new Paint(1);
        this.f194385t = 0;
        this.f194386u = 0;
        this.f194388w = 0;
        this.f194389x = false;
        this.f194390y = null;
        this.f194391z = null;
        this.A = null;
        this.E = 0;
        this.G = is4.a.b(getContext(), 56);
        this.H = true;
        this.I = 0;
        this.f194370J = false;
        this.K = new Rect();
        this.M = false;
        this.N = new IListener<MultiWindowModeChangedEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.conversation.ConversationListView.1
            {
                this.__eventId = 1571206658;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MultiWindowModeChangedEvent multiWindowModeChangedEvent = (MultiWindowModeChangedEvent) iEvent;
                ConversationListView conversationListView = ConversationListView.this;
                boolean z16 = conversationListView.f194370J;
                boolean z17 = multiWindowModeChangedEvent.f51853g.f212724a;
                if (z16 == z17) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "MultiWindowModeChanged: %b", Boolean.valueOf(z17));
                conversationListView.f194370J = multiWindowModeChangedEvent.f51853g.f212724a;
                conversationListView.w();
                com.tencent.mm.plugin.taskbar.ui.s sVar = conversationListView.f194376i;
                if (sVar == null) {
                    return false;
                }
                ((TaskBarContainer) sVar).e(conversationListView.f194370J);
                return false;
            }
        };
        this.P = new e3(this);
        this.Q = null;
        this.S = true;
        this.V = false;
        o(context);
    }

    private View getEmptyFooter() {
        View viewFindViewById = getRootView().findViewById(R.id.huj);
        int dimension = (int) getResources().getDimension(R.dimen.f36707i9);
        int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
        if (height > 0) {
            dimension = height;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        View view = new View(getContext());
        this.T = view;
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, dimension));
        linearLayout.addView(this.T);
        linearLayout.setBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
        linearLayout.setId(R.id.bp9);
        return linearLayout;
    }

    private ArrayList<View> getHeaderViewList() {
        View view;
        ArrayList<View> arrayList = new ArrayList<>();
        int i16 = 0;
        while (true) {
            LinkedList linkedList = this.f194371d;
            if (i16 >= linkedList.size()) {
                return arrayList;
            }
            ListView.FixedViewInfo fixedViewInfo = (ListView.FixedViewInfo) linkedList.get(i16);
            if (fixedViewInfo != null && (view = fixedViewInfo.view) != null) {
                arrayList.add(view);
            }
            i16++;
        }
    }

    private int getRealCount() {
        if (getAdapter() == null) {
            return 1;
        }
        return (getAdapter().getCount() - getHeaderViewsCount()) - getFooterViewsCount();
    }

    @Override // android.widget.ListView
    public void addHeaderView(View view, Object obj, boolean z16) {
        super.addHeaderView(view, obj, z16);
        ListView.FixedViewInfo fixedViewInfo = new ListView.FixedViewInfo(this);
        fixedViewInfo.view = view;
        fixedViewInfo.data = obj;
        fixedViewInfo.isSelectable = z16;
        this.f194371d.add(fixedViewInfo);
    }

    @Override // android.view.ViewGroup
    public void attachViewToParent(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        super.attachViewToParent(view, i16, layoutParams);
        if (this.f194383r > 0 || this.f194377m == null) {
            return;
        }
        this.f194383r = nk.a(getContext()) + nk.i(getContext(), 0);
        this.f194384s = nk.a(getContext()) + nk.h(getContext());
        w();
        com.tencent.mm.plugin.taskbar.ui.s sVar = this.f194376i;
        if (sVar != null) {
            sVar.setActionBar(this.C);
        }
        com.tencent.mm.plugin.taskbar.ui.r rVar = this.f194377m;
        ((com.tencent.mm.plugin.taskbar.ui.z) rVar).C1 = this.C;
        ((com.tencent.mm.plugin.taskbar.ui.z) rVar).B1 = getRootView().findViewById(R.id.huj);
        ((com.tencent.mm.plugin.taskbar.ui.z) this.f194377m).D1 = (FrostedContentView) getRootView().findViewById(R.id.jlt);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.k0
    public void b(int i16) {
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.q
    public void c() {
        k();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        Object obj = this.f194376i;
        return obj == null ? super.canScrollHorizontally(i16) : ((RelativeLayout) obj).getBottom() >= ((RelativeLayout) this.f194376i).getHeight();
    }

    public float d(int i16, int i17, boolean z16) {
        if (getAdapter() == null) {
            return 0.0f;
        }
        h(false);
        int i18 = this.f194385t;
        int i19 = this.f194386u;
        int headerViewsCount = (i16 - getHeaderViewsCount()) - getFooterViewsCount();
        int i26 = (((headerViewsCount - i17) - (z16 ? 1 : 0)) * i18) + ((z16 ? 1 : 0) * i19);
        int measuredHeight = getMeasuredHeight();
        int iA = nk.a(getContext());
        float f16 = ((measuredHeight - i26) - iA) - this.E;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[isFullScreen] totalItemCount:" + i16 + " rawCount:" + headerViewsCount + " itemHeight:" + i18 + " foldItemHeight:" + i19 + " foldedItemCount:" + i17 + " foldItemCount:" + (z16 ? 1 : 0) + " getFirstVisiblePosition:" + getFirstVisiblePosition() + " getLastVisiblePosition:" + getLastVisiblePosition() + " getHeaderViewsCount:" + getHeaderViewsCount() + " getFooterViewsCount:" + getFooterViewsCount() + " measuredHeight:" + measuredHeight + " rawHeight:" + i26 + " actionBarHeight:" + iA + " statusBarHeight: " + this.E + " extraHeight:" + f16, null);
        return f16;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int i16 = this.f194384s + this.I;
        if (i16 >= 0 && !p() && !com.tencent.mm.ui.k7.f195861a.a()) {
            float f16 = i16;
            canvas.drawLine(0.0f, f16, getMeasuredWidth(), f16, this.f194382q);
        }
        Rect rect = this.K;
        if (rect.isEmpty()) {
            return;
        }
        Rect rect2 = new Rect();
        getLocalVisibleRect(rect2);
        Rect rect3 = new Rect(rect2);
        Rect rect4 = new Rect(rect2);
        if (this.M) {
            rect3.top = rect.top;
            rect3.bottom = rect.bottom;
            canvas.drawRect(rect3, this.L);
        } else {
            rect3.bottom = rect.top;
            rect4.top = rect.bottom;
            canvas.drawRect(rect3, this.L);
            canvas.drawRect(rect4, this.L);
        }
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            this.L.getAlpha();
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        if (getFirstVisiblePosition() != 0 || i17 >= 0 || iArr == null || iArr.length < 2 || this.f194389x) {
            return super.dispatchNestedPreScroll(i16, i17, iArr, iArr2);
        }
        iArr[1] = (int) (i17 * 0.32f);
        super.dispatchNestedPreScroll(i16, i17, iArr, iArr2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.Q;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        try {
            int rawY = (int) motionEvent.getRawY();
            if (this.f194370J) {
                rawY = (int) motionEvent.getY();
            }
            com.tencent.mm.plugin.taskbar.ui.s sVar = this.f194376i;
            if (sVar != null) {
                sVar.getBackUpFooterRect().toString();
                motionEvent.getRawX();
                motionEvent.getRawY();
                ((View) this.f194376i).getBottom();
                ((View) this.f194376i).getHeight();
            }
            if (p() && this.f194376i != null) {
                if (motionEvent.getPointerCount() > 1) {
                    motionEvent.setAction(3);
                    return ((RelativeLayout) this.f194376i).dispatchTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    if (this.f194376i.getBackUpFooterRect().contains((int) motionEvent.getRawX(), rawY)) {
                        this.V = true;
                    } else {
                        this.V = false;
                    }
                }
                if (!this.V) {
                    return ((RelativeLayout) this.f194376i).dispatchTouchEvent(motionEvent);
                }
            }
            Object obj = this.f194376i;
            if (obj != null && ((RelativeLayout) obj).getBottom() >= ((RelativeLayout) this.f194376i).getHeight()) {
                ((TaskBarContainer) this.f194376i).f162597e.getClass();
                if (getFirstVisiblePosition() == 0) {
                    if (motionEvent.getAction() == 0 && this.f194376i.getBackUpFooterRect().contains((int) motionEvent.getRawX(), rawY)) {
                        this.U = true;
                    } else if (motionEvent.getAction() == 0) {
                        this.U = false;
                    }
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        if (this.f194377m != null && motionEvent.getAction() == 0) {
                            ((com.tencent.mm.plugin.taskbar.ui.z) this.f194377m).n(motionEvent);
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    if (!this.U) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    this.U = false;
                    if (this.f194377m != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "closeHeader by click BackUpFooterRect", null);
                        ((com.tencent.mm.plugin.taskbar.ui.z) this.f194377m).a(12);
                    }
                    if (motionEvent.getAction() != 1) {
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "ConversationListView cancel touch event", null);
                    motionEvent.setAction(3);
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (this.U && motionEvent.getAction() == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "ConversationListView cancel touch event..., isHeaderOpen: %b, isHeaderVisible: %b", Boolean.valueOf(p()), Boolean.valueOf(q()));
                if (p()) {
                    motionEvent.setAction(3);
                } else {
                    this.U = false;
                }
            }
            if (motionEvent.getAction() == 0 && this.f194377m != null && motionEvent.getAction() == 0) {
                ((com.tencent.mm.plugin.taskbar.ui.z) this.f194377m).n(motionEvent);
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConversationListView", e16, "ConversationListView dispatchTouchEvent exception", new Object[0]);
            return false;
        }
    }

    public final void f() {
        int i16;
        boolean z16;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.T.getLayoutParams();
        int count = getAdapter() == null ? 0 : getAdapter().getCount();
        if ((getAdapter() instanceof HeaderViewListAdapter) && (((HeaderViewListAdapter) getAdapter()).getWrappedAdapter() instanceof r3)) {
            r3 r3Var = (r3) ((HeaderViewListAdapter) getAdapter()).getWrappedAdapter();
            r3Var.S.getClass();
            ArrayList arrayList = new ArrayList();
            HashMap mapO = r3Var.o();
            if (mapO != null) {
                Iterator it = mapO.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((com.tencent.mm.storage.p3) ((Map.Entry) it.next()).getValue());
                }
            }
            Iterator it5 = arrayList.iterator();
            i16 = 0;
            z16 = false;
            while (it5.hasNext()) {
                com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) it5.next();
                if (p3Var.M1 == 4) {
                    i16++;
                } else if (com.tencent.mm.storage.d3.Q3(p3Var.l1())) {
                    z16 = true;
                }
            }
        } else {
            i16 = 0;
            z16 = false;
        }
        o5 o5Var = this.f194378n;
        float fD = d(count, i16 + (o5Var != null ? o5Var.f195058x : 0), z16);
        boolean z17 = fD < 0.0f;
        int i17 = layoutParams.height;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[checkEmptyFooter] isRealFull:" + z17 + " old height:" + i17 + " extraHeight:" + fD, null);
        View viewFindViewById = getRootView().findViewById(R.id.huj);
        if (viewFindViewById != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "checkEmptyFooter tabView Height: %d", Integer.valueOf(viewFindViewById.getHeight()));
        }
        int dimension = (int) getResources().getDimension(R.dimen.f36707i9);
        int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
        if (height <= 0) {
            height = this.f194388w;
        }
        if (z17) {
            layoutParams.height = height;
        } else {
            float f16 = height;
            if (fD < f16) {
                fD = f16;
            }
            layoutParams.height = (int) fD;
        }
        if (i17 != layoutParams.height) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "checkEmptyFooter isHeaderOpen: %b", Boolean.valueOf(p()));
            if ((!z17 || Math.abs(fD) <= height + dimension) && !p()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[checkEmptyFooter] setSelection", null);
                setSelection(1);
                com.tencent.mm.plugin.taskbar.ui.r rVar = this.f194377m;
                if (rVar != null) {
                    ((com.tencent.mm.plugin.taskbar.ui.z) rVar).d(true);
                }
            }
            this.T.requestLayout();
        }
    }

    public void g(boolean z16) {
        if (this.T == null) {
            return;
        }
        if (z16) {
            postDelayed(new k3(this), 0L);
        } else {
            f();
        }
    }

    public int getBannerHeaderHeight() {
        Iterator it = this.f194371d.iterator();
        int measuredHeight = 0;
        while (it.hasNext()) {
            View view = ((ListView.FixedViewInfo) it.next()).view;
            if (view != this.f194376i) {
                measuredHeight += view.getMeasuredHeight();
            }
        }
        return measuredHeight;
    }

    public int getEmptyFooterHeight() {
        View view = this.T;
        LinearLayout.LayoutParams layoutParams = view != null ? (LinearLayout.LayoutParams) view.getLayoutParams() : null;
        if (layoutParams != null) {
            return layoutParams.height;
        }
        return 0;
    }

    public int getFirstHeaderVisible() {
        View childAt;
        Iterator it = this.f194371d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            View view = ((ListView.FixedViewInfo) it.next()).view;
            if (view != this.f194376i && view != null && (view instanceof ViewGroup) && (childAt = ((ViewGroup) view).getChildAt(0)) != null && childAt.getVisibility() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[getFirstHeaderVisible] index:%s", Integer.valueOf(i16));
                return i16;
            }
            i16++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[getFirstHeaderVisible] index:%s", Integer.valueOf(i16));
        return i16;
    }

    public boolean getShowHeaderContainer() {
        return this.f194374g;
    }

    public com.tencent.mm.plugin.taskbar.ui.t getTaskBarView() {
        com.tencent.mm.plugin.taskbar.ui.s sVar = this.f194376i;
        if (sVar != null) {
            return sVar.getTaskBarView();
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationListView", "mHeaderContainer is null", null);
        return null;
    }

    public final void h(boolean z16) {
        if (z16 || this.f194385t == 0 || this.f194386u == 0) {
            this.f194385t = (int) getResources().getDimension(R.dimen.f36707i9);
            this.f194386u = (int) getResources().getDimension(R.dimen.f36683hl);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "checkSavedItemHeight %b %d %d", Boolean.valueOf(z16), Integer.valueOf(this.f194385t), Integer.valueOf(this.f194386u));
        }
    }

    public void i(long j16, int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[closeHeader] delay:%s, type: %d, forceClose: %b", Long.valueOf(j16), Integer.valueOf(i16), Boolean.valueOf(z16));
        if (getFirstVisiblePosition() == 0 || z16) {
            if (j16 <= 0) {
                setSelection(0);
                return;
            }
            Runnable runnable = this.f194391z;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            j3 j3Var = new j3(this, i16);
            this.f194391z = j3Var;
            postDelayed(j3Var, j16);
        }
    }

    public final void j(int i16) {
        if (i16 == 0) {
            super.smoothScrollToPositionFromTop(getFirstHeaderVisible(), this.f194384s);
        } else {
            super.smoothScrollToPositionFromTop(i16, this.f194384s);
        }
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.q
    public void k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[onOpenHeader]", null);
        setImportantForAccessibility(2);
        this.f194389x = true;
        p55.j jVar = this.D;
        if (jVar != null) {
            jVar.setBounceEnabled(false);
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        int iHashCode = hashCode();
        qq1.c cVar = qq1.c.MainUI;
        ((kq1.a) vVar).Db("MainUI_PullDown", iHashCode, 1005, 0);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        MMFragmentActivity mMFragmentActivity = this.f194387v;
        ((kq1.a) vVar2).Md(mMFragmentActivity instanceof LauncherUI ? ((LauncherUI) mMFragmentActivity).getHomeUI().getMainTabUI().g() : null, true);
    }

    public final void l(int i16, int i17) {
        if (i16 == 0) {
            super.smoothScrollToPositionFromTop(getFirstHeaderVisible(), i17 + this.f194384s);
        } else {
            super.smoothScrollToPositionFromTop(i16, i17 + this.f194384s);
        }
    }

    public final void m(int i16, int i17, int i18) {
        if (i16 == 0) {
            super.smoothScrollToPositionFromTop(getFirstHeaderVisible(), i17 + this.f194384s, i18);
        } else {
            super.smoothScrollToPositionFromTop(i16, i17 + this.f194384s, i18);
        }
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.q
    public void n(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[onCloseHeader]", null);
        setImportantForAccessibility(1);
        this.U = false;
        this.f194389x = false;
        this.f194379o = 0;
        p55.j jVar = this.D;
        if (jVar != null) {
            jVar.setBounceEnabled(true);
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        MMFragmentActivity mMFragmentActivity = this.f194387v;
        ((kq1.a) vVar).Md(mMFragmentActivity instanceof LauncherUI ? ((LauncherUI) mMFragmentActivity).getHomeUI().getMainTabUI().g() : null, false);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        int iHashCode = hashCode();
        qq1.c cVar = qq1.c.MainUI;
        ((kq1.a) vVar2).Hb("MainUI_PullDown", iHashCode, 1005, 0);
    }

    public final void o(Context context) throws Resources.NotFoundException {
        Paint paint = this.f194380p;
        paint.setAlpha(255);
        paint.setTextSize(is4.a.f(getContext(), R.dimen.f36693hv));
        Paint paint2 = new Paint();
        this.L = paint2;
        paint2.setColor(-16777216);
        int color = getResources().getColor(R.color.FG_3);
        Paint paint3 = this.f194382q;
        paint3.setColor(color);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setStrokeWidth(getResources().getDimension(R.dimen.f36453bd));
        super.setOnScrollListener(this);
        super.setOnTouchListener(this);
        setOverScrollMode(2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "HeaderContainer new, ConversationListView: %d", Integer.valueOf(hashCode()));
        y(false);
        addFooterView(getEmptyFooter());
        this.f194388w = (int) (is4.a.f(getContext(), R.dimen.f36442b2) * is4.a.m(getContext()));
        this.f194385t = (int) getResources().getDimension(R.dimen.f36707i9);
        this.f194386u = (int) getResources().getDimension(R.dimen.f36683hl);
        this.f194384s = nk.a(getContext()) + nk.h(getContext());
        setWillNotDraw(false);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        ((l44.a0) bv4.n0.c(l44.a0.class)).Ob();
        if (LauncherUI.getInstance() != null) {
            boolean zIsInMultiWindowMode = LauncherUI.getInstance().isInMultiWindowMode();
            this.f194370J = zIsInMultiWindowMode;
            com.tencent.mm.plugin.taskbar.ui.s sVar = this.f194376i;
            if (sVar != null) {
                ((TaskBarContainer) sVar).e(zIsInMultiWindowMode);
            }
        }
        IListener iListener = this.N;
        if (iListener != null) {
            iListener.alive();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0116  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onConfigurationChanged(android.content.res.Configuration r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.ConversationListView.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IListener iListener = this.N;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f194376i == null || getFirstVisiblePosition() != 0) {
            return;
        }
        ((TaskBarContainer) this.f194376i).f162597e.getClass();
        if (((RelativeLayout) this.f194376i).getBottom() <= 6 || this.f194379o < 30) {
            return;
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f194380p;
        paint.setStyle(style);
        paint.setColor(getContext().getResources().getColor(R.color.f35480cz));
        paint.setAlpha(!q() ? 0 : this.f194379o);
        canvas.drawRect(this.f194376i.getBackUpFooterRect().left, this.f194376i.getBackUpFooterRect().top + this.G, this.f194376i.getBackUpFooterRect().right, this.f194376i.getBackUpFooterRect().bottom, paint);
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        try {
            super.onLayout(z16, i16, i17, i18, i19);
            boolean zP = p();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[onLayout] changed:%s, isHeaderOpen: %b", Boolean.valueOf(z16), Boolean.valueOf(zP));
            getRealCount();
            hashCode();
            if (!this.S && z16 && !zP) {
                setSelection(1);
                post(new i3(this));
            }
            if (z16 || (this.R < 16 && getRealCount() != this.R)) {
                g(false);
            }
            this.R = getRealCount();
            this.S = false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConversationListView", e16, "onLayout exception", new Object[0]);
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i16, int i17, int i18, int i19) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) throws Throwable {
        Object obj;
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        int measuredHeight;
        Object obj2;
        LinearLayout linearLayout;
        Object obj3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/ConversationListView", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (this.f194374g && i16 == 0 && this.H) {
            View childAt = getChildAt(1);
            if (childAt == null) {
                measuredHeight = (!p() || (obj3 = this.f194376i) == null) ? 0 : ((View) obj3).getMeasuredHeight() - this.f194384s;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "computeActionBarTranslation %d", Integer.valueOf(measuredHeight));
            } else {
                measuredHeight = -((-childAt.getTop()) + ((int) (Math.max(i16 - getHeaderViewsCount(), 0) * getResources().getDimension(R.dimen.f36707i9))) + this.f194384s);
            }
            int iMax = Math.max(0, measuredHeight);
            this.I = iMax;
            View view = this.C;
            if (view != null) {
                float f16 = iMax;
                view.setTranslationY(f16);
                o5 o5Var = this.f194378n;
                if (o5Var != null && (linearLayout = o5Var.f195045h) != null) {
                    linearLayout.setTranslationY(f16);
                }
            }
            View view2 = this.F;
            if (view2 != null) {
                if (iMax > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/conversation/ConversationListView", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/conversation/ConversationListView", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/ui/conversation/ConversationListView", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view2.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/conversation/ConversationListView", "onScroll", "(Landroid/widget/AbsListView;III)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
            if (this.f194374g && (obj2 = this.f194376i) != null) {
                float f17 = iMax * 1.0f;
                ((View) obj2).getHeight();
                int height = ((View) this.f194376i).getHeight() - this.f194384s;
                TaskBarContainer taskBarContainer = (TaskBarContainer) obj2;
                if (taskBarContainer.f162595J) {
                    LinearLayout linearLayout2 = taskBarContainer.f162601i;
                    if (linearLayout2 != null && iMax > 10) {
                        linearLayout2.setTranslationY(taskBarContainer.getMeasuredHeight() - taskBarContainer.getBottom());
                        float fMax = Math.max(Math.min(((f17 / height) * 0.39999998f) + 0.6f, 1.0f), 0.6f);
                        taskBarContainer.f162601i.setScaleX(fMax);
                        taskBarContainer.f162601i.setScaleY(fMax);
                        if (iMax >= height) {
                            taskBarContainer.f162595J = false;
                        }
                    }
                } else if (iMax <= 10) {
                    taskBarContainer.f162595J = true;
                }
            }
        } else if (i16 > 0) {
            s();
        }
        AbsListView.OnScrollListener onScrollListener = this.f194372e;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i16, i17, i18);
        }
        if (this.f194374g && (rVar = this.f194377m) != null) {
            ((com.tencent.mm.plugin.taskbar.ui.z) rVar).onScroll(absListView, i16, i17, i18);
        }
        if (this.f194374g && i17 > 1 && q() && (obj = this.f194376i) != null) {
            int bottom = ((View) obj).getBottom() - is4.a.b(getContext(), 56);
            this.f194376i.getBackUpFooterRect().set(0, bottom, getWidth(), getHeight() + bottom);
            this.f194376i.getBackUpFooterRect().toString();
            ((View) this.f194376i).getTop();
            ((View) this.f194376i).getBottom();
            this.f194379o = (int) ((((View) this.f194376i).getBottom() * 255.0f) / ((View) this.f194376i).getHeight());
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/ConversationListView", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/ConversationListView", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        AbsListView.OnScrollListener onScrollListener = this.f194372e;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i16);
        }
        com.tencent.mm.plugin.taskbar.ui.r rVar = this.f194377m;
        if (rVar != null && this.f194374g) {
            ((com.tencent.mm.plugin.taskbar.ui.z) rVar).onScrollStateChanged(absListView, i16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/ConversationListView", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        o5 o5Var = this.f194378n;
        if (o5Var == null || i17 == i19) {
            return;
        }
        o5Var.c(i17, false);
        o5Var.B(true);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/ConversationListView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (this.f194374g && (rVar = this.f194377m) != null) {
            ((com.tencent.mm.plugin.taskbar.ui.z) rVar).onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener = this.f194373f;
        boolean zOnTouch = onTouchListener != null ? false | onTouchListener.onTouch(view, motionEvent) : false;
        ie0.a.i(zOnTouch, this, "com/tencent/mm/ui/conversation/ConversationListView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouch;
    }

    public boolean p() {
        return q() && this.f194389x;
    }

    public boolean q() {
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        if (this.f194376i == null || (rVar = this.f194377m) == null) {
            return false;
        }
        return ((com.tencent.mm.plugin.taskbar.ui.z) rVar).g();
    }

    public final boolean r(int i16) {
        int firstVisiblePosition = getFirstVisiblePosition();
        if (i16 - getLastVisiblePosition() > 50) {
            super.setSelection(i16 - 50);
            return true;
        }
        if (firstVisiblePosition - i16 <= 50) {
            return false;
        }
        super.setSelection(i16 + 50);
        return true;
    }

    @Override // android.widget.ListView
    public boolean removeHeaderView(View view) {
        LinkedList linkedList;
        int i16 = 0;
        while (true) {
            linkedList = this.f194371d;
            if (i16 >= linkedList.size()) {
                i16 = -1;
                break;
            }
            ListView.FixedViewInfo fixedViewInfo = (ListView.FixedViewInfo) linkedList.get(i16);
            if (fixedViewInfo != null && fixedViewInfo.view == view) {
                break;
            }
            i16++;
        }
        if (i16 != -1) {
            linkedList.remove(i16);
        }
        return super.removeHeaderView(view);
    }

    public final void s() {
        View view = this.C;
        if (view != null) {
            view.setTranslationY(0.0f);
            if (this.C.getVisibility() != 0) {
                View view2 = this.C;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/conversation/ConversationListView", "resetActionBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/conversation/ConversationListView", "resetActionBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.f194390y != null) {
            if (oj.C()) {
                int color = getResources().getColor(R.color.by);
                this.f194390y.c(0.0f, color, color);
                this.f194390y.a(0.0f, getResources().getColor(R.color.f35693j7), 0);
            } else {
                int color2 = getResources().getColor(R.color.f35439bx);
                this.f194390y.c(0.0f, color2, color2);
                this.f194390y.a(0.0f, getResources().getColor(R.color.a07), 0);
            }
        }
    }

    public void setActionBarUpdateCallback(y34.a aVar) {
        com.tencent.mm.plugin.taskbar.ui.r rVar = this.f194377m;
        if (rVar != null) {
            this.f194390y = aVar;
            ((com.tencent.mm.plugin.taskbar.ui.z) rVar).f162864o = new d3(this, aVar);
        }
    }

    public void setActivity(MMFragmentActivity mMFragmentActivity) {
        this.f194387v = mMFragmentActivity;
        com.tencent.mm.plugin.taskbar.ui.s sVar = this.f194376i;
        if (sVar != null) {
            sVar.setActivity(mMFragmentActivity);
        }
    }

    public void setFoldBanner(View view) {
        com.tencent.mm.plugin.taskbar.ui.s sVar = this.f194376i;
        if (sVar != null) {
            sVar.setFoldBanner(view);
        }
    }

    public void setFoldHelper(o5 o5Var) {
        this.f194378n = o5Var;
    }

    public void setHighLightChildNew(int i16) {
        this.M = true;
        if (oj.C()) {
            this.L.setColor(getResources().getColor(R.color.f35393an));
        } else {
            this.L.setColor(getResources().getColor(R.color.f35550f3));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[newStyle] setfalse" + this.M, null);
        int iMax = Math.max(0, i16);
        View childAt = getChildAt(iMax);
        if (childAt == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationListView", "null == view index:%s", Integer.valueOf(iMax));
            return;
        }
        if (childAt.getBottom() - childAt.getTop() <= 0) {
            childAt = getChildAt(getHeaderViewsCount() + iMax);
        }
        if (childAt == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationListView", "null == view index:%s", Integer.valueOf(iMax + getHeaderViewsCount()));
            return;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(oj.C() ? PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.08f, 0.08f, 0.08f, 0.08f, 0.08f, 0.0f) : PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.1f, 0.1f, 0.1f, 0.1f, 0.1f, 0.0f));
        childAt.getGlobalVisibleRect(this.K);
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new g3(this, childAt));
        valueAnimatorOfPropertyValuesHolder.addListener(new h3(this));
        valueAnimatorOfPropertyValuesHolder.setDuration(1150L);
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public void setIsCurrentMainUI(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "setIsCurrentMainUI: %b", Boolean.valueOf(z16));
        this.H = z16;
        com.tencent.mm.plugin.taskbar.ui.r rVar = this.f194377m;
        if (rVar != null) {
            com.tencent.mm.plugin.taskbar.ui.z zVar = (com.tencent.mm.plugin.taskbar.ui.z) rVar;
            zVar.Y = z16;
            if (z16 || !zVar.N) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "setIsCurrentMainUI and header open, close", null);
            zVar.b(0L, 0, true);
        }
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f194381p0 = onItemClickListener;
        super.setOnItemClickListener(new a3(this));
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.W = onItemLongClickListener;
        super.setOnItemLongClickListener(new l3(this));
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f194372e = onScrollListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f194373f = onTouchListener;
    }

    @Override // android.widget.ListView, android.widget.AdapterView
    public void setSelection(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[setSelection] position:%s, scrollOffset: %d", Integer.valueOf(i16), Integer.valueOf(this.f194384s));
        if (i16 == 0) {
            super.setSelectionFromTop(getFirstHeaderVisible(), this.f194384s);
        } else {
            super.setSelectionFromTop(i16, this.f194384s);
        }
    }

    @Override // android.widget.AbsListView
    public void setSelectionFromTop(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[setSelectionFromTop] position:%s, scrollOffset: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        super.setSelectionFromTop(i16, i17);
    }

    public void setStatusBarMaskView(View view) {
        this.B = view;
        com.tencent.mm.plugin.taskbar.ui.r rVar = this.f194377m;
        if (rVar != null) {
            ((com.tencent.mm.plugin.taskbar.ui.z) rVar).f162868q = view;
        }
    }

    public void setonDispatchTouchEventListener(View.OnTouchListener onTouchListener) {
        this.Q = onTouchListener;
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void smoothScrollToPosition(final int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[smoothScrollToPosition] position:%s", Integer.valueOf(i16));
        if (r(i16)) {
            post(new Runnable() { // from class: com.tencent.mm.ui.conversation.ConversationListView$$a
                @Override // java.lang.Runnable
                public final void run() {
                    int i17 = ConversationListView.f194369x0;
                    this.f194392d.j(i16);
                }
            });
        } else {
            j(i16);
        }
    }

    @Override // android.widget.AbsListView
    public void smoothScrollToPositionFromTop(final int i16, final int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[smoothScrollToPositionFromTop] position:%s offset:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (r(i16)) {
            post(new Runnable() { // from class: com.tencent.mm.ui.conversation.ConversationListView$$b
                @Override // java.lang.Runnable
                public final void run() {
                    int i18 = ConversationListView.f194369x0;
                    this.f194394d.l(i16, i17);
                }
            });
        } else {
            l(i16, i17);
        }
    }

    public final void t(int i16, boolean z16) {
        SharedPreferences.Editor editorEdit;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "saveTopMargin topMargin: %d, needRead: %b", Integer.valueOf(i16), Boolean.valueOf(z16));
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        if (sharedPreferencesD == null || (editorEdit = sharedPreferencesD.edit()) == null) {
            return;
        }
        editorEdit.putBoolean("Main_need_read_top_margin", z16);
        editorEdit.putInt("Main_top_marign", i16);
        editorEdit.apply();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "saveTopMargin success", null);
    }

    public final void u(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "initActionBarView statusBarHeight: %d, isInMultiWindowMode: %b, target: %d, actionBarTop: %d, actionBarHeight: %d", Integer.valueOf(this.E), Boolean.valueOf(this.f194370J), Integer.valueOf(i16), Integer.valueOf(this.C.getTop()), Integer.valueOf(i17));
        if (i16 >= 0) {
            if (this.f194370J) {
                View view = this.B;
                if (view != null) {
                    view.getLayoutParams().height = i16;
                }
                View view2 = this.F;
                if (view2 != null) {
                    view2.getLayoutParams().height = i16;
                }
            } else {
                View view3 = this.B;
                if (view3 != null) {
                    view3.getLayoutParams().height = this.E + (this.f194374g ? 0 : i17);
                }
                View view4 = this.F;
                if (view4 != null) {
                    view4.getLayoutParams().height = this.E + (this.f194374g ? 0 : i17);
                }
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                if (this.f194370J) {
                    ((RelativeLayout.LayoutParams) layoutParams).topMargin = 0;
                } else {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    if (this.f194374g) {
                        i17 = 0;
                    }
                    layoutParams2.topMargin = i17;
                }
            }
            z();
        }
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.q
    public void v(int i16) {
        n(i16, 0);
    }

    public final void w() {
        boolean z16;
        if (this.C == null) {
            View viewFindViewById = getRootView().findViewById(R.id.f39176ei);
            this.C = viewFindViewById;
            if (viewFindViewById == null) {
                return;
            } else {
                viewFindViewById.addOnLayoutChangeListener(this.P);
            }
        }
        if (this.F == null) {
            this.F = getRootView().findViewById(R.id.og9);
        }
        if (this.f194370J && LauncherUI.getInstance() != null) {
            boolean zIsInMultiWindowMode = LauncherUI.getInstance().isInMultiWindowMode();
            this.f194370J = zIsInMultiWindowMode;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "initActionBarView check multiWindowMode %b", Boolean.valueOf(zIsInMultiWindowMode));
        }
        int iA = qo4.l1.a(getContext());
        int i16 = this.E;
        if (i16 == 0 || !(this.f194370J || this.C.getTop() == this.E || this.C.getTop() == 0)) {
            this.E = this.C.getTop();
            z16 = true;
        } else {
            z16 = false;
        }
        if (!z16 || this.f194370J) {
            int top = this.C.getTop();
            this.E = top;
            if (top <= 0 && !this.f194370J) {
                this.E = nk.h(getContext());
            }
            u(this.E, iA);
            t(this.E, false);
        } else {
            post(new f3(this, iA));
        }
        if (this.E != i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "statusBar height changed old:%d new:%d", Integer.valueOf(i16), Integer.valueOf(this.E));
            g(false);
        }
    }

    public final void x(float f16, int i16, int i17) {
        y34.a aVar = this.f194390y;
        if (aVar != null) {
            aVar.a(f16, i16, 0);
            this.f194390y.c(f16, i17, i17);
        }
    }

    public final void y(boolean z16) {
        boolean z17;
        boolean z18 = this.f194374g;
        this.f194374g = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "updateHeaderContainer showHeaderContainer: %b, last: %b, updateView: %b, isHeaderContainerAdded: %b", true, Boolean.valueOf(z18), Boolean.valueOf(z16), Boolean.valueOf(this.f194375h));
        if (z16 && z18 != (z17 = this.f194374g)) {
            if (!z17) {
                if (this.f194375h) {
                    Object obj = this.f194376i;
                    if (obj != null) {
                        removeHeaderView((RelativeLayout) obj);
                        w();
                    }
                    this.f194375h = false;
                    setSelection(0);
                    return;
                }
                return;
            }
            if (this.f194375h) {
                return;
            }
            if (this.f194376i != null) {
                ArrayList<View> headerViewList = getHeaderViewList();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "removeHeaderViewList size: %d", Integer.valueOf(headerViewList.size()));
                for (int i16 = 0; i16 < headerViewList.size(); i16++) {
                    View view = headerViewList.get(i16);
                    if (view != null) {
                        removeHeaderView(view);
                    }
                }
                addHeaderView((RelativeLayout) this.f194376i);
                headerViewList.remove((RelativeLayout) this.f194376i);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "addHeaderViewList addViewList: %d", Integer.valueOf(headerViewList.size()));
                for (int i17 = 0; i17 < headerViewList.size(); i17++) {
                    addHeaderView(headerViewList.get(i17));
                }
                w();
            }
            this.f194375h = true;
            i(200L, 0, true);
        }
    }

    public final void z() {
        com.tencent.mm.plugin.taskbar.ui.r rVar;
        int iH = nk.h(getContext());
        int i16 = this.E;
        if (i16 <= 0 && !this.f194370J) {
            i16 = iH;
        }
        int i17 = this.f194384s;
        this.f194384s = nk.a(getContext()) + i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "updateScrollOffset statusBarHeight:%d actionBarTop:%d scrollOffset:%d old:%d", Integer.valueOf(iH), Integer.valueOf(this.E), Integer.valueOf(this.f194384s), Integer.valueOf(i17));
        if (this.f194374g && (rVar = this.f194377m) != null) {
            int i18 = this.f194384s;
            com.tencent.mm.plugin.taskbar.ui.z zVar = (com.tencent.mm.plugin.taskbar.ui.z) rVar;
            zVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "updateScrollOffset %d", Integer.valueOf(i18));
            zVar.f162862m = i18;
        }
        com.tencent.mm.plugin.taskbar.ui.s sVar = this.f194376i;
        if (sVar != null) {
            TaskBarContainer taskBarContainer = (TaskBarContainer) sVar;
            if (taskBarContainer.f162613x != i16) {
                taskBarContainer.f162613x = i16;
                ((FrameLayout.LayoutParams) taskBarContainer.f162601i.getLayoutParams()).topMargin = i16;
                ViewGroup.LayoutParams layoutParams = taskBarContainer.f162615z.contentView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams).topMargin = i16;
            }
        }
        if (i17 != this.f194384s) {
            setSelection(1);
        }
    }

    @Override // android.widget.AbsListView
    public void smoothScrollToPositionFromTop(final int i16, final int i17, final int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "[smoothScrollToPositionFromTop] position:%s offset:%s duration:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        if (r(i16)) {
            post(new Runnable() { // from class: com.tencent.mm.ui.conversation.ConversationListView$$c
                @Override // java.lang.Runnable
                public final void run() {
                    int i19 = ConversationListView.f194369x0;
                    this.f194397d.m(i16, i17, i18);
                }
            });
        } else {
            m(i16, i17, i18);
        }
    }

    public ConversationListView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f194371d = new LinkedList();
        this.f194374g = true;
        this.f194375h = false;
        this.f194380p = new Paint(1);
        this.f194382q = new Paint(1);
        this.f194385t = 0;
        this.f194386u = 0;
        this.f194388w = 0;
        this.f194389x = false;
        this.f194390y = null;
        this.f194391z = null;
        this.A = null;
        this.E = 0;
        this.G = is4.a.b(getContext(), 56);
        this.H = true;
        this.I = 0;
        this.f194370J = false;
        this.K = new Rect();
        this.M = false;
        this.N = new IListener<MultiWindowModeChangedEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.conversation.ConversationListView.1
            {
                this.__eventId = 1571206658;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MultiWindowModeChangedEvent multiWindowModeChangedEvent = (MultiWindowModeChangedEvent) iEvent;
                ConversationListView conversationListView = ConversationListView.this;
                boolean z16 = conversationListView.f194370J;
                boolean z17 = multiWindowModeChangedEvent.f51853g.f212724a;
                if (z16 == z17) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "MultiWindowModeChanged: %b", Boolean.valueOf(z17));
                conversationListView.f194370J = multiWindowModeChangedEvent.f51853g.f212724a;
                conversationListView.w();
                com.tencent.mm.plugin.taskbar.ui.s sVar = conversationListView.f194376i;
                if (sVar == null) {
                    return false;
                }
                ((TaskBarContainer) sVar).e(conversationListView.f194370J);
                return false;
            }
        };
        this.P = new e3(this);
        this.Q = null;
        this.S = true;
        this.V = false;
        o(context);
    }
}
