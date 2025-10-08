package androidx.compose.ui.platform;

import android.graphics.Region;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class x extends g4.c {
    public static final int[] D = {R.id.f39091c5, R.id.f39092c6, R.id.f39102cg, R.id.f39113cr, R.id.f39116cu, R.id.f39117cv, R.id.f39118cw, R.id.f39119cx, R.id.f39120cy, R.id.f39121cz, R.id.f39093c7, R.id.f39094c8, R.id.f39095c9, R.id.c_, R.id.f39096ca, R.id.f39097cb, R.id.f39098cc, R.id.f39099cd, R.id.f39100ce, R.id.f39101cf, R.id.f39103ch, R.id.f39104ci, R.id.f39105cj, R.id.f39106ck, R.id.f39107cl, R.id.f39108cm, R.id.f39109cn, R.id.f39110co, R.id.f39111cp, R.id.f39112cq, R.id.f39114cs, R.id.f39115ct};
    public final Runnable A;
    public final List B;
    public final di5.l C;

    /* renamed from: e, reason: collision with root package name */
    public final AndroidComposeView f6480e;

    /* renamed from: f, reason: collision with root package name */
    public int f6481f;

    /* renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f6482g;

    /* renamed from: h, reason: collision with root package name */
    public final Handler f6483h;

    /* renamed from: i, reason: collision with root package name */
    public final h4.p f6484i;

    /* renamed from: m, reason: collision with root package name */
    public int f6485m;

    /* renamed from: n, reason: collision with root package name */
    public final t0.o f6486n;

    /* renamed from: o, reason: collision with root package name */
    public final t0.o f6487o;

    /* renamed from: p, reason: collision with root package name */
    public int f6488p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f6489q;

    /* renamed from: r, reason: collision with root package name */
    public final t0.d f6490r;

    /* renamed from: s, reason: collision with root package name */
    public final zk5.w f6491s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6492t;

    /* renamed from: u, reason: collision with root package name */
    public c0 f6493u;

    /* renamed from: v, reason: collision with root package name */
    public Map f6494v;

    /* renamed from: w, reason: collision with root package name */
    public final t0.d f6495w;

    /* renamed from: x, reason: collision with root package name */
    public final Map f6496x;

    /* renamed from: y, reason: collision with root package name */
    public d0 f6497y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f6498z;

    public x(AndroidComposeView view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f6480e = view;
        this.f6481f = Integer.MIN_VALUE;
        Object systemService = view.getContext().getSystemService("accessibility");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        }
        this.f6482g = (AccessibilityManager) systemService;
        this.f6483h = new Handler(Looper.getMainLooper());
        this.f6484i = new h4.p(new b0(this));
        this.f6485m = Integer.MIN_VALUE;
        this.f6486n = new t0.o();
        this.f6487o = new t0.o();
        this.f6488p = -1;
        this.f6490r = new t0.d(0);
        this.f6491s = zk5.z.a(-1, null, null, 6, null);
        this.f6492t = true;
        ph5.q0 q0Var = ph5.q0.f327432d;
        this.f6494v = q0Var;
        this.f6495w = new t0.d(0);
        this.f6496x = new LinkedHashMap();
        this.f6497y = new d0(view.getSemanticsOwner().a(), q0Var);
        view.addOnAttachStateChangeListener(new y(this));
        this.A = new Runnable() { // from class: androidx.compose.ui.platform.x$$a
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:191:0x04f0  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00f8  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 1627
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x$$a.run():void");
            }
        };
        this.B = new ArrayList();
        this.C = new g0(this);
    }

    public static final boolean l(u2.i iVar, float f16) {
        return (f16 < 0.0f && ((Number) iVar.f369047a.invoke()).floatValue() > 0.0f) || (f16 > 0.0f && ((Number) iVar.f369047a.invoke()).floatValue() < ((Number) iVar.f369048b.invoke()).floatValue());
    }

    public static final float m(float f16, float f17) {
        if (Math.signum(f16) == Math.signum(f17)) {
            return Math.abs(f16) < Math.abs(f17) ? f16 : f17;
        }
        return 0.0f;
    }

    public static final boolean n(u2.i iVar) {
        float fFloatValue = ((Number) iVar.f369047a.invoke()).floatValue();
        boolean z16 = iVar.f369049c;
        return (fFloatValue > 0.0f && !z16) || (((Number) iVar.f369047a.invoke()).floatValue() < ((Number) iVar.f369048b.invoke()).floatValue() && z16);
    }

    public static final boolean o(u2.i iVar) {
        float fFloatValue = ((Number) iVar.f369047a.invoke()).floatValue();
        float fFloatValue2 = ((Number) iVar.f369048b.invoke()).floatValue();
        boolean z16 = iVar.f369049c;
        return (fFloatValue < fFloatValue2 && !z16) || (((Number) iVar.f369047a.invoke()).floatValue() > 0.0f && z16);
    }

    public static /* synthetic */ boolean s(x xVar, int i16, int i17, Integer num, List list, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            num = null;
        }
        if ((i18 & 8) != 0) {
            list = null;
        }
        return xVar.r(i16, i17, num, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:13:0x0033, B:25:0x0069, B:29:0x007e, B:31:0x0086, B:34:0x0093, B:36:0x0098, B:37:0x00a7, B:39:0x00ae, B:40:0x00b7, B:18:0x004d), top: B:49:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c8 -> B:14:0x0036). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(boolean r10, int r11, long r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.b(boolean, int, long):boolean");
    }

    public final AccessibilityEvent c(int i16, int i17) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i17);
        kotlin.jvm.internal.o.f(accessibilityEventObtain, "obtain(eventType)");
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.f6480e;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i16);
        z3 z3Var = (z3) g().get(Integer.valueOf(i16));
        if (z3Var != null) {
            accessibilityEventObtain.setPassword(z3Var.f6526a.f().d(u2.h0.f369044x));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent d(int i16, Integer num, Integer num2, Integer num3, String str) {
        AccessibilityEvent accessibilityEventC = c(i16, 8192);
        if (num != null) {
            accessibilityEventC.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventC.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventC.setItemCount(num3.intValue());
        }
        if (str != null) {
            accessibilityEventC.getText().add(str);
        }
        return accessibilityEventC;
    }

    public final int e(u2.x xVar) {
        u2.k kVar = xVar.f369101e;
        u2.n0 n0Var = u2.h0.f369021a;
        if (!kVar.d(u2.h0.f369021a)) {
            u2.n0 n0Var2 = u2.h0.f369040t;
            u2.k kVar2 = xVar.f369101e;
            if (kVar2.d(n0Var2)) {
                return w2.m1.c(((w2.m1) kVar2.e(n0Var2)).f388580a);
            }
        }
        return this.f6488p;
    }

    public final int f(u2.x xVar) {
        u2.k kVar = xVar.f369101e;
        u2.n0 n0Var = u2.h0.f369021a;
        if (!kVar.d(u2.h0.f369021a)) {
            u2.n0 n0Var2 = u2.h0.f369040t;
            u2.k kVar2 = xVar.f369101e;
            if (kVar2.d(n0Var2)) {
                return (int) (((w2.m1) kVar2.e(n0Var2)).f388580a >> 32);
            }
        }
        return this.f6488p;
    }

    public final Map g() {
        if (this.f6492t) {
            u2.z semanticsOwner = this.f6480e.getSemanticsOwner();
            kotlin.jvm.internal.o.g(semanticsOwner, "<this>");
            u2.x xVarA = semanticsOwner.a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            q2.w wVar = xVarA.f369103g;
            if (wVar.A && wVar.x()) {
                Region region = new Region();
                region.set(a2.t0.a(xVarA.d()));
                h0.d(region, xVarA, linkedHashMap, xVarA);
            }
            this.f6494v = linkedHashMap;
            this.f6492t = false;
        }
        return this.f6494v;
    }

    @Override // g4.c
    public h4.p getAccessibilityNodeProvider(View host) {
        kotlin.jvm.internal.o.g(host, "host");
        return this.f6484i;
    }

    public final String h(u2.x xVar) {
        w2.d dVar;
        if (xVar == null) {
            return null;
        }
        u2.n0 n0Var = u2.h0.f369021a;
        u2.n0 n0Var2 = u2.h0.f369021a;
        u2.k kVar = xVar.f369101e;
        if (kVar.d(n0Var2)) {
            return v1.w.a((List) kVar.e(n0Var2), ",", null, null, 0, null, null, 62, null);
        }
        if (h0.e(xVar)) {
            w2.d dVarI = i(kVar);
            if (dVarI != null) {
                return dVarI.f388478d;
            }
            return null;
        }
        List list = (List) u2.l.a(kVar, u2.h0.f369038r);
        if (list == null || (dVar = (w2.d) ph5.n0.X(list)) == null) {
            return null;
        }
        return dVar.f388478d;
    }

    public final w2.d i(u2.k kVar) {
        u2.n0 n0Var = u2.h0.f369021a;
        return (w2.d) u2.l.a(kVar, u2.h0.f369039s);
    }

    public final boolean j() {
        AccessibilityManager accessibilityManager = this.f6482g;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public final void k(q2.w wVar) {
        if (this.f6490r.add(wVar)) {
            ((zk5.o) this.f6491s).g(oh5.f0.f319900a);
        }
    }

    public final int p(int i16) {
        if (i16 == this.f6480e.getSemanticsOwner().a().f369102f) {
            return -1;
        }
        return i16;
    }

    public final boolean q(AccessibilityEvent accessibilityEvent) {
        if (!j()) {
            return false;
        }
        View view = this.f6480e;
        return view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean r(int i16, int i17, Integer num, List list) {
        if (i16 == Integer.MIN_VALUE || !j()) {
            return false;
        }
        AccessibilityEvent accessibilityEventC = c(i16, i17);
        if (num != null) {
            accessibilityEventC.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventC.setContentDescription(v1.w.a(list, ",", null, null, 0, null, null, 62, null));
        }
        return q(accessibilityEventC);
    }

    public final void t(int i16, int i17, String str) {
        AccessibilityEvent accessibilityEventC = c(p(i16), 32);
        accessibilityEventC.setContentChangeTypes(i17);
        if (str != null) {
            accessibilityEventC.getText().add(str);
        }
        q(accessibilityEventC);
    }

    public final void u(int i16) {
        c0 c0Var = this.f6493u;
        if (c0Var != null) {
            u2.x xVar = c0Var.f6203a;
            if (i16 != xVar.f369102f) {
                return;
            }
            if (SystemClock.uptimeMillis() - c0Var.f6208f <= 1000) {
                AccessibilityEvent accessibilityEventC = c(p(xVar.f369102f), 131072);
                accessibilityEventC.setFromIndex(c0Var.f6206d);
                accessibilityEventC.setToIndex(c0Var.f6207e);
                accessibilityEventC.setAction(c0Var.f6204b);
                accessibilityEventC.setMovementGranularity(c0Var.f6205c);
                accessibilityEventC.getText().add(h(xVar));
                q(accessibilityEventC);
            }
        }
        this.f6493u = null;
    }

    public final void v(u2.x xVar, d0 d0Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listH = xVar.h();
        int size = listH.size();
        int i16 = 0;
        while (true) {
            q2.w wVar = xVar.f369103g;
            if (i16 >= size) {
                Iterator it = d0Var.f6218b.iterator();
                while (it.hasNext()) {
                    if (!linkedHashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                        k(wVar);
                        return;
                    }
                }
                List listH2 = xVar.h();
                int size2 = listH2.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    u2.x xVar2 = (u2.x) listH2.get(i17);
                    if (g().containsKey(Integer.valueOf(xVar2.f369102f))) {
                        Object obj = ((LinkedHashMap) this.f6496x).get(Integer.valueOf(xVar2.f369102f));
                        kotlin.jvm.internal.o.d(obj);
                        v(xVar2, (d0) obj);
                    }
                }
                return;
            }
            u2.x xVar3 = (u2.x) listH.get(i16);
            if (g().containsKey(Integer.valueOf(xVar3.f369102f))) {
                Set set = d0Var.f6218b;
                int i18 = xVar3.f369102f;
                if (!set.contains(Integer.valueOf(i18))) {
                    k(wVar);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(i18));
            }
            i16++;
        }
    }

    public final void w(q2.w wVar, t0.d dVar) {
        u2.m mVarD;
        u2.k kVarC;
        if (wVar.x() && !this.f6480e.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(wVar)) {
            u2.m mVarD2 = u2.y.d(wVar);
            q2.w wVar2 = null;
            if (mVarD2 == null) {
                q2.w wVarN = wVar.n();
                while (true) {
                    if (wVarN == null) {
                        wVarN = null;
                        break;
                    } else {
                        if (Boolean.valueOf(u2.y.d(wVarN) != null).booleanValue()) {
                            break;
                        } else {
                            wVarN = wVarN.n();
                        }
                    }
                }
                mVarD2 = wVarN != null ? u2.y.d(wVarN) : null;
                if (mVarD2 == null) {
                    return;
                }
            }
            if (!mVarD2.c().f369069e) {
                q2.w wVarN2 = wVar.n();
                while (true) {
                    if (wVarN2 == null) {
                        break;
                    }
                    u2.m mVarD3 = u2.y.d(wVarN2);
                    if (Boolean.valueOf((mVarD3 == null || (kVarC = mVarD3.c()) == null || !kVarC.f369069e) ? false : true).booleanValue()) {
                        wVar2 = wVarN2;
                        break;
                    }
                    wVarN2 = wVarN2.n();
                }
                if (wVar2 != null && (mVarD = u2.y.d(wVar2)) != null) {
                    mVarD2 = mVarD;
                }
            }
            int i16 = ((u2.p) ((u2.n) mVarD2.f332454e)).f369088d;
            if (dVar.add(Integer.valueOf(i16))) {
                s(this, p(i16), 2048, 1, null, 8, null);
            }
        }
    }

    public final boolean x(u2.x xVar, int i16, int i17, boolean z16) {
        String strH;
        u2.k kVar = xVar.f369101e;
        u2.n0 n0Var = u2.j.f369051a;
        u2.n0 n0Var2 = u2.j.f369057g;
        if (kVar.d(n0Var2) && h0.a(xVar)) {
            di5.q qVar = (di5.q) ((u2.a) xVar.f369101e.e(n0Var2)).f368996b;
            if (qVar != null) {
                return ((Boolean) qVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16))).booleanValue();
            }
            return false;
        }
        if ((i16 == i17 && i17 == this.f6488p) || (strH = h(xVar)) == null) {
            return false;
        }
        if (i16 < 0 || i16 != i17 || i17 > strH.length()) {
            i16 = -1;
        }
        this.f6488p = i16;
        boolean z17 = strH.length() > 0;
        int i18 = xVar.f369102f;
        q(d(p(i18), z17 ? Integer.valueOf(this.f6488p) : null, z17 ? Integer.valueOf(this.f6488p) : null, z17 ? Integer.valueOf(strH.length()) : null, strH));
        u(i18);
        return true;
    }

    public final CharSequence y(CharSequence charSequence, int i16) {
        boolean z16 = true;
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (charSequence != null && charSequence.length() != 0) {
            z16 = false;
        }
        if (z16 || charSequence.length() <= i16) {
            return charSequence;
        }
        int i17 = i16 - 1;
        if (Character.isHighSurrogate(charSequence.charAt(i17)) && Character.isLowSurrogate(charSequence.charAt(i16))) {
            i16 = i17;
        }
        return charSequence.subSequence(0, i16);
    }

    public final void z(int i16) {
        int i17 = this.f6481f;
        if (i17 == i16) {
            return;
        }
        this.f6481f = i16;
        s(this, i16, 128, null, null, 12, null);
        s(this, i17, 256, null, null, 12, null);
    }
}
