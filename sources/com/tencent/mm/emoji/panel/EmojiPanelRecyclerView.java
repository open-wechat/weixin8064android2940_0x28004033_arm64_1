package com.tencent.mm.emoji.panel;

import a75.b;
import a75.e;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.a;
import fq.c;
import gq.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010;\u001a\u00020:\u0012\b\u0010=\u001a\u0004\u0018\u00010<\u0012\u0006\u0010>\u001a\u00020\u0002\u00a2\u0006\u0004\b?\u0010@B\u001b\b\u0016\u0012\u0006\u0010;\u001a\u00020:\u0012\b\u0010=\u001a\u0004\u0018\u00010<\u00a2\u0006\u0004\b?\u0010AJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\"\u0010\u0019\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u00101\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00109\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108\u00a8\u0006B"}, d2 = {"Lcom/tencent/mm/emoji/panel/EmojiPanelRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "type", "Loh5/f0;", "setEmojiPopupType", "", "b2", "F", "getTouchX", "()F", "setTouchX", "(F)V", "touchX", "c2", "getTouchY", "setTouchY", "touchY", "", "f2", "Z", "getEnableLongPress", "()Z", "setEnableLongPress", "(Z)V", "enableLongPress", "g2", "I", "getScene", "()I", "setScene", "(I)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Lkotlin/Function0;", "h2", "Ldi5/a;", "getLoadMoreCall", "()Ldi5/a;", "setLoadMoreCall", "(Ldi5/a;)V", "loadMoreCall", "Lc65/b;", "Lc65/a;", "l2", "Lc65/b;", "getPanelLifeCycle", "()Lc65/b;", "setPanelLifeCycle", "(Lc65/b;)V", "panelLifeCycle", "Lgq/n0;", "m2", "Lgq/n0;", "getSizeResolver", "()Lgq/n0;", "setSizeResolver", "(Lgq/n0;)V", "sizeResolver", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class EmojiPanelRecyclerView extends RecyclerView {
    public final String U1;
    public boolean V1;
    public boolean W1;
    public boolean X1;
    public boolean Y1;
    public float Z1;

    /* renamed from: a2 */
    public float f61801a2;

    /* renamed from: b2, reason: from kotlin metadata */
    public float touchX;

    /* renamed from: c2, reason: from kotlin metadata */
    public float touchY;

    /* renamed from: d2 */
    public final int f61804d2;

    /* renamed from: e2 */
    public final long f61805e2;

    /* renamed from: f2, reason: from kotlin metadata */
    public boolean enableLongPress;

    /* renamed from: g2, reason: from kotlin metadata */
    public int com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String;

    /* renamed from: h2, reason: from kotlin metadata */
    public a loadMoreCall;

    /* renamed from: i2 */
    public final Runnable f61809i2;

    /* renamed from: j2 */
    public EmojiPanelGroupView f61810j2;

    /* renamed from: k2 */
    public b f61811k2;

    /* renamed from: l2, reason: from kotlin metadata */
    public c65.b panelLifeCycle;

    /* renamed from: m2, reason: from kotlin metadata */
    public n0 sizeResolver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiPanelRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.U1 = "MicroMsg.EmojiPanelRecyclerView";
        this.enableLongPress = true;
        this.f61809i2 = new c(this);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f61805e2 = ViewConfiguration.getLongPressTimeout();
        this.f61804d2 = viewConfiguration.getScaledTouchSlop();
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0061  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.emoji.panel.EmojiPanelRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean getEnableLongPress() {
        return this.enableLongPress;
    }

    public final a getLoadMoreCall() {
        return this.loadMoreCall;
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

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof EmojiPanelGroupView) {
                this.f61810j2 = (EmojiPanelGroupView) parent;
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (this.X1) {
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

    public final void setEmojiPopupType(int i16) {
        Context context = getContext();
        o.f(context, "getContext(...)");
        this.f61811k2 = new e(context, i16);
    }

    public final void setEnableLongPress(boolean z16) {
        this.enableLongPress = z16;
    }

    public final void setLoadMoreCall(a aVar) {
        this.loadMoreCall = aVar;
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
    public EmojiPanelRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
