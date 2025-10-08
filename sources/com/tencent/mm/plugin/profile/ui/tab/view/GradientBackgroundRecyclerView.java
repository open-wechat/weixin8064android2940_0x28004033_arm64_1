package com.tencent.mm.plugin.profile.ui.tab.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/view/GradientBackgroundRecyclerView;", "Lcom/tencent/mm/plugin/profile/ui/tab/view/BizProfileRecyclerView;", "", "c2", "Z", "getHasTopic", "()Z", "setHasTopic", "(Z)V", "hasTopic", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class GradientBackgroundRecyclerView extends BizProfileRecyclerView {

    /* renamed from: c2, reason: from kotlin metadata */
    public boolean hasTopic;

    /* renamed from: d2 */
    public final Paint f145451d2;

    /* renamed from: e2 */
    public final int f145452e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientBackgroundRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.f145451d2 = paint;
        this.f145452e2 = context.getResources().getDimensionPixelOffset(R.dimen.c0);
    }

    public final boolean getHasTopic() {
        return this.hasTopic;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        int top;
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        boolean z16 = this.hasTopic;
        int i16 = this.f145452e2;
        if (z16) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            View viewFindViewByPosition = ((LinearLayoutManager) layoutManager).findViewByPosition(1);
            top = viewFindViewByPosition != null ? viewFindViewByPosition.getBottom() - i16 : getHeight();
        } else {
            RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
            o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            View viewFindViewByPosition2 = ((LinearLayoutManager) layoutManager2).findViewByPosition(1);
            top = viewFindViewByPosition2 != null ? viewFindViewByPosition2.getTop() + i16 : getHeight();
        }
        int color = getContext().getColor(R.color.BW_100);
        int color2 = getContext().getColor(R.color.BW_93);
        Paint paint = this.f145451d2;
        paint.setShader(new LinearGradient(0.0f, getTop(), 0.0f, top, color, color2, Shader.TileMode.CLAMP));
        canvas.drawRect(new Rect(0, getTop(), getWidth(), top), paint);
    }

    public final void setHasTopic(boolean z16) {
        this.hasTopic = z16;
    }
}
