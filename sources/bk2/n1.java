package bk2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class n1 extends com.tencent.mm.plugin.finder.live.plugin.e {

    /* renamed from: p, reason: collision with root package name */
    public final String f16747p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f16748q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f16749r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f16750s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f16751t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f16752u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f16753v;

    /* renamed from: w, reason: collision with root package name */
    public Runnable f16754w;

    /* renamed from: x, reason: collision with root package name */
    public q2 f16755x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f16756y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16747p = "ReplayTransitionLazyPlugin";
        this.f16748q = oh5.h.a(new l1(root));
        this.f16749r = oh5.h.a(new k1(root));
        this.f16750s = oh5.h.a(new i1(root));
        this.f16751t = oh5.h.a(new a1(root));
        this.f16752u = oh5.h.a(new z0(root));
        this.f16753v = oh5.h.a(new f1(root));
        m2.j("ReplayTransitionLazyPlugin", "ReplayTransition0,init root:" + root.hashCode(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s1(bk2.n1 r9, kotlin.coroutines.Continuation r10) {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof bk2.h1
            if (r0 == 0) goto L16
            r0 = r10
            bk2.h1 r0 = (bk2.h1) r0
            int r1 = r0.f16715g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f16715g = r1
            goto L1b
        L16:
            bk2.h1 r0 = new bk2.h1
            r0.<init>(r9, r10)
        L1b:
            java.lang.Object r10 = r0.f16713e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f16715g
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r9 = r0.f16712d
            bk2.n1 r9 = (bk2.n1) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7f
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            java.lang.Object r9 = r0.f16712d
            bk2.n1 r9 = (bk2.n1) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5a
        L43:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = r9.f16747p
            java.lang.String r2 = "ReplayTransition2.2:playReplay"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r2, r3)
            r0.f16712d = r9
            r0.f16715g = r5
            r7 = 1200(0x4b0, double:5.93E-321)
            java.lang.Object r10 = kotlinx.coroutines.j1.b(r7, r0)
            if (r10 != r1) goto L5a
            goto L8e
        L5a:
            com.tencent.mm.plugin.finder.live.view.k0 r10 = r9.R0()
            xj2.u0 r2 = xj2.k1.f424159r
            xj2.k1 r2 = r2.a()
            ak2.c r2 = r2.f424163b
            if (r2 == 0) goto L6c
            xd2.m r3 = r2.a()
        L6c:
            kotlin.jvm.internal.o.d(r3)
            r10.activate(r3, r6, r6)
            r0.f16712d = r9
            r0.f16715g = r4
            r2 = 800(0x320, double:3.953E-321)
            java.lang.Object r10 = kotlinx.coroutines.j1.b(r2, r0)
            if (r10 != r1) goto L7f
            goto L8e
        L7f:
            r9.O0()
            java.lang.Class<dk2.j> r10 = dk2.j.class
            androidx.lifecycle.c1 r9 = r9.P0(r10)
            dk2.j r9 = (dk2.j) r9
            r9.D = r6
            oh5.f0 r1 = oh5.f0.f319900a
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: bk2.n1.s1(bk2.n1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void x1(n1 n1Var, TextView textView, String str, List list, long j16, int i16, Object obj) {
        q2 q2Var;
        long j17 = (i16 & 8) != 0 ? 500L : j16;
        n1Var.getClass();
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        String string = textView.getContext().getResources().getString(R.string.d9y);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str2 = string + str;
        textView.setText(str2);
        boolean z16 = false;
        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = textView.getMeasuredWidth();
        textView.setText(string);
        if (measuredWidth > 0) {
            textView.setMinWidth(measuredWidth);
        }
        m2.j(n1Var.f16747p, "playAppendAnim minWidth:" + measuredWidth + " for text:" + str2, null);
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        q2 q2Var2 = n1Var.f16755x;
        if (q2Var2 != null && ((kotlinx.coroutines.a) q2Var2).a()) {
            z16 = true;
        }
        if (z16 && (q2Var = n1Var.f16755x) != null) {
            o2.a(q2Var, null, 1, null);
        }
        n1Var.f16755x = kotlinx.coroutines.l.d(n1Var.R0().getViewScope(), null, null, new g1(n1Var, f0Var, textView, string, list, size, j17, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        m2.j(this.f16747p, "ReplayTransition100:unMount", null);
        y1();
        this.f3734d.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final View t1() {
        Object value = ((oh5.n) this.f16753v).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final TextView u1() {
        Object value = ((oh5.n) this.f16750s).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView v1() {
        Object value = ((oh5.n) this.f16749r).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final FinderLiveOnliveWidget w1() {
        Object value = ((oh5.n) this.f16748q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FinderLiveOnliveWidget) value;
    }

    public final void y1() {
        Runnable runnable = this.f16754w;
        if (runnable != null) {
            this.f3734d.removeCallbacks(runnable);
        }
        this.f16754w = null;
        q2 q2Var = this.f16755x;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f16755x = null;
        this.f16756y = false;
        View viewT1 = t1();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewT1, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin", "unInitUIUpdateTask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewT1.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewT1, "com/tencent/mm/plugin/finder/replay/plugin/ReplayTransitionLazyPlugin", "unInitUIUpdateTask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
