package com.tencent.mm.ui.widget.pulldown;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalBounceLogSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.m;
import p55.x;
import v55.c1;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/ui/widget/pulldown/MMWeUIBounceView;", "Lcom/tencent/mm/ui/widget/pulldown/WeUIBounceViewV2;", "", "resid", "Loh5/f0;", "setBackgroundResource", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "p55/m", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MMWeUIBounceView extends WeUIBounceViewV2 {
    public static final m P = new m(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMWeUIBounceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        x.f324510j = c1.f378898a.g(new RepairerConfigGlobalBounceLogSwitch()) == 1;
    }

    @Override // com.tencent.mm.ui.widget.pulldown.WeUIBounceViewV2, com.tencent.mm.ui.widget.pulldown.NestedBounceView, p55.l
    public void a(View view, int i16) {
        super.a(view, i16);
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView, g4.j0
    public void g(View target, int i16) {
        o.g(target, "target");
        try {
            super.g(target, i16);
        } catch (Throwable th6) {
            P.a(4);
            m2.n("PullDownParentView", th6, "onStopNestedScroll err", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView
    public int k(View target, int i16, int i17, int[] consumed, int i18) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        try {
            return super.k(target, i16, i17, consumed, i18);
        } catch (Throwable th6) {
            P.a(2);
            m2.n("PullDownParentView", th6, "onNestedPreScrollInner err", new Object[0]);
            return 0;
        }
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView
    public void l(View target, int i16, int i17, int[] iArr) {
        o.g(target, "target");
        try {
            super.l(target, i16, i17, iArr);
        } catch (Throwable th6) {
            P.a(3);
            m2.n("PullDownParentView", th6, "onNestedScrollInternal err", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Throwable th6) {
            P.a(0);
            m2.n("PullDownParentView", th6, "onInterceptTouchEvent err", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        try {
            return super.onTouchEvent(event);
        } catch (Throwable th6) {
            P.a(1);
            m2.n("PullDownParentView", th6, "onTouchEvent err", new Object[0]);
            return false;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        View mContentView = getMContentView();
        if (mContentView != null) {
            mContentView.setBackgroundResource(i16);
        }
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        super.setPadding(i16, i17, i18, i19);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MMWeUIBounceView(Context context) {
        this(context, null);
        o.g(context, "context");
    }
}
