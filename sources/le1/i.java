package le1;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.AppBrandPageFullScreenView;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f297958a;

    /* renamed from: b, reason: collision with root package name */
    public f f297959b;

    /* renamed from: c, reason: collision with root package name */
    public n f297960c;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f297961d = new q3(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    public int f297962e;

    /* renamed from: f, reason: collision with root package name */
    public View f297963f;

    public i(p5 p5Var) {
        this.f297958a = p5Var;
    }

    public final f a() {
        f fVar = this.f297959b;
        if (fVar != null && !fVar.f297955f) {
            return fVar;
        }
        this.f297959b = null;
        AppBrandPageFullScreenView appBrandPageFullScreenView = this.f297958a.f81871J.f81401k;
        if (appBrandPageFullScreenView == null) {
            return null;
        }
        for (int i16 = 0; i16 < appBrandPageFullScreenView.getChildCount(); i16++) {
            View childAt = appBrandPageFullScreenView.getChildAt(i16);
            if (childAt instanceof f) {
                return (f) childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(boolean r19) {
        /*
            r18 = this;
            r0 = r18
            com.tencent.mm.plugin.appbrand.page.p5 r1 = r0.f297958a
            boolean r2 = r1.isRunning()
            com.tencent.mm.sdk.platformtools.q3 r3 = r0.f297961d
            r4 = 0
            r5 = 0
            if (r2 != 0) goto L2d
            if (r19 == 0) goto L25
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r2 = r1.getRuntime()
            if (r2 == 0) goto L25
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r2 = r1.getRuntime()
            le1.g r2 = le1.g.a(r2, r5)
            if (r2 == 0) goto L25
            java.util.LinkedList r2 = r2.f297956d
            r2.remove(r1)
        L25:
            if (r19 == 0) goto L2a
            r3.removeCallbacksAndMessages(r4)
        L2a:
            r0.f297963f = r4
            return r5
        L2d:
            boolean r2 = com.tencent.mm.plugin.appbrand.utils.s4.a()
            if (r2 == 0) goto Lec
            le1.f r2 = r0.f297959b
            if (r2 == 0) goto Lcb
            java.util.WeakHashMap r6 = g4.o1.f235921a
            boolean r6 = g4.a1.b(r2)
            if (r6 == 0) goto Lcb
            java.util.LinkedList r6 = new java.util.LinkedList
            r6.<init>()
            r7 = r5
        L45:
            int r8 = r2.getChildCount()
            if (r7 >= r8) goto L66
            android.view.View r8 = r2.getChildAt(r7)
            if (r8 == 0) goto L63
            r9 = 2131297515(0x7f0904eb, float:1.8212977E38)
            java.lang.Object r9 = r8.getTag(r9)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            boolean r9 = java.util.Objects.equals(r9, r10)
            if (r9 == 0) goto L63
            r6.add(r8)
        L63:
            int r7 = r7 + 1
            goto L45
        L66:
            boolean r7 = r6.isEmpty()
            r7 = r7 ^ 1
            java.util.Iterator r6 = r6.iterator()
        L70:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto Lcc
            java.lang.Object r8 = r6.next()
            android.view.View r8 = (android.view.View) r8
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.ThreadLocal r9 = je0.c.f279565a
            r9 = 8
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r15.add(r9)
            java.util.Collections.reverse(r15)
            java.lang.Object[] r10 = r15.toArray()
            java.lang.String r11 = "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPagePromptHelper"
            java.lang.String r12 = "hideToastViews"
            java.lang.String r13 = "(Z)Z"
            java.lang.String r14 = "android/view/View_EXEC_"
            java.lang.String r16 = "setVisibility"
            java.lang.String r17 = "(I)V"
            r9 = r8
            r4 = r15
            r15 = r16
            r16 = r17
            ie0.a.d(r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r4 = r4.get(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r8.setVisibility(r4)
            java.lang.String r10 = "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPagePromptHelper"
            java.lang.String r11 = "hideToastViews"
            java.lang.String r12 = "(Z)Z"
            java.lang.String r13 = "android/view/View_EXEC_"
            java.lang.String r14 = "setVisibility"
            java.lang.String r15 = "(I)V"
            ie0.a.f(r9, r10, r11, r12, r13, r14, r15)
            r2.removeView(r8)
            r4 = 0
            goto L70
        Lcb:
            r7 = r5
        Lcc:
            if (r19 == 0) goto Le3
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r2 = r1.getRuntime()
            if (r2 == 0) goto Le3
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r2 = r1.getRuntime()
            le1.g r2 = le1.g.a(r2, r5)
            if (r2 == 0) goto Le3
            java.util.LinkedList r2 = r2.f297956d
            r2.remove(r1)
        Le3:
            r1 = 0
            if (r19 == 0) goto Le9
            r3.removeCallbacksAndMessages(r1)
        Le9:
            r0.f297963f = r1
            return r7
        Lec:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Should be called on main-thread"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: le1.i.b(boolean):boolean");
    }

    public final f c() {
        p5 p5Var = this.f297958a;
        ViewGroup viewGroupM = p5Var.f81871J.m();
        f fVarA = a();
        if (fVarA == null) {
            fVarA = new f(com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(p5Var.getContext()));
            fVarA.addOnAttachStateChangeListener(new e(this));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
            marginLayoutParams.topMargin = this.f297962e;
            viewGroupM.addView(fVarA, marginLayoutParams);
        }
        fVarA.bringToFront();
        this.f297959b = fVarA;
        return fVarA;
    }

    public void d(int i16) {
        this.f297962e = i16;
        f fVarA = a();
        if (fVarA == null || !(fVarA.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fVarA.getLayoutParams();
        if (i16 != marginLayoutParams.topMargin) {
            marginLayoutParams.topMargin = i16;
            fVarA.requestLayout();
        }
    }

    public void e(View view, long j16) {
        p5 p5Var = this.f297958a;
        if (!p5Var.isRunning() || p5Var.getRuntime() == null) {
            return;
        }
        this.f297963f = view;
        if (!s4.a()) {
            throw new RuntimeException("Should be called on main-thread");
        }
        f fVarC = c();
        rd1.b bVar = p5Var.H;
        if (bVar != null) {
            d(bVar.getTop() + bVar.getMeasuredHeight());
        }
        view.setTag(R.id.a0l, Boolean.TRUE);
        fVarC.addView(view);
        if (j16 < 0) {
            j16 = 0;
        }
        this.f297961d.postDelayed(new h(view), j16);
        g gVarA = g.a(p5Var.getRuntime(), true);
        Objects.requireNonNull(gVarA);
        gVarA.f297956d.add(p5Var);
    }
}
