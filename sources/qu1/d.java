package qu1;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;

/* loaded from: classes10.dex */
public final class d implements s2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f340177d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f340178e;

    /* renamed from: f, reason: collision with root package name */
    public int f340179f;

    /* renamed from: g, reason: collision with root package name */
    public int f340180g;

    /* renamed from: h, reason: collision with root package name */
    public int f340181h;

    /* renamed from: i, reason: collision with root package name */
    public int f340182i;

    /* renamed from: m, reason: collision with root package name */
    public final int f340183m;

    /* renamed from: n, reason: collision with root package name */
    public b f340184n;

    /* renamed from: o, reason: collision with root package name */
    public RecyclerView f340185o;

    /* renamed from: p, reason: collision with root package name */
    public a f340186p;

    /* renamed from: q, reason: collision with root package name */
    public GridLayoutManager f340187q;

    /* renamed from: r, reason: collision with root package name */
    public final int f340188r;

    /* renamed from: s, reason: collision with root package name */
    public long f340189s;

    /* renamed from: t, reason: collision with root package name */
    public final c f340190t;

    public d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f340181h = -1;
        this.f340182i = -1;
        this.f340183m = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f340184n = b.f340172d;
        this.f340188r = s65.x.a(context, 800.0f);
        this.f340190t = new c(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0195  */
    @Override // androidx.recyclerview.widget.s2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.recyclerview.widget.RecyclerView r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.d.a(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2  */
    @Override // androidx.recyclerview.widget.s2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(androidx.recyclerview.widget.RecyclerView r7, android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.d.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
        if (z16) {
            this.f340178e = Boolean.FALSE;
        }
    }

    public final int d(float f16, float f17) {
        RecyclerView recyclerView = this.f340185o;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        View viewJ0 = recyclerView.j0(f16, f17);
        if (viewJ0 == null) {
            return -1;
        }
        GridLayoutManager gridLayoutManager = this.f340187q;
        if (gridLayoutManager != null) {
            return gridLayoutManager.getPosition(viewJ0);
        }
        kotlin.jvm.internal.o.o("layoutManager");
        throw null;
    }
}
