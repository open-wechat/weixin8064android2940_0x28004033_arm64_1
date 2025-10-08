package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u001d\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/ScrollControlRecyclerView;", "Lcom/tencent/mm/pluginsdk/ui/tools/ChattingRecyclerView;", "Lcom/tencent/mm/pluginsdk/ui/tools/q3;", "", "getExtraScrollDistance", "extraScrollDistance", "Loh5/f0;", "setExtraScrollDistance", "", "result", "setHasControlMoveDown", "getHasControlMoveDown", "Lcom/tencent/mm/pluginsdk/ui/tools/z6;", "W1", "Lcom/tencent/mm/pluginsdk/ui/tools/z6;", "getOnDrawListener", "()Lcom/tencent/mm/pluginsdk/ui/tools/z6;", "setOnDrawListener", "(Lcom/tencent/mm/pluginsdk/ui/tools/z6;)V", "onDrawListener", "", "Z1", "F", "getMFirstY", "()F", "setMFirstY", "(F)V", "mFirstY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class ScrollControlRecyclerView extends ChattingRecyclerView implements q3 {

    /* renamed from: W1, reason: from kotlin metadata */
    public z6 onDrawListener;
    public int X1;
    public boolean Y1;

    /* renamed from: Z1, reason: from kotlin metadata */
    public float mFirstY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollControlRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void L0(int i16, int i17) {
        if (i17 < 0) {
            this.Y1 = true;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    /* renamed from: getExtraScrollDistance, reason: from getter */
    public int getX1() {
        return this.X1;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    /* renamed from: getHasControlMoveDown, reason: from getter */
    public boolean getY1() {
        return this.Y1;
    }

    public final float getMFirstY() {
        return this.mFirstY;
    }

    public final z6 getOnDrawListener() {
        return this.onDrawListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas c16) {
        kotlin.jvm.internal.o.g(c16, "c");
        z6 z6Var = this.onDrawListener;
        if (z6Var != null) {
            MMChattingListView mMChattingListView = ((com.tencent.mm.ui.chatting.view.n) z6Var).f190385a;
            Rect rect = mMChattingListView.W;
            if (!rect.isEmpty()) {
                Rect rect2 = new Rect();
                mMChattingListView.T.getLocalVisibleRect(rect2);
                Rect rect3 = new Rect(rect2);
                Rect rect4 = new Rect(rect2);
                if (mMChattingListView.f190308y0) {
                    boolean z16 = mMChattingListView.f190307x0;
                    Context context = mMChattingListView.f185946y;
                    if (z16) {
                        rect3.top = rect.top + is4.a.b(context, 35);
                    } else {
                        rect3.top = rect.top;
                    }
                    rect3.bottom = rect.bottom + is4.a.b(context, 1);
                    c16.drawRect(rect3, mMChattingListView.f190298p0);
                } else {
                    rect3.bottom = rect.top;
                    rect4.top = rect.bottom;
                    c16.drawRect(rect3, mMChattingListView.f190298p0);
                    c16.drawRect(rect4, mMChattingListView.f190298p0);
                }
            }
        }
        super.onDraw(c16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        int action = ev5.getAction();
        if (action == 0) {
            this.mFirstY = ev5.getY();
        } else if (action == 2 && ev5.getY() - this.mFirstY > 0.0f) {
            this.Y1 = true;
        }
        return super.onTouchEvent(ev5);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    public void setExtraScrollDistance(int i16) {
        this.X1 = i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    public void setHasControlMoveDown(boolean z16) {
        this.Y1 = z16;
    }

    public final void setMFirstY(float f16) {
        this.mFirstY = f16;
    }

    public final void setOnDrawListener(z6 z6Var) {
        this.onDrawListener = z6Var;
    }
}
