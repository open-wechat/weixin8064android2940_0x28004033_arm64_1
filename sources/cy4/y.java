package cy4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import bw.m1;
import bw.n1;
import bw.o1;
import bw.p1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.chatting.component.o2;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.half.NotificationHalfScreenChattingUIC;
import com.tencent.mm.ui.chatting.ia;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ub;
import hx4.r0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import ph5.x0;
import rd5.t0;

/* loaded from: classes7.dex */
public class y extends ia {
    public static final oh5.g E = oh5.h.a(d.f206857d);
    public WeakReference A;
    public int B;
    public final oh5.g C;
    public boolean D;

    /* renamed from: z */
    public final float f206903z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f206903z = 0.9f;
        this.C = oh5.h.a(s.f206897d);
    }

    public static void f4(y yVar, Window window, Integer num, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustWindow");
        }
        if ((i16 & 2) != 0) {
            num = null;
        }
        yVar.getClass();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.height = -1;
            attributes.gravity = 80;
            attributes.dimAmount = 0.5f;
            window.setAttributes(attributes);
            window.addFlags(2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (window.getStatusBarColor() != 0) {
                yVar.B = window.getStatusBarColor();
                window.setStatusBarColor(0);
            }
            window.getDecorView().setBackgroundColor(0);
            window.getDecorView().setPadding(0, 0, 0, 0);
            yVar.getActivity().setFinishOnTouchOutside(yVar instanceof NotificationHalfScreenChattingUIC);
            m mVar = new m(yVar, num != null ? num.intValue() : ((Number) ((oh5.n) yVar.C).getValue()).intValue(), yVar.h4(), 0.3f, new o(yVar), new p(yVar), new q(yVar));
            Window window2 = mVar.f206876f.getActivity().getWindow();
            View decorView = window2.getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) decorView;
            View childAt = viewGroup.getChildAt(0);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            mVar.f206885r = childAt;
            viewGroup.removeView(childAt);
            View view = mVar.f206885r;
            if (view == null) {
                kotlin.jvm.internal.o.o("mUIRootView");
                throw null;
            }
            mVar.addView(view);
            viewGroup.addView(mVar);
            ViewGroup.LayoutParams layoutParams = mVar.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = mVar.f206879i;
            layoutParams2.gravity = 80;
            mVar.setLayoutParams(layoutParams2);
            mVar.setBackgroundColor(0);
            mVar.setPadding(0, 0, 0, 0);
            View viewFindViewById = window2.findViewById(R.id.crd);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            mVar.f206886s = viewFindViewById;
            mVar.a();
            yVar.A = new WeakReference(mVar);
            ((tb) ((r0) yVar.L3().f186525f.f315255c.a(r0.class))).A0();
        }
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean I3() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public void K3(View view) {
        if (view == null) {
            m2.s("MicroMsg.ExpandableHalfScreenChattingUIC", "[!] view is null.", null);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null) {
            m2.s("MicroMsg.ExpandableHalfScreenChattingUIC", "[!] view " + view + " has no parent so far, skip fixing.", null);
            return;
        }
        if (viewGroup instanceof m) {
            m2.j("MicroMsg.ExpandableHalfScreenChattingUIC", "[+] view " + view + " was already fixed for fullscreen issue.", null);
            return;
        }
        boolean z16 = false;
        Iterator it = new ji5.k(0, viewGroup.getChildCount()).iterator();
        while (it.hasNext()) {
            View childAt = viewGroup.getChildAt(((x0) it).b());
            if (childAt instanceof m) {
                viewGroup.removeView(view);
                ((m) childAt).addView(view);
                m2.j("MicroMsg.ExpandableHalfScreenChattingUIC", "[+] view " + view + " was fixed by adding it to " + childAt, null);
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        m2.s("MicroMsg.ExpandableHalfScreenChattingUIC", "[!] view " + view + " was not fixed since InteractAuxLayout was not found.", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0023  */
    @Override // com.tencent.mm.ui.chatting.ia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int M3() {
        /*
            r2 = this;
            java.lang.ref.WeakReference r0 = r2.A
            if (r0 == 0) goto L23
            java.lang.Object r0 = r0.get()
            cy4.m r0 = (cy4.m) r0
            if (r0 == 0) goto L23
            int r0 = r0.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r0.intValue()
            if (r1 <= 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            if (r1 == 0) goto L20
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 != 0) goto L3b
        L23:
            oh5.g r0 = r2.C
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            float r0 = (float) r0
            float r1 = r2.h4()
            float r0 = r0 * r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L3b:
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cy4.y.M3():int");
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public float N3() {
        return 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003f A[Catch: Exception -> 0x0063, TryCatch #0 {Exception -> 0x0063, blocks: (B:32:0x0006, B:34:0x000c, B:36:0x0016, B:38:0x001c, B:40:0x0022, B:48:0x003f, B:50:0x004b, B:41:0x0027, B:43:0x0031, B:45:0x0037), top: B:56:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004a  */
    @Override // com.tencent.mm.ui.chatting.ia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void S3() {
        /*
            r7 = this;
            java.lang.String r0 = "MicroMsg.ExpandableHalfScreenChattingUIC"
            java.lang.String r1 = "getCurrentWindowHeight tmpWindowHeight:"
            r2 = 0
            r3 = 0
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L63
            r5 = 30
            if (r4 < r5) goto L27
            androidx.appcompat.app.AppCompatActivity r4 = r7.getActivity()     // Catch: java.lang.Exception -> L63
            android.view.WindowManager r4 = r4.getWindowManager()     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L3c
            android.view.WindowMetrics r4 = r4.getCurrentWindowMetrics()     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L3c
            android.graphics.Rect r4 = r4.getBounds()     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L3c
            int r4 = r4.height()     // Catch: java.lang.Exception -> L63
            goto L3d
        L27:
            androidx.appcompat.app.AppCompatActivity r4 = r7.getActivity()     // Catch: java.lang.Exception -> L63
            android.view.WindowManager r4 = r4.getWindowManager()     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L3c
            android.view.Display r4 = r4.getDefaultDisplay()     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L3c
            int r4 = r4.getHeight()     // Catch: java.lang.Exception -> L63
            goto L3d
        L3c:
            r4 = r3
        L3d:
            if (r4 > 0) goto L4a
            android.app.Activity r5 = r7.getContext()     // Catch: java.lang.Exception -> L63
            android.graphics.Point r5 = com.tencent.mm.ui.nk.b(r5)     // Catch: java.lang.Exception -> L63
            int r5 = r5.y     // Catch: java.lang.Exception -> L63
            goto L4b
        L4a:
            r5 = r4
        L4b:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L63
            r6.<init>(r1)     // Catch: java.lang.Exception -> L63
            r6.append(r4)     // Catch: java.lang.Exception -> L63
            java.lang.String r1 = "  finalWindowHeight:"
            r6.append(r1)     // Catch: java.lang.Exception -> L63
            r6.append(r5)     // Catch: java.lang.Exception -> L63
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Exception -> L63
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)     // Catch: java.lang.Exception -> L63
            goto L75
        L63:
            r1 = move-exception
            java.lang.String r4 = "getCurrentWindowHeight"
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r4, r3)
            android.app.Activity r1 = r7.getContext()
            android.graphics.Point r1 = com.tencent.mm.ui.nk.b(r1)
            int r5 = r1.y
        L75:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "getCurrentWindowHeight height:"
            r1.<init>(r3)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            rd5.u0 r0 = rd5.t0.f344539d
            cy4.r r1 = new cy4.r
            r1.<init>(r7, r5)
            rd5.t0 r0 = (rd5.t0) r0
            r0.D(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cy4.y.S3():void");
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean U3(tb headerComponent, View.OnClickListener listener) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(listener, "listener");
        b bVar = new b(this, listener);
        boolean zM4 = m4();
        int i16 = R.drawable.bu9;
        if (zM4) {
            o2 o2Var = (o2) ((hx4.p) L3().f186525f.f315255c.a(hx4.p.class));
            o2Var.i0();
            if (!o2Var.f187871e.booleanValue()) {
                i16 = 0;
            } else if (!o2Var.f187876m) {
                i16 = R.drawable.ah0;
            }
            if (i16 < 0) {
                i16 = 0;
            }
        } else if (oj.C()) {
            i16 = R.drawable.buc;
        }
        headerComponent.f188114p.a(i16);
        headerComponent.f188114p.c(bVar);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean V3(tb headerComponent, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean W3(tb headerComponent, ub optionListener, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(optionListener, "optionListener");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        if (m4()) {
            headerComponent.G0(i4(), 0, 0, null);
            return false;
        }
        k4(headerComponent, optionListener, chattingContext);
        headerComponent.G0(i4(), 0, R.raw.chatting_halfscreen_expand, j4());
        chattingContext.f315264l.showOptionMenu(i4(), true);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean X3() {
        return this instanceof NotificationHalfScreenChattingUIC;
    }

    public void g4() {
        m mVar;
        WeakReference weakReference = this.A;
        if (weakReference == null || (mVar = (m) weakReference.get()) == null || mVar.f206888u) {
            return;
        }
        Animator animator = mVar.A;
        if (animator != null) {
            animator.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(0, mVar.f206876f.B);
        valueAnimatorOfArgb.setInterpolator(mVar.f206890w);
        valueAnimatorOfArgb.addUpdateListener(new x(mVar.f206892y));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(mVar.getLayoutParams().height, mVar.f206877g);
        valueAnimatorOfInt.setInterpolator(mVar.f206891x);
        valueAnimatorOfInt.addUpdateListener(new x(mVar.f206893z));
        animatorSet.playTogether(valueAnimatorOfArgb, valueAnimatorOfInt);
        animatorSet.addListener(new f(mVar));
        AnimatorSet duration = animatorSet.setDuration(200L);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        duration.start();
        mVar.A = duration;
    }

    public float h4() {
        return this.f206903z;
    }

    public int i4() {
        return 0;
    }

    public ub j4() {
        return new c(this);
    }

    public void k4(tb headerComponent, ub optionListener, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(optionListener, "optionListener");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
    }

    public boolean l4() {
        return true;
    }

    public final boolean m4() {
        m mVar;
        WeakReference weakReference = this.A;
        return (weakReference == null || (mVar = (m) weakReference.get()) == null) ? !getIntent().getBooleanExtra("KIsHalfScreen", false) : mVar.f206888u;
    }

    public boolean n4(tb headerComponent, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        super.V3(headerComponent, chattingContext);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        if (l4()) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            ((MMFragmentActivity) activity).addDispatchedTouchListener(new t(this));
            ((t0) t0.f344539d).D(new v(this));
        }
    }

    @Override // com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        if (!l4()) {
            getIntent().putExtra("KIsHalfScreen", false);
            return;
        }
        getActivity().overridePendingTransition(R.anim.df, R.anim.dd);
        getIntent().putExtra("finish_direct", true);
        getIntent().putExtra("KIsHalfScreen", true);
    }

    @Override // com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        if (getIntent().getBooleanExtra("KIsHalfScreen", false)) {
            getActivity().overridePendingTransition(R.anim.df, m4() ? R.anim.ed : R.anim.dd);
            getIntent().putExtra("extra_use_system_default_enter_exit_anim", true);
        }
        if (L3().getIntent().getBooleanExtra("deeplink_handled", false)) {
            return;
        }
        m1 m1Var = (m1) n0.c(m1.class);
        AppCompatActivity context = getActivity();
        Bundle extras = getActivity().getIntent().getExtras();
        ((bw.d0) m1Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        IBinder binder = extras != null ? extras.getBinder("chatting_ui_callback_binder") : null;
        if (binder != null) {
            try {
                int i16 = o1.f18512d;
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("com.tencent.mm.feature.chatbot.IPCChattingUICallback");
                ((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p1)) ? new n1(binder) : (p1) iInterfaceQueryLocalInterface).onCancel();
            } catch (Throwable th6) {
                m2.n("MicroMsg.ChatBotRoutineService", th6, "[-] Fail to notify onCancel.", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (!(L3().f186525f.l() != null) || m4()) {
            return;
        }
        ((t0) t0.f344539d).D(new w(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
    }
}
