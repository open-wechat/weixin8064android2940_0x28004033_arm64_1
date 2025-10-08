package o91;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.q1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.ui.MaxHeightRecyclerView;
import com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.wj;
import g4.a1;
import g4.o1;
import ib1.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import wd1.h1;
import wd1.i1;
import wd1.j1;
import wd1.j2;
import wd1.r1;
import wt0.q0;

/* loaded from: classes8.dex */
public final class i extends s35.h implements kb1.z {
    public wd1.s A;
    public kb1.y B;
    public MotionEvent C;
    public TextView D;
    public String E;
    public TextView F;
    public String G;
    public TextView H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f317394J;
    public String K;
    public ImageView L;
    public String M;
    public String N;
    public LinearLayout P;
    public final List Q;
    public r1 R;
    public View S;
    public i1 T;
    public ImageView U;
    public TextView V;
    public Button W;

    /* renamed from: p0, reason: collision with root package name */
    public Button f317395p0;

    /* renamed from: w, reason: collision with root package name */
    public final int f317396w;

    /* renamed from: x, reason: collision with root package name */
    public MaxHeightRecyclerView f317397x;

    /* renamed from: x0, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.y f317398x0;

    /* renamed from: y, reason: collision with root package name */
    public RelativeLayout f317399y;

    /* renamed from: z, reason: collision with root package name */
    public LinearLayout f317400z;

    /* JADX WARN: Illegal instructions before constructor call */
    public i(com.tencent.mm.plugin.appbrand.y component, kb1.y listener) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(listener, "listener");
        Context context = component.getContext();
        super(context == null ? a3.f181960a : context);
        Context context2 = getContext();
        Object obj = u3.j.f369215a;
        this.f317396w = u3.f.a(context2, R.color.aaw);
        this.B = listener;
        this.N = "";
        ArrayList arrayList = new ArrayList();
        this.Q = arrayList;
        LayoutInflater.from(getContext()).inflate(R.layout.f44125et, (ViewGroup) this, true);
        Context context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        View viewFindViewById = findViewById(R.id.oud);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.A = new wd1.s(context3, viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        wj.c(viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.lzz);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.U = (ImageView) viewFindViewById3;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.lzo);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f44124es, (ViewGroup) relativeLayout, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(3, R.id.lzp);
        layoutParams2.addRule(12);
        relativeLayout.addView(viewInflate);
        this.f317399y = relativeLayout;
        relativeLayout.getViewTreeObserver().addOnPreDrawListener(new a(relativeLayout, this));
        findViewById(R.id.ghp).setOnClickListener(new d(this));
        View viewFindViewById4 = findViewById(R.id.lzw);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.D = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.lzq);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.F = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.mwy);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.H = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.lzm);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f317394J = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.lzs);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.L = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.lzp);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.P = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.lzy);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) viewFindViewById10;
        this.f317397x = maxHeightRecyclerView;
        maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        r1 r1Var = new r1(arrayList);
        this.R = r1Var;
        MaxHeightRecyclerView maxHeightRecyclerView2 = this.f317397x;
        if (maxHeightRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        maxHeightRecyclerView2.setAdapter(r1Var);
        MaxHeightRecyclerView maxHeightRecyclerView3 = this.f317397x;
        if (maxHeightRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        maxHeightRecyclerView3.setItemAnimator(null);
        View viewFindViewById11 = findViewById(R.id.lzt);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.S = viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.lzr);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.V = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.lzn);
        ((Button) viewFindViewById13).setOnClickListener(new e(this));
        kotlin.jvm.internal.o.f(viewFindViewById13, "also(...)");
        this.W = (Button) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.lzx);
        ((Button) viewFindViewById14).setOnClickListener(new f(this));
        kotlin.jvm.internal.o.f(viewFindViewById14, "also(...)");
        Button button = (Button) viewFindViewById14;
        this.f317395p0 = button;
        oj.p0(button.getPaint());
        View viewFindViewById15 = findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f317400z = (LinearLayout) viewFindViewById15;
    }

    public static final ArrayList G(i iVar, boolean z16) {
        String str;
        String str2;
        iVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(iVar.N)) {
            r1 r1Var = iVar.R;
            if (r1Var == null) {
                kotlin.jvm.internal.o.o("mAdapter");
                throw null;
            }
            List<h1> list = r1Var.f390733d;
            if (list.size() == 1) {
                h1 h1Var = (h1) list.get(0);
                if (h1Var != null && (str2 = h1Var.f390664d) != null) {
                    arrayList.add(str2);
                }
            } else {
                for (h1 h1Var2 : list) {
                    if ((h1Var2 != null && h1Var2.f390666f == z16) && (str = h1Var2.f390664d) != null) {
                        arrayList.add(str);
                    }
                }
            }
        } else {
            arrayList.add(iVar.N);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h1 getSelectedItem() {
        r1 r1Var = this.R;
        if (r1Var == null) {
            kotlin.jvm.internal.o.o("mAdapter");
            throw null;
        }
        for (h1 h1Var : r1Var.f390733d) {
            boolean z16 = false;
            if (h1Var != null && h1Var.f390666f) {
                z16 = true;
            }
            if (z16) {
                return h1Var;
            }
        }
        return null;
    }

    public final void I() {
        kb1.y yVar = this.B;
        if (yVar != null) {
            kb1.y.b(yVar, 3, new ArrayList(), 0, false, 12, null);
        }
        com.tencent.mm.plugin.appbrand.y yVar2 = this.f317398x0;
        if (yVar2 != null) {
            o(yVar2);
        } else {
            kotlin.jvm.internal.o.o("component");
            throw null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchConfigurationChanged(Configuration configuration) {
        super.dispatchConfigurationChanged(configuration);
        RelativeLayout relativeLayout = this.f317399y;
        if (relativeLayout != null) {
            relativeLayout.addOnLayoutChangeListener(new c(this));
        } else {
            kotlin.jvm.internal.o.o("requestContainer");
            throw null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this)) {
            boolean z16 = false;
            if (keyEvent != null && 4 == keyEvent.getKeyCode()) {
                z16 = true;
            }
            if (z16 && (keyDispatcherState = getKeyDispatcherState()) != null) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    keyDispatcherState.startTracking(keyEvent, this);
                    return true;
                }
                if (1 == keyEvent.getAction() && !keyEvent.isCanceled() && keyDispatcherState.isTracking(keyEvent)) {
                    I();
                    return true;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.C = MotionEvent.obtain(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public String getAppBrandName() {
        return this.E;
    }

    public String getApplyWording() {
        return this.K;
    }

    public String getIconUrl() {
        return this.M;
    }

    public i1 getItemCheckedListener() {
        return this.T;
    }

    @Override // kb1.z
    public MotionEvent getLastPointerDownTouchEvent() {
        return this.C;
    }

    public final kb1.y getListener() {
        return this.B;
    }

    public String getRequestDesc() {
        return this.G;
    }

    public String getSimpleDetailDesc() {
        return this.I;
    }

    @Override // ib1.k0
    public j0 k(com.tencent.mm.plugin.appbrand.y component, String str, q1 q1Var) {
        kotlin.jvm.internal.o.g(component, "component");
        Context context = component.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        i0 i0Var = new i0(context);
        i0Var.setExplainContent(str);
        return i0Var;
    }

    @Override // ib1.i0
    public void l(com.tencent.mm.plugin.appbrand.y component) {
        ViewGroup viewGroup;
        kotlin.jvm.internal.o.g(component, "component");
        this.f317398x0 = component;
        Context context = component.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) != null) {
            viewGroup.addView(this, new ViewGroup.LayoutParams(-1, -1));
        }
        bringToFront();
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        getViewTreeObserver().addOnPreDrawListener(new g(this, component));
        boolean z16 = !oj.C();
        int i16 = this.f317396w;
        F(i16, z16, true);
        setBackgroundColor(i16);
        com.tencent.mm.plugin.appbrand.y yVar = this.f317398x0;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("component");
            throw null;
        }
        Context context2 = yVar.getContext();
        AppBrandUI appBrandUI = context2 instanceof AppBrandUI ? (AppBrandUI) context2 : null;
        if (appBrandUI != null) {
            AppBrandContainerFragmentActivity.U6(appBrandUI, i16);
        }
    }

    @Override // ib1.i0
    public void o(com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(component, "component");
        animate().cancel();
        animate().translationY(getMeasuredHeight()).setDuration(300L).withEndAction(new b(this)).start();
    }

    @Override // kb1.z
    public void s(boolean z16) {
        ImageView imageView = this.U;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mExplainIv");
            throw null;
        }
        imageView.setVisibility(z16 ? 0 : 8);
        ImageView imageView2 = this.U;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mExplainIv");
            throw null;
        }
        Context context = getContext();
        Context context2 = getContext();
        Object obj = u3.j.f369215a;
        imageView2.setImageDrawable(gk.e(context, R.raw.icon_info, u3.f.a(context2, R.color.BW_0_Alpha_0_3)));
    }

    @Override // kb1.z
    public void setAppBrandName(String str) {
        this.E = str;
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(str);
        } else {
            kotlin.jvm.internal.o.o("mNameTv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setApplyWording(String str) {
        this.K = str;
        TextView textView = this.f317394J;
        if (textView != null) {
            textView.setText(str);
        } else {
            kotlin.jvm.internal.o.o("mApplyWordingTv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setExplainOnClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.U;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        } else {
            kotlin.jvm.internal.o.o("mExplainIv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setFunctionButtonOnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.V;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        } else {
            kotlin.jvm.internal.o.o("funcTv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setFunctionButtonText(String str) {
        if (TextUtils.isEmpty(str)) {
            TextView textView = this.V;
            if (textView == null) {
                kotlin.jvm.internal.o.o("funcTv");
                throw null;
            }
            textView.setText("");
            TextView textView2 = this.V;
            if (textView2 != null) {
                textView2.setVisibility(4);
                return;
            } else {
                kotlin.jvm.internal.o.o("funcTv");
                throw null;
            }
        }
        TextView textView3 = this.V;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("funcTv");
            throw null;
        }
        textView3.setText(str);
        TextView textView4 = this.V;
        if (textView4 != null) {
            textView4.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("funcTv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setFunctionButtonTextColor(int i16) {
        TextView textView = this.V;
        if (textView != null) {
            textView.setTextColor(i16);
        } else {
            kotlin.jvm.internal.o.o("funcTv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setFunctionButtonVisibility(int i16) {
        TextView textView = this.V;
        if (textView != null) {
            textView.setVisibility(i16);
        } else {
            kotlin.jvm.internal.o.o("funcTv");
            throw null;
        }
    }

    @Override // wd1.e2
    public void setIExternalToolsHelper(q1 q1Var) {
        wd1.s sVar = this.A;
        if (sVar != null) {
            sVar.f390742m = q1Var;
        } else {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
    }

    @Override // kb1.z
    public void setIconUrl(String str) {
        this.M = str;
        wt0.b bVar = wt0.d0.f417016a;
        ImageView imageView = this.L;
        if (imageView != null) {
            bVar.a(imageView, getIconUrl(), R.drawable.cbh, q0.f417042d);
        } else {
            kotlin.jvm.internal.o.o("mIconIv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setItemCheckedListener(i1 i1Var) {
        this.T = i1Var;
        r1 r1Var = this.R;
        if (r1Var != null) {
            r1Var.f390734e = i1Var;
        } else {
            kotlin.jvm.internal.o.o("mAdapter");
            throw null;
        }
    }

    public final void setListener(kb1.y yVar) {
        this.B = yVar;
    }

    @Override // kb1.z
    public void setNegativeButtonText(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        Button button = this.W;
        if (button != null) {
            button.setText(str);
        } else {
            kotlin.jvm.internal.o.o("mBtnReject");
            throw null;
        }
    }

    @Override // kb1.z
    public void setOnListItemLongClickListener(j1 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        r1 r1Var = this.R;
        if (r1Var != null) {
            r1Var.f390735f = listener;
        } else {
            kotlin.jvm.internal.o.o("mAdapter");
            throw null;
        }
    }

    @Override // kb1.z
    public void setPositiveButtonText(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        Button button = this.f317395p0;
        if (button != null) {
            button.setText(str);
        } else {
            kotlin.jvm.internal.o.o("mBtnAccept");
            throw null;
        }
    }

    @Override // kb1.z
    public void setRequestDesc(String str) {
        this.G = str;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(str);
        } else {
            kotlin.jvm.internal.o.o("mDescTv");
            throw null;
        }
    }

    @Override // kb1.z
    public void setScope(String scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.N = scope;
    }

    @Override // kb1.z
    public void setSelectListItem(List<h1> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = this.Q;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(list);
        r1 r1Var = this.R;
        if (r1Var == null) {
            kotlin.jvm.internal.o.o("mAdapter");
            throw null;
        }
        r1Var.notifyDataSetChanged();
        LinearLayout linearLayout = this.P;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("mSelectListLayout");
            throw null;
        }
        linearLayout.setVisibility(0);
        String simpleDetailDesc = getSimpleDetailDesc();
        if (simpleDetailDesc == null || simpleDetailDesc.length() == 0) {
            TextView textView = this.H;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mSimpleDetailDescTv");
                throw null;
            }
            textView.setVisibility(8);
        }
        View view = this.S;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPageJsAuthorizePresenterUIView", "setSelectListItem", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPageJsAuthorizePresenterUIView", "setSelectListItem", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // kb1.z
    public void setSimpleDetailDesc(String str) {
        this.I = str;
        if (str == null || str.length() == 0) {
            return;
        }
        TextView textView = this.H;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mSimpleDetailDescTv");
            throw null;
        }
        textView.setText(str);
        TextView textView2 = this.H;
        if (textView2 != null) {
            textView2.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("mSimpleDetailDescTv");
            throw null;
        }
    }

    @Override // wd1.e2
    public void setUserAgreementCheckBoxWording(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        wd1.s sVar = this.A;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
        sVar.setUserAgreementCheckBoxWording(wording);
        LinearLayout linearLayout = this.f317400z;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("buttonGroup");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = s65.x.a(getContext(), 24.0f);
        layoutParams2.removeRule(12);
    }

    @Override // wd1.e2
    public void setUserAgreementCheckedAlertListener(j2 j2Var) {
        wd1.s sVar = this.A;
        if (sVar != null) {
            sVar.f390744o = j2Var;
        } else {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
    }
}
