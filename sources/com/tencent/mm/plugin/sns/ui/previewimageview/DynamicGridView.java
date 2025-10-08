package com.tencent.mm.plugin.sns.ui.previewimageview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import je0.c;
import k04.b;
import k04.d;
import k04.d0;
import k04.e0;
import k04.h;
import k04.h0;
import k04.i;
import k04.i0;
import k04.j0;
import k04.k;
import k04.k0;
import k04.l0;
import k04.s;
import k04.t;
import k04.u;
import k04.v;
import k04.w;
import k04.x;
import k04.y;
import k04.z;

/* loaded from: classes12.dex */
public class DynamicGridView extends WrappingGridView {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f160271x0 = 0;
    public boolean A;
    public final List B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public AbsListView.OnScrollListener G;
    public j0 H;
    public i0 I;

    /* renamed from: J, reason: collision with root package name */
    public AdapterView.OnItemClickListener f160272J;
    public final AdapterView.OnItemClickListener K;
    public boolean L;
    public Stack M;
    public e0 N;
    public View P;
    public boolean Q;
    public final h0 R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;

    /* renamed from: d, reason: collision with root package name */
    public BitmapDrawable f160273d;

    /* renamed from: e, reason: collision with root package name */
    public Rect f160274e;

    /* renamed from: f, reason: collision with root package name */
    public Rect f160275f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f160276g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f160277h;

    /* renamed from: i, reason: collision with root package name */
    public int f160278i;

    /* renamed from: m, reason: collision with root package name */
    public int f160279m;

    /* renamed from: n, reason: collision with root package name */
    public float f160280n;

    /* renamed from: o, reason: collision with root package name */
    public float f160281o;

    /* renamed from: p, reason: collision with root package name */
    public int f160282p;

    /* renamed from: p0, reason: collision with root package name */
    public final AbsListView.OnScrollListener f160283p0;

    /* renamed from: q, reason: collision with root package name */
    public int f160284q;

    /* renamed from: r, reason: collision with root package name */
    public int f160285r;

    /* renamed from: s, reason: collision with root package name */
    public int f160286s;

    /* renamed from: t, reason: collision with root package name */
    public int f160287t;

    /* renamed from: u, reason: collision with root package name */
    public final List f160288u;

    /* renamed from: v, reason: collision with root package name */
    public long f160289v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f160290w;

    /* renamed from: x, reason: collision with root package name */
    public int f160291x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f160292y;

    /* renamed from: z, reason: collision with root package name */
    public int f160293z;

    public DynamicGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f160278i = 0;
        this.f160279m = 0;
        this.f160280n = 0.0f;
        this.f160281o = 0.0f;
        this.f160282p = -1;
        this.f160284q = -1;
        this.f160285r = -1;
        this.f160286s = -1;
        this.f160288u = new ArrayList();
        this.f160289v = -1L;
        this.f160290w = false;
        this.f160291x = -1;
        this.f160293z = 0;
        this.A = false;
        this.B = new LinkedList();
        this.E = true;
        this.F = true;
        this.K = new v(this);
        this.Q = false;
        this.R = new h0(this, null);
        this.S = -1;
        this.V = 0.0f;
        this.W = 0.0f;
        this.f160283p0 = new u(this);
        r(context);
    }

    public static /* synthetic */ long b(DynamicGridView dynamicGridView) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        long j16 = dynamicGridView.f160289v;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return j16;
    }

    public static void c(DynamicGridView dynamicGridView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.getClass();
        SnsMethodCalculate.markStartTimeMs("animateReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        boolean z16 = i17 > i16;
        LinkedList linkedList = new LinkedList();
        if (z16) {
            int iMin = Math.min(i16, i17);
            while (iMin < Math.max(i16, i17)) {
                View viewO = dynamicGridView.o(dynamicGridView.m(iMin));
                int i18 = iMin + 1;
                if (i18 % dynamicGridView.getColumnCount() == 0) {
                    linkedList.add(dynamicGridView.l(viewO, (-viewO.getWidth()) * (dynamicGridView.getColumnCount() - 1), 0.0f, viewO.getHeight(), 0.0f));
                } else {
                    linkedList.add(dynamicGridView.l(viewO, viewO.getWidth(), 0.0f, 0.0f, 0.0f));
                }
                iMin = i18;
            }
        } else {
            for (int iMax = Math.max(i16, i17); iMax > Math.min(i16, i17); iMax--) {
                View viewO2 = dynamicGridView.o(dynamicGridView.m(iMax));
                if ((dynamicGridView.getColumnCount() + iMax) % dynamicGridView.getColumnCount() == 0) {
                    linkedList.add(dynamicGridView.l(viewO2, viewO2.getWidth() * (dynamicGridView.getColumnCount() - 1), 0.0f, -viewO2.getHeight(), 0.0f));
                } else {
                    linkedList.add(dynamicGridView.l(viewO2, -viewO2.getWidth(), 0.0f, 0.0f, 0.0f));
                }
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(linkedList);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new d0(dynamicGridView));
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("animateReorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public static /* synthetic */ AbsListView.OnScrollListener d(DynamicGridView dynamicGridView) {
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        AbsListView.OnScrollListener onScrollListener = dynamicGridView.G;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return onScrollListener;
    }

    public static /* synthetic */ boolean f(DynamicGridView dynamicGridView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.C = z16;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return z16;
    }

    public static void g(DynamicGridView dynamicGridView) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.getClass();
        SnsMethodCalculate.markStartTimeMs("updateEnableState", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.setEnabled((dynamicGridView.C || dynamicGridView.D) ? false : true);
        SnsMethodCalculate.markEndTimeMs("updateEnableState", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    private i getAdapterInterface() {
        SnsMethodCalculate.markStartTimeMs("getAdapterInterface", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        i iVar = (i) getAdapter();
        SnsMethodCalculate.markEndTimeMs("getAdapterInterface", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return iVar;
    }

    private int getColumnCount() {
        SnsMethodCalculate.markStartTimeMs("getColumnCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        b bVar = (b) getAdapterInterface();
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getColumnCount", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("getColumnCount", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("getColumnCount", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return bVar.f285438h;
    }

    public static /* synthetic */ View h(DynamicGridView dynamicGridView) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        View view = dynamicGridView.P;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return view;
    }

    public static boolean t() {
        SnsMethodCalculate.markStartTimeMs("isPreLollipop", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markEndTimeMs("isPreLollipop", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A() {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView.A():void");
    }

    public final void B(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateNeighborViewsForId", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        List list = this.f160288u;
        ((ArrayList) list).clear();
        int iN = n(j16);
        for (int firstVisiblePosition = getFirstVisiblePosition(); firstVisiblePosition <= getLastVisiblePosition(); firstVisiblePosition++) {
            if (iN != firstVisiblePosition && ((h) getAdapterInterface()).f(firstVisiblePosition)) {
                ((ArrayList) list).add(Long.valueOf(m(firstVisiblePosition)));
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateNeighborViewsForId", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        super.dispatchDraw(canvas);
        BitmapDrawable bitmapDrawable = this.f160273d;
        if (bitmapDrawable != null) {
            bitmapDrawable.draw(canvas);
        }
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final void i(View view) {
        SnsMethodCalculate.markStartTimeMs("animateWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        ObjectAnimator objectAnimatorK = k(view);
        objectAnimatorK.setFloatValues(-2.0f, 2.0f);
        objectAnimatorK.start();
        ((LinkedList) this.B).add(objectAnimatorK);
        SnsMethodCalculate.markEndTimeMs("animateWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final void j(View view) {
        SnsMethodCalculate.markStartTimeMs("animateWobbleInverse", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        ObjectAnimator objectAnimatorK = k(view);
        objectAnimatorK.setFloatValues(2.0f, -2.0f);
        objectAnimatorK.start();
        ((LinkedList) this.B).add(objectAnimatorK);
        SnsMethodCalculate.markEndTimeMs("animateWobbleInverse", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final ObjectAnimator k(View view) {
        SnsMethodCalculate.markStartTimeMs("createBaseWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        t();
        view.setLayerType(1, null);
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setDuration(180L);
        objectAnimator.setRepeatMode(2);
        objectAnimator.setRepeatCount(-1);
        objectAnimator.setPropertyName("rotation");
        objectAnimator.setTarget(view);
        objectAnimator.addListener(new w(this, view));
        SnsMethodCalculate.markEndTimeMs("createBaseWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return objectAnimator;
    }

    public final AnimatorSet l(View view, float f16, float f17, float f18, float f19) {
        SnsMethodCalculate.markStartTimeMs("createTranslationAnimations", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f16, f17);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", f18, f19);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        SnsMethodCalculate.markEndTimeMs("createTranslationAnimations", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return animatorSet;
    }

    public final long m(int i16) {
        SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        long itemId = getAdapter().getItemId(i16);
        SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return itemId;
    }

    public int n(long j16) {
        SnsMethodCalculate.markStartTimeMs("getPositionForID", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        View viewO = o(j16);
        if (viewO == null) {
            SnsMethodCalculate.markEndTimeMs("getPositionForID", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            return -1;
        }
        int positionForView = getPositionForView(viewO);
        SnsMethodCalculate.markEndTimeMs("getPositionForID", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return positionForView;
    }

    public View o(long j16) {
        SnsMethodCalculate.markStartTimeMs("getViewForId", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        int firstVisiblePosition = getFirstVisiblePosition();
        ListAdapter adapter = getAdapter();
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (adapter.getItemId(firstVisiblePosition + i16) == j16) {
                SnsMethodCalculate.markEndTimeMs("getViewForId", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                return childAt;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getViewForId", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return null;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        m2.j("DynamicGridView", "onInterceptTouchEvent " + motionEvent.getAction() + " " + zOnInterceptTouchEvent, null);
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return zOnInterceptTouchEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        e0 e0Var;
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        if (this.Q) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            return zOnTouchEvent;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f160291x);
        m2.j("DynamicGridView", "onTouchEvent " + motionEvent.getAction(), null);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.T = motionEvent.getX();
            this.U = motionEvent.getY();
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            SnsMethodCalculate.markStartTimeMs("findChildViewPosUnderWithoutTranslation", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
            int childCount = getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    SnsMethodCalculate.markEndTimeMs("findChildViewPosUnderWithoutTranslation", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
                    childCount = -1;
                    break;
                }
                if (t.a(getChildAt(childCount), x16, y16)) {
                    SnsMethodCalculate.markEndTimeMs("findChildViewPosUnderWithoutTranslation", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
                    break;
                }
                childCount--;
            }
            this.S = childCount;
            m2.j("DynamicGridView", "onTouchEvent " + motionEvent.getAction() + ",downPos " + this.S, null);
            if (!this.C && this.S >= 0) {
                h0 h0Var = this.R;
                h0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("startDetectLongPress", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$MyHandler");
                SnsMethodCalculate.markStartTimeMs("stopDetectLongPress", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$MyHandler");
                h0Var.removeMessages(1);
                SnsMethodCalculate.markEndTimeMs("stopDetectLongPress", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$MyHandler");
                h0Var.sendEmptyMessageDelayed(1, 300L);
                SnsMethodCalculate.markEndTimeMs("startDetectLongPress", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$MyHandler");
            }
            this.f160285r = -1;
            this.f160286s = -1;
            this.f160282p = (int) motionEvent.getX();
            this.f160284q = (int) motionEvent.getY();
            this.V = motionEvent.getRawX();
            this.W = motionEvent.getRawY();
            this.f160291x = motionEvent.getPointerId(0);
            if (this.A && isEnabled()) {
                layoutChildren();
                w(pointToPosition(this.f160282p, this.f160284q));
            } else if (!isEnabled()) {
                SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                return false;
            }
        } else if (action == 1) {
            A();
            if (this.L && (e0Var = this.N) != null) {
                SnsMethodCalculate.markStartTimeMs("getTransitions", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$DynamicGridModification");
                List list = e0Var.f285448a;
                Collections.reverse(list);
                SnsMethodCalculate.markEndTimeMs("getTransitions", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$DynamicGridModification");
                if (!list.isEmpty()) {
                    this.M.push(this.N);
                    this.N = new e0();
                }
            }
        } else if (action == 2) {
            this.T = motionEvent.getX();
            this.U = motionEvent.getY();
            if (this.f160290w && this.f160291x != -1 && iFindPointerIndex != -1) {
                if (this.f160286s != -1 || this.f160285r != -1) {
                    if (this.V > 0.0f && this.W > 0.0f) {
                        this.f160280n = motionEvent.getRawX() - this.V;
                        this.f160281o = motionEvent.getRawY() - this.W;
                    }
                    this.f160285r = (int) motionEvent.getY(iFindPointerIndex);
                    int x17 = (int) motionEvent.getX(iFindPointerIndex);
                    this.f160286s = x17;
                    int i16 = this.f160285r - this.f160284q;
                    int i17 = x17 - this.f160282p;
                    Rect rect = this.f160274e;
                    Rect rect2 = this.f160276g;
                    rect.offsetTo(rect2.left + i17 + this.f160279m, rect2.top + i16 + this.f160278i);
                    BitmapDrawable bitmapDrawable = this.f160273d;
                    if (bitmapDrawable != null) {
                        bitmapDrawable.setBounds(this.f160274e);
                    }
                    invalidate();
                    p();
                    this.f160292y = false;
                    q();
                    if (this.I != null) {
                        Rect rect3 = new Rect(this.f160277h);
                        rect3.offset((int) this.f160280n, (int) this.f160281o);
                        motionEvent.getRawY();
                        k kVar = (k) this.I;
                        kVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("onDragging", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
                        boolean zA = kVar.a(rect3);
                        s sVar = kVar.f285473b;
                        if (zA) {
                            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
                            sVar.getClass();
                            SnsMethodCalculate.markStartTimeMs("highlightDelArea", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
                            sVar.f285490f.setBackgroundColor(Color.parseColor("#ce3c39"));
                            sVar.f285491g.setImageResource(R.raw.sns_img_highlight_delete);
                            sVar.f285492h.setText(R.string.jcg);
                            SnsMethodCalculate.markEndTimeMs("highlightDelArea", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
                            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
                        } else {
                            s.b(sVar);
                        }
                        SnsMethodCalculate.markEndTimeMs("onDragging", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
                    }
                    SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                    return false;
                }
                this.f160285r = (int) motionEvent.getY(iFindPointerIndex);
                int x18 = (int) motionEvent.getX(iFindPointerIndex);
                this.f160286s = x18;
                this.f160282p = x18;
                this.f160284q = this.f160285r;
            }
        } else if (action == 3) {
            z();
            A();
        } else if (action == 6 && motionEvent.getPointerId((motionEvent.getAction() & 65280) >> 8) == this.f160291x) {
            A();
        }
        boolean zOnTouchEvent2 = super.onTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return zOnTouchEvent2;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView.p():void");
    }

    public final void q() {
        SnsMethodCalculate.markStartTimeMs("handleMobileCellScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        Rect rect = this.f160274e;
        SnsMethodCalculate.markStartTimeMs("handleMobileCellScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        int iComputeVerticalScrollOffset = computeVerticalScrollOffset();
        int height = getHeight();
        int iComputeVerticalScrollExtent = computeVerticalScrollExtent();
        int iComputeVerticalScrollRange = computeVerticalScrollRange();
        int i16 = rect.top;
        int iHeight = rect.height();
        boolean z16 = true;
        if (i16 <= 0 && iComputeVerticalScrollOffset > 0) {
            smoothScrollBy(-this.f160293z, 0);
            SnsMethodCalculate.markEndTimeMs("handleMobileCellScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        } else if (i16 + iHeight < height || iComputeVerticalScrollOffset + iComputeVerticalScrollExtent >= iComputeVerticalScrollRange) {
            SnsMethodCalculate.markEndTimeMs("handleMobileCellScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            z16 = false;
        } else {
            smoothScrollBy(this.f160293z, 0);
            SnsMethodCalculate.markEndTimeMs("handleMobileCellScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        }
        this.f160292y = z16;
        SnsMethodCalculate.markEndTimeMs("handleMobileCellScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void r(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        super.setOnScrollListener(this.f160283p0);
        this.f160293z = (int) ((context.getResources().getDisplayMetrics().density * 8.0f) + 0.5f);
        this.f160287t = getResources().getDimensionPixelSize(R.dimen.f37117tx);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final boolean s() {
        SnsMethodCalculate.markStartTimeMs("isPostHoneycomb", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markEndTimeMs("isPostHoneycomb", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return true;
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter adapter) {
        SnsMethodCalculate.markStartTimeMs("setAdapter", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        setAdapter((ListAdapter) adapter);
        SnsMethodCalculate.markEndTimeMs("setAdapter", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setEditModeEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEditModeEnabled", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.F = z16;
        SnsMethodCalculate.markEndTimeMs("setEditModeEnabled", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setNeedBanTouch(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setNeedBanTouch", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.Q = z16;
        SnsMethodCalculate.markEndTimeMs("setNeedBanTouch", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setOnDragListener(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("setOnDragListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.I = i0Var;
        SnsMethodCalculate.markEndTimeMs("setOnDragListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setOnDropListener(j0 j0Var) {
        SnsMethodCalculate.markStartTimeMs("setOnDropListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.H = j0Var;
        SnsMethodCalculate.markEndTimeMs("setOnDropListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setOnEditModeChangeListener(k0 k0Var) {
        SnsMethodCalculate.markStartTimeMs("setOnEditModeChangeListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markEndTimeMs("setOnEditModeChangeListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.f160272J = onItemClickListener;
        super.setOnItemClickListener(this.K);
        SnsMethodCalculate.markEndTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        SnsMethodCalculate.markStartTimeMs("setOnScrollListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.G = onScrollListener;
        SnsMethodCalculate.markEndTimeMs("setOnScrollListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setOnSelectedItemBitmapCreationListener(l0 l0Var) {
        SnsMethodCalculate.markStartTimeMs("setOnSelectedItemBitmapCreationListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markEndTimeMs("setOnSelectedItemBitmapCreationListener", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setUndoSupportEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setUndoSupportEnabled", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        if (this.L != z16) {
            if (z16) {
                this.M = new Stack();
            } else {
                this.M = null;
            }
        }
        this.L = z16;
        SnsMethodCalculate.markEndTimeMs("setUndoSupportEnabled", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public void setWobbleInEditMode(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setWobbleInEditMode", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.E = z16;
        SnsMethodCalculate.markEndTimeMs("setWobbleInEditMode", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final void u(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("reorderElements", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        i0 i0Var = this.I;
        if (i0Var != null) {
            ((k) i0Var).getClass();
            SnsMethodCalculate.markStartTimeMs("onDragPositionsChanged", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
            SnsMethodCalculate.markEndTimeMs("onDragPositionsChanged", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
        }
        h hVar = (h) getAdapterInterface();
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("reorderItems", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        SnsMethodCalculate.markStartTimeMs("reorderItems", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        if (i17 < hVar.getCount()) {
            ArrayList arrayList = hVar.f285437g;
            SnsMethodCalculate.markStartTimeMs("reorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
            arrayList.add(i17, arrayList.remove(i16));
            SnsMethodCalculate.markEndTimeMs("reorder", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridUtils");
            hVar.notifyDataSetChanged();
        }
        SnsMethodCalculate.markEndTimeMs("reorderItems", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        d dVar = hVar.f285468r;
        if (dVar != null) {
            dVar.a(hVar.k(i16), hVar.k(i17));
        }
        SnsMethodCalculate.markEndTimeMs("reorderItems", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("reorderElements", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final void v(View view) {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        m2.j("DynamicGridView", "reseting", null);
        ((ArrayList) this.f160288u).clear();
        this.f160289v = -1L;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "reset", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "reset", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f160273d = null;
        s();
        if (this.E) {
            if (this.A) {
                SnsMethodCalculate.markStartTimeMs("restartWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                y(false);
                x();
                SnsMethodCalculate.markEndTimeMs("restartWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            } else {
                y(true);
            }
        }
        for (int i16 = 0; i16 < getLastVisiblePosition() - getFirstVisiblePosition(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "reset", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(childAt, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "reset", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        invalidate();
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final boolean w(int i16) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("startDragAtPosition", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        h hVar = (h) getAdapterInterface();
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("canDrag", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        if (i16 < hVar.j()) {
            SnsMethodCalculate.markEndTimeMs("canDrag", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            z16 = false;
        } else if (hVar.f285465o) {
            z16 = i16 != hVar.getCount() - 1;
            SnsMethodCalculate.markEndTimeMs("canDrag", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        } else {
            SnsMethodCalculate.markStartTimeMs("canDrag", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
            SnsMethodCalculate.markEndTimeMs("canDrag", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
            SnsMethodCalculate.markEndTimeMs("canDrag", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
            z16 = true;
        }
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("startDragAtPosition", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            return false;
        }
        this.f160278i = 0;
        this.f160279m = 0;
        this.f160280n = 0.0f;
        this.f160281o = 0.0f;
        View childAt = getChildAt(i16 - getFirstVisiblePosition());
        if (childAt == null) {
            SnsMethodCalculate.markEndTimeMs("startDragAtPosition", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            return false;
        }
        this.f160289v = getAdapter().getItemId(i16);
        m2.j("DynamicGridView", "startDragAtPosition: view pos=%d, mMobileItemId=%s", Integer.valueOf(i16), Long.valueOf(this.f160289v));
        SnsMethodCalculate.markStartTimeMs("getAndAddHoverView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        int width = childAt.getWidth();
        int height = childAt.getHeight();
        int top = childAt.getTop();
        int left = childAt.getLeft();
        SnsMethodCalculate.markStartTimeMs("getBitmapFromView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        int width2 = childAt.getWidth();
        int height2 = childAt.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(height2));
        arrayList.add(Integer.valueOf(width2));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "getBitmapFromView", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "getBitmapFromView", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        childAt.draw(new Canvas(bitmapCreateBitmap));
        SnsMethodCalculate.markEndTimeMs("getBitmapFromView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapCreateBitmap);
        this.f160275f = new Rect(left, top, left + width, top + height);
        Rect rect = this.f160275f;
        int i17 = (int) (width * 0.05f);
        int i18 = (int) (height * 0.05f);
        this.f160274e = new Rect(rect.left - i17, rect.top - i18, rect.right + i17, rect.bottom + i18);
        this.f160276g = new Rect(this.f160274e);
        bitmapDrawable.setBounds(this.f160275f);
        Rect rectQ = ah0.v.q(childAt);
        this.f160277h = rectQ;
        m2.j("DynamicGridView", "getAndAddHoverView: mDraggingViewOriginBounds:%s", rectQ);
        SnsMethodCalculate.markEndTimeMs("getAndAddHoverView", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        this.f160273d = bitmapDrawable;
        SnsMethodCalculate.markStartTimeMs("animateBounds", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f160273d, "bounds", new x(this), this.f160274e);
        objectAnimatorOfObject.addUpdateListener(new y(this));
        objectAnimatorOfObject.addListener(new z(this));
        objectAnimatorOfObject.setDuration(10L);
        objectAnimatorOfObject.start();
        SnsMethodCalculate.markEndTimeMs("animateBounds", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        s();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "startDragAtPosition", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        childAt.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(childAt, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView", "startDragAtPosition", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        B(this.f160289v);
        i0 i0Var = this.I;
        if (i0Var != null) {
            k kVar = (k) i0Var;
            kVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onDragStarted", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
            m2.j("DynamicGrid", "drag started at position " + i16, null);
            DynamicGridView dynamicGridView = kVar.f285472a;
            float elevation = dynamicGridView.getElevation();
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            s sVar = kVar.f285473b;
            sVar.f285489e = elevation;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            dynamicGridView.setElevation(100.0f);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            SnsMethodCalculate.markStartTimeMs("animateShowDelArea", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            View view = sVar.f285490f;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "animateShowDelArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridPreviewImgView", "animateShowDelArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(sVar.f285490f, "translationY", r8.getHeight(), 0.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
            SnsMethodCalculate.markEndTimeMs("animateShowDelArea", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView");
            s.a(sVar);
            SnsMethodCalculate.markEndTimeMs("onDragStarted", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$1");
        }
        SnsMethodCalculate.markEndTimeMs("startDragAtPosition", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        return true;
    }

    public final void x() {
        Boolean bool;
        SnsMethodCalculate.markStartTimeMs("startWobbleAnimation", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null && (bool = Boolean.TRUE) != childAt.getTag(R.id.cxa)) {
                if (i16 % 2 == 0) {
                    i(childAt);
                } else {
                    j(childAt);
                }
                childAt.setTag(R.id.cxa, bool);
            }
        }
        SnsMethodCalculate.markEndTimeMs("startWobbleAnimation", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final void y(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("stopWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        List list = this.B;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).cancel();
        }
        list.clear();
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                if (z16) {
                    childAt.setRotation(0.0f);
                }
                childAt.setTag(R.id.cxa, Boolean.FALSE);
            }
        }
        SnsMethodCalculate.markEndTimeMs("stopWobble", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public final void z() {
        SnsMethodCalculate.markStartTimeMs("touchEventsCancelled", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        View viewO = o(this.f160289v);
        if (viewO == null) {
            SnsMethodCalculate.markEndTimeMs("touchEventsCancelled", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            return;
        }
        if (this.f160290w) {
            v(viewO);
        }
        this.f160290w = false;
        this.f160292y = false;
        this.f160291x = -1;
        SnsMethodCalculate.markEndTimeMs("touchEventsCancelled", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public void setAdapter(ListAdapter listAdapter) {
        SnsMethodCalculate.markStartTimeMs("setAdapter", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        super.setAdapter(listAdapter);
        SnsMethodCalculate.markEndTimeMs("setAdapter", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
    }

    public DynamicGridView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f160278i = 0;
        this.f160279m = 0;
        this.f160280n = 0.0f;
        this.f160281o = 0.0f;
        this.f160282p = -1;
        this.f160284q = -1;
        this.f160285r = -1;
        this.f160286s = -1;
        this.f160288u = new ArrayList();
        this.f160289v = -1L;
        this.f160290w = false;
        this.f160291x = -1;
        this.f160293z = 0;
        this.A = false;
        this.B = new LinkedList();
        this.E = true;
        this.F = true;
        this.K = new v(this);
        this.Q = false;
        this.R = new h0(this, null);
        this.S = -1;
        this.V = 0.0f;
        this.W = 0.0f;
        this.f160283p0 = new u(this);
        r(context);
    }
}
