package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes7.dex */
public class ia extends ob3.a {

    /* renamed from: d */
    public final oh5.g f189615d;

    /* renamed from: e */
    public final i15.a f189616e;

    /* renamed from: f */
    public int f189617f;

    /* renamed from: g */
    public t8 f189618g;

    /* renamed from: h */
    public ChattingUIFragment f189619h;

    /* renamed from: i */
    public final oh5.g f189620i;

    /* renamed from: m */
    public final oh5.g f189621m;

    /* renamed from: n */
    public final oh5.g f189622n;

    /* renamed from: o */
    public final oh5.g f189623o;

    /* renamed from: p */
    public final oh5.g f189624p;

    /* renamed from: q */
    public final oh5.g f189625q;

    /* renamed from: r */
    public final oh5.g f189626r;

    /* renamed from: s */
    public final oh5.g f189627s;

    /* renamed from: t */
    public Integer f189628t;

    /* renamed from: u */
    public boolean f189629u;

    /* renamed from: v */
    public final ha f189630v;

    /* renamed from: w */
    public boolean f189631w;

    /* renamed from: x */
    public boolean f189632x;

    /* renamed from: y */
    public boolean f189633y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f189615d = oh5.h.a(new fa(this));
        this.f189616e = new y9(this);
        this.f189620i = oh5.h.a(new ea(this));
        this.f189621m = oh5.h.a(new x9(this));
        this.f189622n = oh5.h.a(new v9(this));
        this.f189623o = oh5.h.a(new u9(this));
        this.f189624p = oh5.h.a(new t9(this));
        this.f189625q = oh5.h.a(new s9(this));
        this.f189626r = oh5.h.a(aa.f186737d);
        this.f189627s = oh5.h.a(new r9(this));
        this.f189630v = new ha(this);
    }

    public boolean I3() {
        return true;
    }

    public final boolean J3(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) L3().f186525f.f315255c.a(hx4.k0.class))).f187816e;
        if (chatFooter == null) {
            return true;
        }
        LinearLayout smileyPanel = chatFooter.getSmileyPanel();
        if ((smileyPanel != null && smileyPanel.getVisibility() == 0 && a4(smileyPanel, (int) event.getRawX(), (int) event.getRawY())) ? false : true) {
            if (((LinearLayout) chatFooter.findViewById(R.id.d9e)) == null ? true : !a4(r2, (int) event.getRawX(), (int) event.getRawY())) {
                if (!(chatFooter.f179696h.f179650p.f185745i != 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void K3(View view) {
    }

    public final ChattingUIFragment L3() {
        ChattingUIFragment chattingUIFragment = this.f189619h;
        if (chattingUIFragment != null) {
            return chattingUIFragment;
        }
        kotlin.jvm.internal.o.o("currentFragment");
        throw null;
    }

    public int M3() {
        return ((Number) ((oh5.n) this.f189627s).getValue()).intValue();
    }

    public float N3() {
        return 0.5f;
    }

    public final i15.a O3() {
        return (i15.a) ((oh5.n) this.f189615d).getValue();
    }

    public void P3() {
    }

    public void Q3() {
        getActivity().overridePendingTransition(R.anim.df, R.anim.dd);
    }

    public void R3() {
        getActivity().overridePendingTransition(R.anim.df, R.anim.dd);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0041 A[Catch: Exception -> 0x006a, TryCatch #0 {Exception -> 0x006a, blocks: (B:32:0x0008, B:34:0x000e, B:36:0x0018, B:38:0x001e, B:40:0x0024, B:48:0x0041, B:50:0x004d, B:41:0x0029, B:43:0x0033, B:45:0x0039), top: B:56:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void S3() {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.HalfScreenChattingUIC"
            java.lang.String r1 = "getCurrentWindowHeight tmpWindowHeight:"
            r2 = 0
            r3 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            r5 = 0
            int r6 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L6a
            r7 = 30
            if (r6 < r7) goto L29
            androidx.appcompat.app.AppCompatActivity r6 = r10.getActivity()     // Catch: java.lang.Exception -> L6a
            android.view.WindowManager r6 = r6.getWindowManager()     // Catch: java.lang.Exception -> L6a
            if (r6 == 0) goto L3e
            android.view.WindowMetrics r6 = r6.getCurrentWindowMetrics()     // Catch: java.lang.Exception -> L6a
            if (r6 == 0) goto L3e
            android.graphics.Rect r6 = r6.getBounds()     // Catch: java.lang.Exception -> L6a
            if (r6 == 0) goto L3e
            int r6 = r6.height()     // Catch: java.lang.Exception -> L6a
            goto L3f
        L29:
            androidx.appcompat.app.AppCompatActivity r6 = r10.getActivity()     // Catch: java.lang.Exception -> L6a
            android.view.WindowManager r6 = r6.getWindowManager()     // Catch: java.lang.Exception -> L6a
            if (r6 == 0) goto L3e
            android.view.Display r6 = r6.getDefaultDisplay()     // Catch: java.lang.Exception -> L6a
            if (r6 == 0) goto L3e
            int r6 = r6.getHeight()     // Catch: java.lang.Exception -> L6a
            goto L3f
        L3e:
            r6 = r5
        L3f:
            if (r6 > 0) goto L4c
            android.app.Activity r7 = r10.getContext()     // Catch: java.lang.Exception -> L6a
            android.graphics.Point r7 = com.tencent.mm.ui.nk.b(r7)     // Catch: java.lang.Exception -> L6a
            int r7 = r7.y     // Catch: java.lang.Exception -> L6a
            goto L4d
        L4c:
            r7 = r6
        L4d:
            double r8 = (double) r7     // Catch: java.lang.Exception -> L6a
            double r8 = r8 * r3
            int r8 = (int) r8     // Catch: java.lang.Exception -> L6a
            int r8 = r7 - r8
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a
            r9.<init>(r1)     // Catch: java.lang.Exception -> L6a
            r9.append(r6)     // Catch: java.lang.Exception -> L6a
            java.lang.String r1 = "  finalWindowHeight:"
            r9.append(r1)     // Catch: java.lang.Exception -> L6a
            r9.append(r7)     // Catch: java.lang.Exception -> L6a
            java.lang.String r1 = r9.toString()     // Catch: java.lang.Exception -> L6a
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)     // Catch: java.lang.Exception -> L6a
            goto L81
        L6a:
            r1 = move-exception
            java.lang.String r6 = "getCurrentWindowHeight"
            java.lang.Object[] r5 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r6, r5)
            android.app.Activity r1 = r10.getContext()
            android.graphics.Point r1 = com.tencent.mm.ui.nk.b(r1)
            int r1 = r1.y
            double r5 = (double) r1
            double r5 = r5 * r3
            int r3 = (int) r5
            int r8 = r1 - r3
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "getCurrentWindowHeight height:"
            r1.<init>(r3)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            r10.e4(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "handleHeightChanged() called with: screenHeight = "
            r1.<init>(r3)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.ia.S3():void");
    }

    public int T3(int i16) {
        return 1;
    }

    public boolean U3(com.tencent.mm.ui.chatting.component.tb headerComponent, View.OnClickListener listener) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(listener, "listener");
        return false;
    }

    public boolean V3(com.tencent.mm.ui.chatting.component.tb headerComponent, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        headerComponent.f188117s = true;
        String strV = chattingContext.v();
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).V(strV);
        com.tencent.mm.modelstat.h.f67379f.g(true, strV, true);
        com.tencent.mm.modelsimple.h1.M(strV, 13);
        chattingContext.f315257e.M();
        String string = getContext().getResources().getString(R.string.b28);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Activity context = getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = string;
        b4Var.b(R.raw.icons_outlined_done);
        b4Var.c();
        rd5.u0 u0Var = rd5.t0.f344539d;
        z9 z9Var = new z9(chattingContext);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(z9Var, 1000L, false);
        d4();
        return true;
    }

    public boolean W3(com.tencent.mm.ui.chatting.component.tb headerComponent, com.tencent.mm.ui.ub optionListener, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(optionListener, "optionListener");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        headerComponent.G0(0, R.string.gqe, 0, optionListener);
        return true;
    }

    public boolean X3() {
        return !(this instanceof cy4.d0);
    }

    public final boolean Y3(Context context, MotionEvent motionEvent) {
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        View decorView = getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        return x16 < 0 || y16 < 0 || x16 > decorView.getWidth() || y16 > decorView.getHeight();
    }

    public final boolean a4(View view, int i16, int i17) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i18 = iArr[0];
        int i19 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i18;
        int measuredHeight = view.getMeasuredHeight() + i19;
        if (i18 <= i16 && i16 <= measuredWidth) {
            if (i19 <= i17 && i17 <= measuredHeight) {
                return true;
            }
        }
        return false;
    }

    public void b4() {
    }

    public final void c4(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (this.f189633y) {
            return;
        }
        int action = ev5.getAction();
        if (action == 0) {
            this.f189632x = Y3(getActivity(), ev5);
            return;
        }
        if (action != 1) {
            return;
        }
        boolean zY3 = Y3(getActivity(), ev5);
        if (this.f189632x && zY3) {
            this.f189633y = true;
            L3().f186525f.f315257e.N();
            b4();
        }
    }

    public void d4() {
    }

    public final void e4(Integer num) {
        this.f189617f = num != null ? num.intValue() : M3();
        WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 80;
        attributes.dimAmount = N3();
        getActivity().getWindow().setAttributes(attributes);
        getActivity().getWindow().setLayout(-1, this.f189617f);
        getActivity().getWindow().addFlags(2);
        t8 t8Var = this.f189618g;
        if (t8Var != null) {
            int i16 = this.f189617f;
            t8Var.f190207m = i16;
            t8Var.f190206i = i16 * 0.3f;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        e4(null);
        yi1.e eVar = yi1.e.f437041a;
        eVar.g(getActivity().getWindow().getDecorView(), is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12), true, false);
        getActivity().getWindow().getDecorView().setBackgroundColor(0);
        getActivity().getWindow().getDecorView().setPadding(0, 0, 0, 0);
        getActivity().setFinishOnTouchOutside(X3());
        int i16 = this.f189617f;
        t8 t8Var = new t8(getActivity(), new ga(this));
        this.f189618g = t8Var;
        t8Var.a(i16);
        t8 t8Var2 = this.f189618g;
        if (t8Var2 != null) {
            t8Var2.setDialogActivityPullDownCallback(this.f189630v);
        }
        eVar.g(this.f189618g, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12), true, false);
        AppCompatActivity activity = getActivity();
        MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        if (mMFragmentActivity != null) {
            mMFragmentActivity.addDispatchedTouchListener(new ba(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        Q3();
        getIntent().putExtra("finish_direct", true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((oh5.n) this.f189625q).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onEnterAnimationComplete() {
        ((oh5.n) this.f189623o).getValue();
        super.onEnterAnimationComplete();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        ((oh5.n) this.f189624p).getValue();
        super.onFinished();
        R3();
        getIntent().putExtra("extra_use_system_default_enter_exit_anim", true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        getActivity().getWindow().getDecorView().post(new ca(this));
    }
}
