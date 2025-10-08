package com.tencent.mm.plugin.game.luggage.ui.circle;

import a75.b;
import a75.p;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gq.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ov2.q;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u00100\u001a\u00020/\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\u0006\u00103\u001a\u00020\u0016\u00a2\u0006\u0004\b4\u00105B\u001b\b\u0016\u0012\u0006\u00100\u001a\u00020/\u0012\b\u00102\u001a\u0004\u0018\u000101\u00a2\u0006\u0004\b4\u00106R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/ui/circle/GameEmojiPanelRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "a2", "F", "getTouchX", "()F", "setTouchX", "(F)V", "touchX", "b2", "getTouchY", "setTouchY", "touchY", "", "e2", "Z", "getEnableLongPress", "()Z", "setEnableLongPress", "(Z)V", "enableLongPress", "", "f2", "I", "getScene", "()I", "setScene", "(I)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Lc65/b;", "Lc65/a;", "i2", "Lc65/b;", "getPanelLifeCycle", "()Lc65/b;", "setPanelLifeCycle", "(Lc65/b;)V", "panelLifeCycle", "Lgq/n0;", "j2", "Lgq/n0;", "getSizeResolver", "()Lgq/n0;", "setSizeResolver", "(Lgq/n0;)V", "sizeResolver", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GameEmojiPanelRecyclerView extends RecyclerView {
    public boolean U1;
    public boolean V1;
    public boolean W1;
    public boolean X1;
    public float Y1;
    public float Z1;

    /* renamed from: a2, reason: from kotlin metadata */
    public float touchX;

    /* renamed from: b2, reason: from kotlin metadata */
    public float touchY;

    /* renamed from: c2 */
    public final int f131565c2;

    /* renamed from: d2 */
    public final long f131566d2;

    /* renamed from: e2, reason: from kotlin metadata */
    public boolean enableLongPress;

    /* renamed from: f2, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: g2 */
    public final Runnable f131569g2;

    /* renamed from: h2 */
    public final b f131570h2;

    /* renamed from: i2, reason: from kotlin metadata */
    public c65.b panelLifeCycle;

    /* renamed from: j2, reason: from kotlin metadata */
    public n0 sizeResolver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameEmojiPanelRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.enableLongPress = true;
        this.f131569g2 = new q(this);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f131566d2 = ViewConfiguration.getLongPressTimeout();
        this.f131565c2 = viewConfiguration.getScaledTouchSlop();
        this.f131570h2 = new p(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0060  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.ui.circle.GameEmojiPanelRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean getEnableLongPress() {
        return this.enableLongPress;
    }

    public final c65.b getPanelLifeCycle() {
        return this.panelLifeCycle;
    }

    /* renamed from: getScene, reason: from getter */
    public final int getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;
    }

    public final n0 getSizeResolver() {
        return this.sizeResolver;
    }

    public final float getTouchX() {
        return this.touchX;
    }

    public final float getTouchY() {
        return this.touchY;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (this.W1) {
            return true;
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        n0 n0Var = this.sizeResolver;
        if (n0Var != null) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            if (gridLayoutManager != null) {
                gridLayoutManager.c0(n0Var.f255235b);
            }
        }
        super.onMeasure(i16, i17);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        n0 n0Var = this.sizeResolver;
        if (n0Var != null) {
            n0Var.d(i16);
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            if (gridLayoutManager != null) {
                gridLayoutManager.c0(n0Var.f255235b);
            }
            setPadding(n0Var.f255237d, getPaddingTop(), n0Var.f255237d, getPaddingBottom());
        }
    }

    public final void setEnableLongPress(boolean z16) {
        this.enableLongPress = z16;
    }

    public final void setPanelLifeCycle(c65.b bVar) {
        this.panelLifeCycle = bVar;
    }

    public final void setScene(int i16) {
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String = i16;
    }

    public final void setSizeResolver(n0 n0Var) {
        this.sizeResolver = n0Var;
    }

    public final void setTouchX(float f16) {
        this.touchX = f16;
    }

    public final void setTouchY(float f16) {
        this.touchY = f16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameEmojiPanelRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
