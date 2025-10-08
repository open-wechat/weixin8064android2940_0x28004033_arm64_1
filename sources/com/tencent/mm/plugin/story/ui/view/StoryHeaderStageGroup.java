package com.tencent.mm.plugin.story.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import di5.a;
import g24.z;
import i24.g1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o35.a0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0014\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryHeaderStageGroup;", "Landroid/widget/RelativeLayout;", "Lg24/z;", "adapter", "Loh5/f0;", "setContentAdapter", "Lkotlin/Function0;", "o", "Ldi5/a;", "getOnDeleteClick", "()Ldi5/a;", "setOnDeleteClick", "(Ldi5/a;)V", "onDeleteClick", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class StoryHeaderStageGroup extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f162087d;

    /* renamed from: e, reason: collision with root package name */
    public final View f162088e;

    /* renamed from: f, reason: collision with root package name */
    public final Scroller f162089f;

    /* renamed from: g, reason: collision with root package name */
    public int f162090g;

    /* renamed from: h, reason: collision with root package name */
    public int f162091h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f162092i;

    /* renamed from: m, reason: collision with root package name */
    public float f162093m;

    /* renamed from: n, reason: collision with root package name */
    public float f162094n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public a onDeleteClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryHeaderStageGroup(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.cwq, this);
        View viewFindViewById = findViewById(R.id.nbd);
        o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f162087d = recyclerView;
        View viewFindViewById2 = findViewById(R.id.nbf);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f162088e = viewFindViewById2;
        this.f162089f = new Scroller(context);
        new a0(context);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        viewFindViewById2.setOnClickListener(new g1(this));
    }

    public final void a() {
        if (this.f162092i) {
            return;
        }
        this.f162092i = true;
        this.f162089f.startScroll(this.f162090g, 0, (this.f162088e.getMeasuredWidth() + lk.a(getContext(), 20)) - this.f162090g, 0);
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.f162089f;
        if (scroller.computeScrollOffset()) {
            scroller.getCurrX();
            scroller.getCurrY();
            this.f162090g = scroller.getCurrX();
            scrollTo(scroller.getCurrX(), 0);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f162093m = motionEvent.getX();
            this.f162094n = motionEvent.getY();
        } else {
            boolean z16 = true;
            if (numValueOf == null || numValueOf.intValue() != 2) {
                if ((numValueOf == null || numValueOf.intValue() != 1) && (numValueOf == null || numValueOf.intValue() != 3)) {
                    z16 = false;
                }
                if (z16) {
                    this.f162093m = 0.0f;
                    this.f162094n = 0.0f;
                }
            } else if (Math.abs(motionEvent.getX() - this.f162093m) > Math.abs(motionEvent.getY() - this.f162094n)) {
                requestDisallowInterceptTouchEvent(true);
            }
        }
        return zDispatchTouchEvent;
    }

    public final a getOnDeleteClick() {
        return this.onDeleteClick;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        o.g(target, "target");
        RecyclerView recyclerView = this.f162087d;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        c2 adapter = recyclerView.getAdapter();
        if (layoutManager != null && adapter != null) {
            if (f16 > 0.0f) {
                if (((LinearLayoutManager) layoutManager).x() == adapter.getItemCount() - 1) {
                    a();
                }
            } else if (f16 < 0.0f && getScrollX() != 0 && !this.f162092i) {
                this.f162092i = true;
                Scroller scroller = this.f162089f;
                int i16 = this.f162090g;
                scroller.startScroll(i16, 0, 0 - i16, 0);
                invalidate();
            }
        }
        return super.onNestedPreFling(target, f16, f17);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        RecyclerView recyclerView = this.f162087d;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        c2 adapter = recyclerView.getAdapter();
        if (layoutManager == null || adapter == null) {
            return;
        }
        if (i16 > 0) {
            if (((LinearLayoutManager) layoutManager).x() == adapter.getItemCount() - 1) {
                int iMin = Math.min(this.f162090g + i16, this.f162088e.getMeasuredWidth() + lk.a(getContext(), 20));
                this.f162090g = iMin;
                scrollTo(iMin, 0);
                consumed[0] = i16;
            }
        } else if (i16 < 0 && getScrollX() != 0) {
            int iMax = Math.max(this.f162090g + i16, 0);
            this.f162090g = iMax;
            scrollTo(iMax, 0);
            consumed[0] = i16;
        }
        this.f162091h = i16;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        this.f162091h = 0;
        this.f162092i = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        return (i16 & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View child) {
        o.g(child, "child");
        int i16 = this.f162090g;
        if (i16 != 0) {
            int i17 = this.f162091h;
            if (i17 > 0) {
                a();
            } else if (i17 < 0 && !this.f162092i) {
                this.f162092i = true;
                this.f162089f.startScroll(i16, 0, 0 - i16, 0);
                invalidate();
            }
        }
        this.f162091h = 0;
        this.f162092i = false;
    }

    public final void setContentAdapter(z adapter) {
        o.g(adapter, "adapter");
        throw null;
    }

    public final void setOnDeleteClick(a aVar) {
        this.onDeleteClick = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryHeaderStageGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
