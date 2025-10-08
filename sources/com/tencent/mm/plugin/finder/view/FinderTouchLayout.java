package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.feed.ui.FinderCommentUI;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eB#\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\b\u001d\u0010!R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderTouchLayout;", "Landroid/widget/FrameLayout;", "", "d", "F", "getLastX", "()F", "setLastX", "(F)V", "lastX", "", "e", "Z", "isInterceptDown", "()Z", "setInterceptDown", "(Z)V", "Lcom/tencent/mm/plugin/finder/view/lk;", "f", "Lcom/tencent/mm/plugin/finder/view/lk;", "getTouchListener", "()Lcom/tencent/mm/plugin/finder/view/lk;", "setTouchListener", "(Lcom/tencent/mm/plugin/finder/view/lk;)V", "touchListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTouchLayout extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public float lastX;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isInterceptDown;

    /* renamed from: f, reason: from kotlin metadata */
    public lk touchListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTouchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) throws JSONException {
        kotlin.jvm.internal.o.g(event, "event");
        boolean z16 = false;
        if (event.getAction() == 0) {
            this.lastX = event.getRawX();
            com.tencent.mm.plugin.finder.feed.ui.c2 c2Var = (com.tencent.mm.plugin.finder.feed.ui.c2) getTouchListener();
            c2Var.getClass();
            float rawX = event.getRawX();
            FinderCommentUI finderCommentUI = c2Var.f103992b;
            if (rawX <= finderCommentUI.f103382s && event.getRawY() > finderCommentUI.f103383t) {
                z16 = true;
            }
            this.isInterceptDown = z16;
            if (z16) {
                return true;
            }
            return super.dispatchTouchEvent(event);
        }
        if (event.getAction() == 3 || event.getAction() == 1) {
            if (this.isInterceptDown) {
                com.tencent.mm.plugin.finder.feed.ui.c2 c2Var2 = (com.tencent.mm.plugin.finder.feed.ui.c2) getTouchListener();
                c2Var2.getClass();
                FinderCommentUI finderCommentUI2 = c2Var2.f103992b;
                com.tencent.mm.sdk.platformtools.m2.j(finderCommentUI2.f103380q, "translationY " + finderCommentUI2.T6().getTranslationY() + ", height:" + finderCommentUI2.T6().getHeight(), null);
                if (finderCommentUI2.T6().getTranslationY() > finderCommentUI2.f103384u * finderCommentUI2.T6().getHeight()) {
                    finderCommentUI2.U6().u();
                } else {
                    finderCommentUI2.T6().clearAnimation();
                    finderCommentUI2.T6().animate().cancel();
                    finderCommentUI2.T6().animate().setInterpolator(new DecelerateInterpolator(1.5f)).translationY(0.0f).setDuration(finderCommentUI2.f103381r).start();
                }
                this.isInterceptDown = false;
                return true;
            }
        } else if (this.isInterceptDown) {
            lk touchListener = getTouchListener();
            float rawX2 = event.getRawX() - this.lastX;
            com.tencent.mm.plugin.finder.feed.ui.c2 c2Var3 = (com.tencent.mm.plugin.finder.feed.ui.c2) touchListener;
            FinderCommentUI finderCommentUI3 = c2Var3.f103992b;
            finderCommentUI3.T6().setTranslationY(c2Var3.f103991a * rawX2);
            com.tencent.mm.sdk.platformtools.m2.j(finderCommentUI3.f103380q, "distanceX " + rawX2 + ", translationY " + finderCommentUI3.T6().getTranslationY(), null);
        }
        return super.dispatchTouchEvent(event);
    }

    public final float getLastX() {
        return this.lastX;
    }

    public final lk getTouchListener() {
        lk lkVar = this.touchListener;
        if (lkVar != null) {
            return lkVar;
        }
        kotlin.jvm.internal.o.o("touchListener");
        throw null;
    }

    public final void setInterceptDown(boolean z16) {
        this.isInterceptDown = z16;
    }

    public final void setLastX(float f16) {
        this.lastX = f16;
    }

    public final void setTouchListener(lk lkVar) {
        kotlin.jvm.internal.o.g(lkVar, "<set-?>");
        this.touchListener = lkVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTouchLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
