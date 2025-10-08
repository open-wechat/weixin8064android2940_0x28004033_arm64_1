package o91;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.q1;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.wj;
import g4.a1;
import g4.o1;
import ib1.j0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import lb1.l0;
import lb1.z3;
import wd1.j2;
import wt0.q0;

/* loaded from: classes8.dex */
public class c0 extends s35.h implements a41.d {
    public Button A;
    public Button B;
    public TextView C;
    public TextView D;
    public TextView E;
    public LinearLayout F;
    public RecyclerView G;
    public TextView H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public LinearLayout f317376J;
    public l0 K;
    public wd1.s L;
    public String M;
    public String N;
    public ArrayList P;
    public di5.l Q;
    public di5.a R;
    public di5.a S;
    public di5.a T;
    public di5.a U;
    public di5.a V;
    public di5.l W;

    /* renamed from: p0, reason: collision with root package name */
    public final int f317377p0;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.y f317378w;

    /* renamed from: x, reason: collision with root package name */
    public RelativeLayout f317379x;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f317380y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f317381z;

    /* JADX WARN: Illegal instructions before constructor call */
    public c0(com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(component, "component");
        Context context = component.getContext();
        super(context == null ? a3.f181960a : context);
        this.f317378w = component;
        this.P = new ArrayList();
        this.Q = m.f317409d;
        this.R = s.f317415d;
        this.S = o.f317411d;
        this.T = t.f317416d;
        this.U = n.f317410d;
        this.V = u.f317417d;
        this.W = v.f317418d;
        Context context2 = getContext();
        Object obj = u3.j.f369215a;
        this.f317377p0 = u3.f.a(context2, R.color.aaw);
        LayoutInflater.from(getContext()).inflate(R.layout.f44125et, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        wj.c(viewFindViewById);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.lzo);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f44124es, (ViewGroup) relativeLayout, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(3, R.id.lzp);
        layoutParams2.addRule(12);
        relativeLayout.addView(viewInflate);
        this.f317379x = relativeLayout;
        Context context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        RelativeLayout relativeLayout2 = this.f317379x;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById2 = relativeLayout2.findViewById(R.id.oud);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.L = new wd1.s(context3, viewFindViewById2);
        RelativeLayout relativeLayout3 = this.f317379x;
        if (relativeLayout3 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        relativeLayout3.getViewTreeObserver().addOnPreDrawListener(new j(relativeLayout3, this));
        findViewById(R.id.ghp).setOnClickListener(new p(this));
        RelativeLayout relativeLayout4 = this.f317379x;
        if (relativeLayout4 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById3 = relativeLayout4.findViewById(R.id.lzs);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f317380y = (ImageView) viewFindViewById3;
        RelativeLayout relativeLayout5 = this.f317379x;
        if (relativeLayout5 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById4 = relativeLayout5.findViewById(R.id.lzw);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f317381z = (TextView) viewFindViewById4;
        RelativeLayout relativeLayout6 = this.f317379x;
        if (relativeLayout6 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById5 = relativeLayout6.findViewById(R.id.lzn);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.B = (Button) viewFindViewById5;
        RelativeLayout relativeLayout7 = this.f317379x;
        if (relativeLayout7 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById6 = relativeLayout7.findViewById(R.id.lzx);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        Button button = (Button) viewFindViewById6;
        this.A = button;
        oj.p0(button.getPaint());
        RelativeLayout relativeLayout8 = this.f317379x;
        if (relativeLayout8 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById7 = relativeLayout8.findViewById(R.id.lzq);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.C = (TextView) viewFindViewById7;
        RelativeLayout relativeLayout9 = this.f317379x;
        if (relativeLayout9 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById8 = relativeLayout9.findViewById(R.id.mwy);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.D = (TextView) viewFindViewById8;
        RelativeLayout relativeLayout10 = this.f317379x;
        if (relativeLayout10 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById9 = relativeLayout10.findViewById(R.id.lzp);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.F = (LinearLayout) viewFindViewById9;
        RelativeLayout relativeLayout11 = this.f317379x;
        if (relativeLayout11 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById10 = relativeLayout11.findViewById(R.id.lzm);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.E = (TextView) viewFindViewById10;
        RelativeLayout relativeLayout12 = this.f317379x;
        if (relativeLayout12 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById11 = relativeLayout12.findViewById(R.id.lzy);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById11;
        this.G = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RelativeLayout relativeLayout13 = this.f317379x;
        if (relativeLayout13 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById12 = relativeLayout13.findViewById(R.id.lzt);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.I = viewFindViewById12;
        RelativeLayout relativeLayout14 = this.f317379x;
        if (relativeLayout14 == null) {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
        View viewFindViewById13 = relativeLayout14.findViewById(R.id.lzr);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.H = (TextView) viewFindViewById13;
        Button button2 = this.A;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("mBtnAccept");
            throw null;
        }
        button2.setOnClickListener(new q(this));
        Button button3 = this.B;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("mBtnReject");
            throw null;
        }
        button3.setOnClickListener(new r(this));
        RecyclerView recyclerView2 = this.G;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("mRecyclerView");
            throw null;
        }
        recyclerView2.setItemAnimator(null);
        View viewFindViewById14 = findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f317376J = (LinearLayout) viewFindViewById14;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchConfigurationChanged(Configuration configuration) {
        super.dispatchConfigurationChanged(configuration);
        RelativeLayout relativeLayout = this.f317379x;
        if (relativeLayout != null) {
            relativeLayout.addOnLayoutChangeListener(new l(this));
        } else {
            kotlin.jvm.internal.o.o("mRootView");
            throw null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this)) {
            if ((keyEvent != null && 4 == keyEvent.getKeyCode()) && (keyDispatcherState = getKeyDispatcherState()) != null) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    keyDispatcherState.startTracking(keyEvent, this);
                    return true;
                }
                if (1 == keyEvent.getAction() && !keyEvent.isCanceled() && keyDispatcherState.isTracking(keyEvent)) {
                    getOnCancel().invoke();
                    o(this.f317378w);
                    return true;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public String getAppBrandName() {
        return this.M;
    }

    public String getIconUrl() {
        return this.N;
    }

    public di5.l getOnAccept() {
        return this.Q;
    }

    public di5.a getOnAddPhoneNumber() {
        return this.U;
    }

    public di5.a getOnCancel() {
        return this.S;
    }

    public di5.a getOnDeny() {
        return this.R;
    }

    public di5.a getOnExplain() {
        return this.T;
    }

    public di5.a getOnManagePhoneNumber() {
        return this.V;
    }

    public di5.l getOnPhoneItemSelect() {
        return this.W;
    }

    public ArrayList<PhoneItem> getPhoneItems() {
        return this.P;
    }

    @Override // a41.d
    public void j(boolean z16) {
        ImageView imageView = (ImageView) findViewById(R.id.lzz);
        imageView.setVisibility(z16 ? 0 : 8);
        if (!z16) {
            imageView.setOnClickListener(null);
            return;
        }
        Context context = getContext();
        Context context2 = getContext();
        Object obj = u3.j.f369215a;
        imageView.setImageDrawable(gk.e(context, R.raw.icon_info, u3.f.a(context2, R.color.BW_0_Alpha_0_3)));
        imageView.setOnClickListener(new b0(this));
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
        Context context = component.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (viewGroup = (ViewGroup) activity.findViewById(android.R.id.content)) != null) {
            viewGroup.addView(this, new ViewGroup.LayoutParams(-1, -1));
        }
        bringToFront();
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        getViewTreeObserver().addOnPreDrawListener(new z(this, component));
        boolean z16 = !oj.C();
        int i16 = this.f317377p0;
        F(i16, z16, true);
        setBackgroundColor(i16);
        Context context2 = this.f317378w.getContext();
        AppBrandUI appBrandUI = context2 instanceof AppBrandUI ? (AppBrandUI) context2 : null;
        if (appBrandUI != null) {
            AppBrandContainerFragmentActivity.U6(appBrandUI, i16);
        }
    }

    @Override // ib1.i0
    public void o(com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(component, "component");
        animate().cancel();
        animate().translationY(getMeasuredHeight()).setDuration(300L).withEndAction(new k(this)).start();
    }

    @Override // a41.d
    public void setAppBrandName(String str) {
        this.M = str;
        TextView textView = this.f317381z;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mNameTv");
            throw null;
        }
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    @Override // a41.d
    public void setDialogApplyWording(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        TextView textView = this.E;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mApplyWordingTv");
            throw null;
        }
        textView.setVisibility(wording.length() > 0 ? 0 : 8);
        TextView textView2 = this.E;
        if (textView2 != null) {
            textView2.setText(wording);
        } else {
            kotlin.jvm.internal.o.o("mApplyWordingTv");
            throw null;
        }
    }

    @Override // a41.d
    public void setDialogRequestDesc(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        if (wording.length() > 0) {
            TextView textView = this.C;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mRequestDescTv");
                throw null;
            }
            textView.setText(wording);
            TextView textView2 = this.C;
            if (textView2 != null) {
                textView2.setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("mRequestDescTv");
                throw null;
            }
        }
    }

    @Override // a41.d
    public void setDialogSubDesc(String desc) {
        kotlin.jvm.internal.o.g(desc, "desc");
        if (desc.length() > 0) {
            TextView textView = this.D;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mSimpleDetailDescTv");
                throw null;
            }
            textView.setText(desc);
            TextView textView2 = this.D;
            if (textView2 != null) {
                textView2.setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("mSimpleDetailDescTv");
                throw null;
            }
        }
    }

    @Override // wd1.e2
    public void setIExternalToolsHelper(q1 q1Var) {
        wd1.s sVar = this.L;
        if (sVar != null) {
            sVar.f390742m = q1Var;
        } else {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
    }

    @Override // a41.d
    public void setIconUrl(String str) {
        this.N = str;
        wt0.b bVar = wt0.d0.f417016a;
        ImageView imageView = this.f317380y;
        if (imageView != null) {
            bVar.a(imageView, getIconUrl(), R.drawable.cbh, q0.f417042d);
        } else {
            kotlin.jvm.internal.o.o("mIconIv");
            throw null;
        }
    }

    @Override // a41.d
    public void setOnAccept(di5.l value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.Q = value;
        Button button = this.A;
        if (button == null) {
            kotlin.jvm.internal.o.o("mBtnAccept");
            throw null;
        }
        CharSequence text = button.getText();
        if (text == null || text.length() == 0) {
            Button button2 = this.A;
            if (button2 != null) {
                button2.setText(getContext().getResources().getString(R.string.a4f));
            } else {
                kotlin.jvm.internal.o.o("mBtnAccept");
                throw null;
            }
        }
    }

    @Override // a41.d
    public void setOnAddPhoneNumber(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.U = aVar;
    }

    @Override // a41.d
    public void setOnCancel(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.S = aVar;
    }

    @Override // a41.d
    public void setOnDeny(di5.a value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.R = value;
        Button button = this.B;
        if (button == null) {
            kotlin.jvm.internal.o.o("mBtnReject");
            throw null;
        }
        CharSequence text = button.getText();
        if (text == null || text.length() == 0) {
            Button button2 = this.B;
            if (button2 != null) {
                button2.setText(getContext().getResources().getString(R.string.a4j));
            } else {
                kotlin.jvm.internal.o.o("mBtnReject");
                throw null;
            }
        }
    }

    @Override // a41.d
    public void setOnExplain(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.T = aVar;
    }

    @Override // a41.d
    public void setOnManagePhoneNumber(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.V = aVar;
    }

    @Override // a41.d
    public void setOnPhoneItemSelect(di5.l value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.W = value;
        Button button = this.A;
        if (button == null) {
            kotlin.jvm.internal.o.o("mBtnAccept");
            throw null;
        }
        CharSequence text = button.getText();
        if (text == null || text.length() == 0) {
            Button button2 = this.A;
            if (button2 != null) {
                button2.setText(getContext().getResources().getString(R.string.a4f));
            } else {
                kotlin.jvm.internal.o.o("mBtnAccept");
                throw null;
            }
        }
    }

    @Override // a41.d
    public void setPhoneItems(ArrayList<PhoneItem> value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.P = value;
        this.f317378w.p(new y(this));
    }

    @Override // wd1.e2
    public void setUserAgreementCheckBoxWording(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        wd1.s sVar = this.L;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
        sVar.setUserAgreementCheckBoxWording(wording);
        LinearLayout linearLayout = this.f317376J;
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
        wd1.s sVar = this.L;
        if (sVar != null) {
            sVar.f390744o = j2Var;
        } else {
            kotlin.jvm.internal.o.o("userAgreementComponent");
            throw null;
        }
    }

    @Override // a41.d
    public ib1.i0 z(com.tencent.mm.plugin.appbrand.y component, String appId, lb1.j2 j2Var, PhoneItem phoneItem, lb1.f0 f0Var) {
        nb1.g gVarE0;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(phoneItem, "phoneItem");
        AppBrandRuntime runtime = component.getRuntime();
        if (runtime == null || (gVarE0 = runtime.k0()) == null) {
            gVarE0 = component.e0();
            kotlin.jvm.internal.o.d(gVarE0);
        }
        nb1.g gVar = gVarE0;
        int iC = k2.c(getContext()) + lk.a(getContext(), 250);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new z3(context, iC, gVar, appId, j2Var, phoneItem, f0Var);
    }
}
