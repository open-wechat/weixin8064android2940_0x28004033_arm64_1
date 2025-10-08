package s65;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public final class r0 {

    /* renamed from: b, reason: collision with root package name */
    public static long f352607b;

    /* renamed from: c, reason: collision with root package name */
    public static long f352608c;

    /* renamed from: d, reason: collision with root package name */
    public static int f352609d;

    /* renamed from: e, reason: collision with root package name */
    public static int f352610e;

    /* renamed from: h, reason: collision with root package name */
    public static final di5.a f352613h;

    /* renamed from: i, reason: collision with root package name */
    public static final di5.a f352614i;

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f352606a = new r0();

    /* renamed from: f, reason: collision with root package name */
    public static final Rect f352611f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    public static boolean f352612g = true;

    static {
        a1.f(k0.f352541d);
        f352613h = q0.f352586d;
        f352614i = p0.f352580d;
    }

    public static final void a(r0 r0Var, View view, b1 b1Var) {
        r0Var.getClass();
        n0 n0Var = b1Var.f352354e;
        float exposePercent = n0Var != null ? n0Var.getExposePercent(view) : 0.0f;
        boolean globalVisibleRect = view.getGlobalVisibleRect(f352611f);
        float fWidth = (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) ? 0.0f : (r4.width() * r4.height()) / (view.getMeasuredWidth() * view.getMeasuredHeight());
        n0 n0Var2 = b1Var.f352354e;
        boolean additionalCondition = n0Var2 != null ? n0Var2.getAdditionalCondition(view) : true;
        boolean zIsShown = view.isShown();
        r0 r0Var2 = f352606a;
        boolean z16 = false;
        if (zIsShown && view.getAlpha() > 0.0f && view.getParent() != null && globalVisibleRect && view.hasWindowFocus()) {
            if (((exposePercent == 0.0f) || fWidth >= exposePercent) && additionalCondition) {
                n0 n0Var3 = b1Var.f352354e;
                long exposedId = n0Var3 != null ? n0Var3.getExposedId(view) : -1L;
                r0Var2.c(view, b1Var);
                long j16 = b1Var.f352352c;
                if (j16 != exposedId) {
                    n0 n0Var4 = b1Var.f352354e;
                    if (n0Var4 != null) {
                        n0Var4.onViewExposed(b1Var.f352350a, j16, exposedId, true);
                    }
                    b1Var.f352352c = exposedId;
                    return;
                }
                return;
            }
        }
        if (b1Var.f352352c != -1) {
            r0Var2.c(view, b1Var);
            n0 n0Var5 = b1Var.f352354e;
            if (n0Var5 != null) {
                n0Var5.onViewExposed(b1Var.f352350a, b1Var.f352352c, -1L, false);
            }
            b1Var.f352352c = -1L;
        }
        if (b1Var.f352358i) {
            return;
        }
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && activity.isDestroyed()) {
            z16 = true;
        }
        if (z16) {
            if (b1Var.f352357h == 0) {
                b1Var.f352357h = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - b1Var.f352357h > 5000) {
                b1Var.f352358i = true;
                com.tencent.mm.sdk.platformtools.m2.s("ExposeElves", "[checkLeak] leak view=" + view, null);
            }
        }
    }

    public static final void b(r0 r0Var, String str) {
        r0Var.getClass();
        Looper mainLooper = Looper.getMainLooper();
        kotlin.jvm.internal.o.f(mainLooper, "getMainLooper(...)");
        if (!(a1.e(mainLooper) instanceof l0)) {
            Looper mainLooper2 = Looper.getMainLooper();
            kotlin.jvm.internal.o.f(mainLooper2, "getMainLooper(...)");
            Looper.getMainLooper().setMessageLogging(new l0(a1.e(mainLooper2)));
        }
        com.tencent.mm.sdk.platformtools.m2.j("ExposeElves", "[checkSetLogging] source=" + str, null);
    }

    public final void c(View parent, b1 b1Var) {
        o0 o0Var = b1Var.f352355f;
        if (o0Var == null) {
            return;
        }
        u0 u0Var = (u0) o0Var;
        if ((u0Var.f352645c && u0Var.f352646d.f292775d == 2) || !(parent instanceof ViewGroup)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        ViewGroup viewGroup = (ViewGroup) parent;
        int childCount = viewGroup.getChildCount();
        long j16 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            kotlin.jvm.internal.o.d(childAt);
            RecyclerView recyclerView = u0Var.f352644b;
            androidx.recyclerview.widget.h3 h3VarL0 = recyclerView.l0(childAt);
            m0 m0Var = u0Var.f352643a;
            long jC = m0Var.c(h3VarL0);
            float fB = m0Var.b(childAt);
            boolean globalVisibleRect = childAt.getGlobalVisibleRect(f352611f);
            float fWidth = (childAt.getMeasuredWidth() <= 0 || childAt.getMeasuredHeight() <= 0) ? 0.0f : (r4.width() * r4.height()) / (childAt.getMeasuredWidth() * childAt.getMeasuredHeight());
            if (childAt.isShown() && childAt.getAlpha() > 0.0f && childAt.hasWindowFocus() && globalVisibleRect) {
                if (((fB == 0.0f) || fWidth >= fB) && m0Var.a(recyclerView.l0(childAt))) {
                    linkedList.add(childAt);
                    j16 += jC;
                }
            }
        }
        if (b1Var.f352356g == j16) {
            return;
        }
        b1Var.f352356g = j16;
        o0 o0Var2 = b1Var.f352355f;
        if (o0Var2 == null) {
            return;
        }
        u0 u0Var2 = (u0) o0Var2;
        kotlin.jvm.internal.o.g(parent, "parent");
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            RecyclerView recyclerView2 = u0Var2.f352644b;
            if (!zHasNext) {
                u0Var2.f352643a.e(recyclerView2, linkedList2);
                return;
            } else {
                androidx.recyclerview.widget.h3 h3VarL02 = recyclerView2.l0((View) it.next());
                if (h3VarL02 != null) {
                    linkedList2.add(h3VarL02);
                }
            }
        }
    }
}
