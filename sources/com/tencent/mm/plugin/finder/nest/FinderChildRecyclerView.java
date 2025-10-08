package com.tencent.mm.plugin.finder.nest;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import gi2.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ld2.w0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eB#\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001f\u001a\u00020\t\u00a2\u0006\u0004\b\u001d\u0010 R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/finder/nest/FinderChildRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "", "e2", "Z", "isStartFling", "()Z", "setStartFling", "(Z)V", "", "f2", "I", "getTotalDy", "()I", "setTotalDy", "(I)V", "totalDy", "Lcom/tencent/mm/plugin/finder/nest/FinderParentRecyclerView;", "g2", "Lcom/tencent/mm/plugin/finder/nest/FinderParentRecyclerView;", "getMFinderParentRecyclerView", "()Lcom/tencent/mm/plugin/finder/nest/FinderParentRecyclerView;", "setMFinderParentRecyclerView", "(Lcom/tencent/mm/plugin/finder/nest/FinderParentRecyclerView;)V", "mFinderParentRecyclerView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderChildRecyclerView extends WxRecyclerView {

    /* renamed from: c2 */
    public final w0 f115291c2;

    /* renamed from: d2 */
    public int f115292d2;

    /* renamed from: e2, reason: from kotlin metadata */
    public boolean isStartFling;

    /* renamed from: f2, reason: from kotlin metadata */
    public int totalDy;

    /* renamed from: g2, reason: from kotlin metadata */
    public FinderParentRecyclerView mFinderParentRecyclerView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderChildRecyclerView(Context context, AttributeSet attributeSet) {
        int i16;
        super(context, attributeSet);
        o.g(context, "context");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        w0 w0Var = new w0(context2);
        this.f115291c2 = w0Var;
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
        setOverScrollMode(2);
        f(new a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.f115292d2 = 0;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean f1() {
        return !canScrollVertically(-1);
    }

    public final FinderParentRecyclerView getMFinderParentRecyclerView() {
        return this.mFinderParentRecyclerView;
    }

    public final int getTotalDy() {
        return this.totalDy;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public boolean q0(int i16, int i17) {
        if (!this.f7589x) {
            return false;
        }
        boolean zQ0 = super.q0(i16, i17);
        if (!zQ0 || i17 >= 0) {
            this.f115292d2 = 0;
        } else {
            this.isStartFling = true;
            this.f115292d2 = i17;
        }
        return zQ0;
    }

    public final void setMFinderParentRecyclerView(FinderParentRecyclerView finderParentRecyclerView) {
        this.mFinderParentRecyclerView = finderParentRecyclerView;
    }

    public final void setStartFling(boolean z16) {
        this.isStartFling = z16;
    }

    public final void setTotalDy(int i16) {
        this.totalDy = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderChildRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        int i17;
        super(context, attributeSet, i16);
        o.g(context, "context");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        w0 w0Var = new w0(context2);
        this.f115291c2 = w0Var;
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
        setOverScrollMode(2);
        f(new a(this));
    }
}
