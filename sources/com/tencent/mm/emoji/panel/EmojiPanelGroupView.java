package com.tencent.mm.emoji.panel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.emoji.panel.layout.EmojiPanelLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o35.a0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\f\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/emoji/panel/EmojiPanelGroupView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "enable", "Loh5/f0;", "setScrollEnable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class EmojiPanelGroupView extends RecyclerView {
    public final a0 U1;
    public boolean V1;
    public boolean W1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiPanelGroupView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.U1 = new a0(context);
        setItemViewCacheSize(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        a0 a0Var = this.U1;
        a0Var.b(ev5);
        int i16 = a0Var.f316372h;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        EmojiPanelLayoutManager emojiPanelLayoutManager = layoutManager instanceof EmojiPanelLayoutManager ? (EmojiPanelLayoutManager) layoutManager : null;
        if (emojiPanelLayoutManager != null) {
            boolean z16 = false;
            if (this.V1) {
                if (!(((i16 & 1) == 0 && (i16 & 2) == 0) ? false : true) && !this.W1) {
                    z16 = true;
                }
            }
            emojiPanelLayoutManager.f61819v = z16;
        }
        return super.dispatchTouchEvent(ev5);
    }

    @Override // android.view.View
    public View focusSearch(int i16) {
        return null;
    }

    public final void setScrollEnable(boolean z16) {
        this.V1 = z16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiPanelGroupView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
