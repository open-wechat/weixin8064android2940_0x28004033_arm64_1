package com.tencent.mm.plugin.finder.live.multistream;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import di5.l;
import di5.p;
import ec2.b;
import ec2.s;
import gb2.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import ld2.u;
import qb2.nc;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u0014\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J \u0010\t\u001a\u00020\u00032\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/multistream/MultiStreamRecyclerView;", "Lcom/tencent/mm/plugin/finder/event/recyclerview/FinderRecyclerView;", "Lkotlin/Function0;", "Loh5/f0;", "itemClick", "setRecyclerClick", "Lkotlin/Function2;", "", "doubleClick", "setRecyclerDoubleClick", "", "alpha", "setAlpha", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MultiStreamRecyclerView extends FinderRecyclerView {

    /* renamed from: p2, reason: collision with root package name */
    public int f105869p2;

    /* renamed from: q2, reason: collision with root package name */
    public int f105870q2;

    /* renamed from: r2, reason: collision with root package name */
    public a f105871r2;

    /* renamed from: s2, reason: collision with root package name */
    public p f105872s2;

    /* renamed from: t2, reason: collision with root package name */
    public l f105873t2;

    /* renamed from: u2, reason: collision with root package name */
    public a f105874u2;

    /* renamed from: v2, reason: collision with root package name */
    public final a0 f105875v2;

    /* renamed from: w2, reason: collision with root package name */
    public q2 f105876w2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiStreamRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        if (getContext() instanceof FinderLiveVisitorWithoutAffinityUI) {
            a0 a0Var = new a0();
            this.f105875v2 = a0Var;
            a0Var.b(this);
        }
    }

    @Override // com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l lVar = this.f105873t2;
        if (lVar != null) {
            lVar.invoke(motionEvent);
        }
        a aVar = this.f105874u2;
        if (aVar != null && ((Boolean) aVar.invoke()).booleanValue()) {
            return false;
        }
        c2 adapter = getAdapter();
        q2 q2VarO = null;
        b bVar = adapter instanceof b ? (b) adapter : null;
        if (bVar != null && bVar.f220404d.size() < 2) {
            a0 a0Var = this.f105875v2;
            if (a0Var != null && a0Var.a(motionEvent)) {
                return true;
            }
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f105869p2 = (int) motionEvent.getX();
            this.f105870q2 = (int) motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
            DraggableConstraintLayout draggableConstraintLayout = (DraggableConstraintLayout) getRootView().findViewById(R.id.mw9);
            if (draggableConstraintLayout != null) {
                draggableConstraintLayout.setNeedIntercept(false);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            getParent().requestDisallowInterceptTouchEvent((((double) 180) * Math.atan2((double) Math.abs(((int) motionEvent.getX()) - this.f105869p2), (double) Math.abs(((int) motionEvent.getY()) - this.f105870q2))) / 3.141592653589793d >= 30.0d);
        } else {
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                int x16 = (int) motionEvent.getX();
                int y16 = (int) motionEvent.getY();
                int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                if (Math.abs(x16 - this.f105869p2) > scaledTouchSlop || Math.abs(y16 - this.f105870q2) > scaledTouchSlop) {
                    q2 q2Var = this.f105876w2;
                    if (q2Var != null) {
                        o2.a(q2Var, null, 1, null);
                    }
                } else {
                    StringBuilder sb6 = new StringBuilder("[ACTION_UP] doubleClickJob = ");
                    sb6.append(this.f105876w2);
                    sb6.append(", isActive = ");
                    q2 q2Var2 = this.f105876w2;
                    sb6.append(q2Var2 != null ? Boolean.valueOf(q2Var2.a()) : null);
                    m2.j("MultiStreamRecyclerView", sb6.toString(), null);
                    q2 q2Var3 = this.f105876w2;
                    if (q2Var3 != null && q2Var3.a()) {
                        q2 q2Var4 = this.f105876w2;
                        if (q2Var4 != null) {
                            o2.a(q2Var4, null, 1, null);
                        }
                        p pVar = this.f105872s2;
                        if (pVar != null) {
                            pVar.invoke(Integer.valueOf(x16), Integer.valueOf(y16));
                        }
                    } else {
                        q2 q2Var5 = this.f105876w2;
                        if (q2Var5 != null) {
                            o2.a(q2Var5, null, 1, null);
                        }
                        k0 k0Var = nc.f334687d;
                        if (k0Var != null) {
                            o0 o0Var = p1.f293214a;
                            q2VarO = u.o(k0Var, b0.f293133a, null, new s(this, null), 2, null);
                        }
                        this.f105876w2 = q2VarO;
                    }
                }
                DraggableConstraintLayout draggableConstraintLayout2 = (DraggableConstraintLayout) getRootView().findViewById(R.id.mw9);
                if (draggableConstraintLayout2 != null) {
                    draggableConstraintLayout2.setNeedIntercept(true);
                }
            }
        }
        return (motionEvent != null && motionEvent.getPointerCount() == 1) && super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(f16);
        m2.j("MultiStreamRecyclerView", "setAlpha alpha:" + f16, null);
    }

    public final void setRecyclerClick(a itemClick) {
        o.g(itemClick, "itemClick");
        this.f105871r2 = itemClick;
    }

    public final void setRecyclerDoubleClick(p doubleClick) {
        o.g(doubleClick, "doubleClick");
        this.f105872s2 = doubleClick;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiStreamRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        if (getContext() instanceof FinderLiveVisitorWithoutAffinityUI) {
            a0 a0Var = new a0();
            this.f105875v2 = a0Var;
            a0Var.b(this);
        }
    }
}
