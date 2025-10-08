package com.tencent.mm.plugin.finder.nest;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import c75.r;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragment;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import fh2.j;
import gi2.b;
import gi2.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ld2.w0;
import tg2.h;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0018\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/nest/FinderParentRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "", "can", "Loh5/f0;", "setCanScrollVertically", "", "e2", "I", "getTotalDy", "()I", "setTotalDy", "(I)V", "totalDy", "f2", "Z", "isStartFling", "()Z", "setStartFling", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderParentRecyclerView extends WxRecyclerView {

    /* renamed from: i2, reason: collision with root package name */
    public static final /* synthetic */ int f115296i2 = 0;

    /* renamed from: c2, reason: collision with root package name */
    public final w0 f115297c2;

    /* renamed from: d2, reason: collision with root package name */
    public float f115298d2;

    /* renamed from: e2, reason: collision with root package name and from kotlin metadata */
    public int totalDy;

    /* renamed from: f2, reason: collision with root package name and from kotlin metadata */
    public boolean isStartFling;

    /* renamed from: g2, reason: collision with root package name */
    public int f115301g2;

    /* renamed from: h2, reason: collision with root package name */
    public final AtomicBoolean f115302h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderParentRecyclerView(Context context, AttributeSet attributeSet) {
        int i16;
        super(context, attributeSet);
        o.g(context, "context");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        w0 w0Var = new w0(context2);
        this.f115297c2 = w0Var;
        Context context3 = getContext();
        int iC = nk.c(context3 == null ? a3.f181960a : context3);
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            i16 = (i18 >= i17 ? i18 : i17) - iC;
        }
        w0Var.b(i16 * 4);
        this.f115302h2 = new AtomicBoolean(true);
        f(new b(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.f115301g2 = 0;
        }
        if (motionEvent != null && motionEvent.getAction() != 2) {
            this.f115298d2 = 0.0f;
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    public FinderChildRecyclerView f1() {
        LiveStreamTabFragment liveStreamTabFragmentO;
        Object adapter = getAdapter();
        c cVar = adapter instanceof c ? (c) adapter : null;
        if (cVar == null) {
            return null;
        }
        r rVarS0 = ((h) cVar).s0(-4998);
        j jVar = rVarS0 instanceof j ? (j) rVarS0 : null;
        if (jVar == null || (liveStreamTabFragmentO = jVar.o()) == null) {
            return null;
        }
        return liveStreamTabFragmentO.f115148o;
    }

    public boolean g1() {
        return true ^ canScrollVertically(1);
    }

    public final int getTotalDy() {
        return this.totalDy;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        o.g(target, "target");
        FinderChildRecyclerView finderChildRecyclerViewF1 = f1();
        boolean z16 = f17 > 0.0f && !g1();
        boolean z17 = f17 < 0.0f && finderChildRecyclerViewF1 != null && finderChildRecyclerViewF1.f1();
        String str = z.f182616a;
        if (!z16 && !z17) {
            return false;
        }
        q0(0, (int) f17);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        FinderChildRecyclerView finderChildRecyclerViewF1 = f1();
        boolean z16 = i17 > 0 && !g1();
        boolean z17 = i17 < 0 && finderChildRecyclerViewF1 != null && finderChildRecyclerViewF1.f1();
        String str = z.f182616a;
        if (z16 || z17) {
            scrollBy(0, i17);
            consumed[1] = i17;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        return target instanceof FinderChildRecyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent e16) {
        o.g(e16, "e");
        if (this.f115298d2 == 0.0f) {
            this.f115298d2 = e16.getY();
        }
        FinderChildRecyclerView finderChildRecyclerViewF1 = f1();
        if (g1() && finderChildRecyclerViewF1 != null) {
            int y16 = (int) (this.f115298d2 - e16.getY());
            finderChildRecyclerViewF1.scrollBy(0, y16);
            m2.j("FinderParentRecyclerView", "onTouchEvent nestScroll deltaY: " + y16, null);
        }
        if (e16.getAction() == 1) {
            if (finderChildRecyclerViewF1 != null && finderChildRecyclerViewF1.f1()) {
                setCanScrollVertically(true);
            }
        }
        this.f115298d2 = e16.getY();
        try {
            return super.onTouchEvent(e16);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public boolean q0(int i16, int i17) {
        boolean zQ0 = super.q0(i16, i17);
        if (!zQ0 || i17 <= 0) {
            this.f115301g2 = 0;
        } else {
            this.isStartFling = true;
            this.f115301g2 = i17;
        }
        return zQ0;
    }

    public final void setCanScrollVertically(boolean z16) {
        this.f115302h2.set(z16);
        m2.j("FinderParentRecyclerView", "setCanScrollVertically: " + z16, null);
    }

    public final void setStartFling(boolean z16) {
        this.isStartFling = z16;
    }

    public final void setTotalDy(int i16) {
        this.totalDy = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderParentRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        int i17;
        super(context, attributeSet, i16);
        o.g(context, "context");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        w0 w0Var = new w0(context2);
        this.f115297c2 = w0Var;
        Context context3 = getContext();
        int iC = nk.c(context3 == null ? a3.f181960a : context3);
        Point pointB = nk.b(a3.f181960a);
        int i18 = pointB.x;
        int i19 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = z.f182616a;
        if (z16) {
            i17 = i19 - iC;
        } else {
            i17 = (i19 >= i18 ? i19 : i18) - iC;
        }
        w0Var.b(i17 * 4);
        this.f115302h2 = new AtomicBoolean(true);
        f(new b(this));
    }
}
