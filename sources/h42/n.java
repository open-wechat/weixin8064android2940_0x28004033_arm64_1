package h42;

import ah0.z;
import android.graphics.Rect;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e2;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public abstract class n extends e {

    /* renamed from: b, reason: collision with root package name */
    public final int f258938b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f258939c;

    /* renamed from: d, reason: collision with root package name */
    public int f258940d;

    /* renamed from: e, reason: collision with root package name */
    public int f258941e;

    /* renamed from: f, reason: collision with root package name */
    public final int f258942f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f258943g;

    /* renamed from: h, reason: collision with root package name */
    public int f258944h;

    /* renamed from: i, reason: collision with root package name */
    public int f258945i;

    /* renamed from: j, reason: collision with root package name */
    public int f258946j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f258947k;

    /* renamed from: l, reason: collision with root package name */
    public int f258948l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f258949m;

    /* renamed from: n, reason: collision with root package name */
    public final long f258950n;

    /* renamed from: o, reason: collision with root package name */
    public final e2 f258951o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f258952p;

    /* renamed from: q, reason: collision with root package name */
    public final q3 f258953q;

    public n(c cVar) {
        super(cVar);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(a3.f181960a);
        kotlin.jvm.internal.o.f(viewConfiguration, "get(...)");
        this.f258938b = a3.f181960a.getResources().getDisplayMetrics().heightPixels;
        this.f258939c = new Rect();
        this.f258940d = Integer.MAX_VALUE;
        this.f258941e = Integer.MAX_VALUE;
        this.f258942f = viewConfiguration.getScaledTouchSlop();
        ((oa0.s) n0.c(oa0.s.class)).getClass();
        this.f258943g = true;
        this.f258947k = new int[5];
        this.f258950n = 500L;
        this.f258951o = new f(this);
        this.f258952p = new m(this);
        this.f258953q = new g(this, Looper.getMainLooper());
    }

    public static final /* synthetic */ String b(n nVar) {
        nVar.getClass();
        return "Finder.FinderFeedFlowEventSubscriber";
    }

    public abstract a c(RecyclerView recyclerView, int i16);

    public void d(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f258949m = recyclerView;
        recyclerView.f(new h(this));
        recyclerView.O(new j(recyclerView, this));
        c2 adapter = recyclerView.getAdapter();
        if (adapter == null || !(adapter instanceof WxRecyclerAdapter)) {
            return;
        }
        adapter.registerAdapterDataObserver(this.f258951o);
    }

    public void e() {
        x3.l(this.f258952p);
        this.f258953q.removeMessages(0);
        RecyclerView recyclerView = this.f258949m;
        if (recyclerView != null) {
            g(recyclerView, 10);
        }
        m2.j("Finder.FinderFeedFlowEventSubscriber", "onInvisible " + this.f258940d + ' ' + this.f258941e, null);
    }

    public void f() {
        m2.j("Finder.FinderFeedFlowEventSubscriber", "onVisible " + this.f258940d + ' ' + this.f258941e, null);
        this.f258940d = Integer.MAX_VALUE;
        this.f258941e = Integer.MAX_VALUE;
        x3.i(this.f258952p, 200L);
        RecyclerView recyclerView = this.f258949m;
        if (recyclerView != null) {
            g(recyclerView, 7);
        }
    }

    public void g(RecyclerView recyclerView, int i16) {
        a aVarC;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            aVarC = c(recyclerView, i16);
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis2 >= 50) {
                m2.s("Finder.FinderFeedFlowEventSubscriber", "[checkUICost] " + ("what are you doing? guy! This operation is so slow in ui thread.[" + jUptimeMillis2 + "ms]"), null);
            }
        } else {
            aVarC = c(recyclerView, i16);
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        boolean z16 = false;
        if (layoutManager != null && !layoutManager.isAttachedToWindow()) {
            z16 = true;
        }
        if (z16 && (i16 == 10 || i16 == 7)) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.J6).getValue()).p()).intValue() == 1) {
                ah0.v.T(0L, new k(this, aVarC));
                m2.j("Finder.FinderFeedFlowEventSubscriber", "publish event but recyclerView is detached, newState:" + i16, null);
                z.a(np2.b.f313277b, "unfocusNotCalled", false, null, null, false, false, null, 124, null);
                return;
            }
        }
        recyclerView.post(new l(this, aVarC));
    }
}
