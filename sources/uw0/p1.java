package uw0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wd1.b2;
import wd1.g2;

/* loaded from: classes13.dex */
public class p1 implements b2 {
    public final CheckBox A;
    public final TextView B;
    public final View C;
    public View D;
    public final List E;
    public boolean F;
    public Integer G;
    public g2 H;
    public final p0 I;

    /* renamed from: J */
    public di5.a f376351J;
    public boolean K;
    public o0 L;
    public String M;
    public String N;
    public String P;
    public boolean Q;
    public String R;
    public boolean S;
    public String T;
    public String U;
    public int V;
    public e1 W;
    public int X;

    /* renamed from: d */
    public final Context f376352d;

    /* renamed from: e */
    public final c1 f376353e;

    /* renamed from: f */
    public final d1 f376354f;

    /* renamed from: g */
    public final View f376355g;

    /* renamed from: h */
    public final FrameLayout f376356h;

    /* renamed from: i */
    public final ScrollView f376357i;

    /* renamed from: m */
    public final ImageView f376358m;

    /* renamed from: n */
    public final TextView f376359n;

    /* renamed from: o */
    public final TextView f376360o;

    /* renamed from: p */
    public final TextView f376361p;

    /* renamed from: q */
    public final TextView f376362q;

    /* renamed from: r */
    public final Button f376363r;

    /* renamed from: s */
    public final Button f376364s;

    /* renamed from: t */
    public final View f376365t;

    /* renamed from: u */
    public final FrameLayout f376366u;

    /* renamed from: v */
    public final View f376367v;

    /* renamed from: w */
    public final View f376368w;

    /* renamed from: x */
    public final TextView f376369x;

    /* renamed from: y */
    public final TextView f376370y;

    /* renamed from: z */
    public final View f376371z;

    public p1(Context context, List items, c1 c1Var, boolean z16, boolean z17, d1 d1Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(items, "items");
        this.f376352d = context;
        this.f376353e = c1Var;
        this.f376354f = d1Var;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cx_, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f376355g = viewInflate;
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        p0 p0Var = p0.f376347d;
        this.I = p0Var;
        this.M = "";
        this.N = "";
        this.P = "";
        this.Q = true;
        this.R = "";
        this.S = true;
        this.T = "";
        this.U = "";
        View viewFindViewById = viewInflate.findViewById(R.id.hia);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f376356h = frameLayout;
        View viewFindViewById2 = viewInflate.findViewById(R.id.mcm);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f376357i = (ScrollView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.h6y);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f376358m = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.e6);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f376359n = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.cu2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f376361p = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.o_1);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f376362q = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.a1p);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f376360o = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.cz6);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        Button button = (Button) viewFindViewById8;
        this.f376363r = button;
        View viewFindViewById9 = viewInflate.findViewById(R.id.czm);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        Button button2 = (Button) viewFindViewById9;
        this.f376364s = button2;
        View viewFindViewById10 = viewInflate.findViewById(R.id.m9j);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f376365t = viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.m9l);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.B = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.czz);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById12;
        this.f376366u = frameLayout2;
        View viewFindViewById13 = viewInflate.findViewById(R.id.czy);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f376367v = viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.bzv);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f376368w = viewFindViewById14;
        viewFindViewById14.setContentDescription(context.getString(R.string.im));
        View viewFindViewById15 = viewInflate.findViewById(R.id.sn);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f376369x = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.ki8);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.f376371z = viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R.id.sm);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.A = (CheckBox) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R.id.so);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById18;
        this.f376370y = textView;
        View viewFindViewById19 = viewInflate.findViewById(R.id.og4);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.C = viewFindViewById19;
        viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new h0(this));
        frameLayout2.getViewTreeObserver().addOnGlobalLayoutListener(new i0(this));
        arrayList.addAll(items);
        if (z16) {
            this.I = p0.f376348e;
            frameLayout.setVisibility(8);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById19, arrayList2.toArray(), "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$Listener;ZZLcom/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$ShowToastListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById19.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById19, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$Listener;ZZLcom/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog$ShowToastListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById19.setOnClickListener(new j0(this, items));
        } else if (z17) {
            this.I = p0.f376349f;
            Object obj = items.get(0);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestDialog.ItemWithVoice");
            a1 a1Var = (a1) obj;
            frameLayout.removeAllViews();
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setBackgroundColor(0);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.cxc, (ViewGroup) null);
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewInflate2.findViewById(R.id.ntc);
            mMSwitchBtn.setVisibility(0);
            mMSwitchBtn.setCheck(false);
            mMSwitchBtn.setSwitchListener(new g1(a1Var));
            WeImageView weImageView = (WeImageView) viewInflate2.findViewById(R.id.h63);
            weImageView.setVisibility(8);
            String str = a1Var.f376290e;
            if (!(str == null || str.length() == 0)) {
                weImageView.setVisibility(0);
                weImageView.setOnClickListener(new i1(a1Var, this));
            }
            ((TextView) viewInflate2.findViewById(R.id.cu2)).setText(context.getString(R.string.akl));
            j1 j1Var = new j1(this);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 56.0f, context.getResources().getDisplayMetrics());
            linearLayout.addView((View) j1Var.invoke());
            linearLayout.addView(viewInflate2, new ViewGroup.LayoutParams(-1, iApplyDimension));
            linearLayout.addView((View) j1Var.invoke());
            frameLayout.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        } else {
            this.I = p0Var;
            d(items);
        }
        button2.setOnClickListener(new k0(this));
        button.setOnClickListener(new l0(this));
        viewFindViewById16.setOnClickListener(new m0(this, items));
        textView.setOnClickListener(new n0(this));
        this.X = 2;
    }

    @Override // wd1.b2
    public boolean a() {
        if (!this.F) {
            return false;
        }
        l(false, new l1(this));
        this.F = false;
        return true;
    }

    public final void b(Context context) {
        boolean z16 = this.K;
        FrameLayout frameLayout = this.f376356h;
        if (!z16) {
            View view = this.D;
            if (view == null || frameLayout.indexOfChild(view) <= -1) {
                return;
            }
            frameLayout.removeView(view);
            return;
        }
        View view2 = this.D;
        if (view2 != null) {
            if (frameLayout.indexOfChild(view2) > -1) {
                return;
            }
            frameLayout.addView(view2);
            return;
        }
        View view3 = new View(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 64.0f, context.getResources().getDisplayMetrics()));
        layoutParams.gravity = 80;
        view3.setLayoutParams(layoutParams);
        view3.setBackgroundResource(R.drawable.d40);
        frameLayout.addView(view3);
        this.D = view3;
    }

    @Override // wd1.b2
    public boolean c() {
        return false;
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        g(2);
        dismiss();
    }

    public final void d(List list) {
        Context context = this.f376352d;
        RecyclerView recyclerView = new RecyclerView(context, null);
        FrameLayout frameLayout = this.f376356h;
        frameLayout.removeAllViews();
        frameLayout.addView(recyclerView, new ViewGroup.LayoutParams(-1, -2));
        b(context);
        recyclerView.setAdapter(new y0(list, this));
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.N(new f1(this));
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        pw0.a aVar;
        g2 g2Var = this.H;
        if (g2Var != null) {
            g2Var.c(this);
        }
        e1 e1Var = this.W;
        if (e1Var != null && (aVar = ((pw0.p) e1Var).f331200a.f331209h) != null) {
            m2.j("MicroMsg.SubscribeMsgRequestProxyUI", "subscribeMsgRequest onDismissDialog", null);
            int i16 = SubscribeMsgRequestProxyUI.f67752v;
            ((y1) aVar).f376412a.getClass();
        }
        di5.a aVar2 = this.f376351J;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }

    public final void e(int i16) {
        v vVar = w.f376396a;
        View view = this.f376355g;
        vVar.a(i16, view);
        ScrollView scrollView = this.f376357i;
        View view2 = this.f376367v;
        if (i16 != 1 && i16 != 3) {
            FrameLayout frameLayout = this.f376366u;
            if (frameLayout.indexOfChild(view2) == -1) {
                ViewParent parent = view2.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view2);
                }
                frameLayout.addView(view2);
                scrollView.setVisibility(8);
            }
        } else if (scrollView.indexOfChild(view2) == -1) {
            ViewParent parent2 = view2.getParent();
            if (parent2 != null) {
                ((ViewGroup) parent2).removeView(view2);
            }
            scrollView.addView(view2);
            scrollView.setVisibility(0);
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new k1(this));
    }

    @Override // wd1.b2
    public boolean f() {
        return this instanceof pw0.n;
    }

    public final void g(int i16) {
        m2.j("SubscribeMsgRequestDialog", "dispatchEvent " + i16, null);
        c1 c1Var = this.f376353e;
        if (c1Var != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.E);
            c1Var.b(i16, arrayList);
        }
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f376355g;
    }

    @Override // wd1.b2
    public int getPosition() {
        return this.X;
    }

    public final void h(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.P = value;
        View view = this.f376371z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "setAlwaysKeepText", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/msgsubscription/ui/SubscribeMsgRequestDialog", "setAlwaysKeepText", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f376369x.setText(this.P);
    }

    public final void j(int i16) {
        this.X = i16;
        Context context = this.f376352d;
        View view = this.f376355g;
        if (i16 == 1) {
            View viewFindViewById = view.findViewById(R.id.d00);
            Object obj = u3.j.f369215a;
            viewFindViewById.setBackground(u3.e.b(context, R.drawable.b4m));
        } else {
            if (i16 != 2) {
                return;
            }
            View viewFindViewById2 = view.findViewById(R.id.d00);
            Object obj2 = u3.j.f369215a;
            viewFindViewById2.setBackground(u3.e.b(context, R.drawable.b4l));
        }
    }

    public final void k(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.U = value;
        TextView textView = this.f376362q;
        textView.setText(value);
        textView.setVisibility(this.U.length() == 0 ? 8 : 0);
    }

    public final void l(boolean z16, Animator.AnimatorListener animatorListener) {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f376365t;
        FrameLayout frameLayout = this.f376366u;
        if (z16) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.TRANSLATION_X, 0.0f, -frameLayout.getWidth()).setDuration(200L);
            duration.setInterpolator(new vw0.a());
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, view.getWidth(), 0.0f).setDuration(200L);
            duration2.setInterpolator(new vw0.a());
            animatorSet.playTogether(duration, duration2);
        } else {
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.TRANSLATION_X, -frameLayout.getWidth(), 0.0f).setDuration(200L);
            duration3.setInterpolator(new vw0.a());
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, 0.0f, view.getWidth()).setDuration(200L);
            duration4.setInterpolator(new vw0.a());
            animatorSet.playTogether(duration3, duration4);
        }
        if (animatorListener != null) {
            animatorSet.addListener(animatorListener);
        }
        animatorSet.start();
    }

    @Override // wd1.b2
    public void m() {
        qd1.a.a(this.f376355g);
    }

    @Override // wd1.b2
    public void n(g2 g2Var) {
        wt0.d0.f417016a.a(this.f376358m, this.M, this.V, new wt0.n0());
        this.H = g2Var;
        Object systemService = this.f376352d.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        e(((WindowManager) systemService).getDefaultDisplay().getRotation());
        e1 e1Var = this.W;
        if (e1Var != null) {
            pw0.r rVar = ((pw0.p) e1Var).f331200a;
            pw0.a aVar = rVar.f331209h;
            if (aVar != null) {
                wd1.c0 c0Var = rVar.f331214m;
                m2.j("MicroMsg.SubscribeMsgRequestProxyUI", "subscribeMsgRequest onShowDialog", null);
                int i16 = SubscribeMsgRequestProxyUI.f67752v;
                SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI = ((y1) aVar).f376412a;
                subscribeMsgRequestProxyUI.getClass();
                subscribeMsgRequestProxyUI.f67753e = c0Var;
            }
            rw0.e.f350287a.c(1, rVar.f331220s);
        }
    }

    @Override // wd1.b2
    public void onCancel() {
        g(2);
    }

    @Override // wd1.b2
    public void r(int i16) {
        e(i16);
    }
}
