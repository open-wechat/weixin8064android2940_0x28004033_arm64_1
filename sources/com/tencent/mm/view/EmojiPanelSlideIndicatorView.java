package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.a0;
import s65.f0;
import s65.x;
import s65.y;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/view/EmojiPanelSlideIndicatorView;", "Landroid/widget/FrameLayout;", "Ls65/a0;", "Ls65/f0;", "value", "d", "Ls65/f0;", "getController", "()Ls65/f0;", "setController", "(Ls65/f0;)V", "controller", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiPanelSlideIndicatorView extends FrameLayout implements a0 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public f0 controller;

    /* renamed from: e, reason: collision with root package name */
    public boolean f199987e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiPanelSlideIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View view = new View(context);
        view.setBackgroundResource(R.drawable.emoji_panel_slidable_indicator);
        addView(view, new FrameLayout.LayoutParams(x.a(context, 44.0f), x.a(context, 4.0f), 17));
        setOnClickListener(new y(this));
        setContentDescription(getResources().getString(R.string.by8));
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        f0 f0Var = this.controller;
        if (f0Var != null) {
            f0Var.a();
        }
    }

    public final f0 getController() {
        return this.controller;
    }

    @Override // android.view.View
    public boolean isClickable() {
        return true;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, getResources().getString(this.f199987e ? R.string.by7 : R.string.by8));
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.EmojiPanelSlideIndicatorView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setController(f0 f0Var) {
        Set set;
        Set set2;
        f0 f0Var2 = this.controller;
        if (f0Var2 != null && (set2 = f0Var2.f352429q) != null) {
            set2.remove(this);
        }
        this.controller = f0Var;
        if (f0Var != null && (set = f0Var.f352429q) != null) {
            set.add(this);
        }
        if ((f0Var == null || f0Var.f352430r) ? false : true) {
            this.f199987e = true;
            setContentDescription(getResources().getString(R.string.by7));
            notifySubtreeAccessibilityStateChanged(this, this, 4);
        }
    }
}
