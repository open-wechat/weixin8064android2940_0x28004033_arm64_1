package com.tencent.mm.plugin.emojicapture.ui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/editor/EditorOutsideView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class EditorOutsideView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Path f93195d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f93196e;

    /* renamed from: f, reason: collision with root package name */
    public final Path f93197f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorOutsideView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93195d = new Path();
        Paint paint = new Paint();
        this.f93196e = paint;
        this.f93197f = new Path();
        paint.setAntiAlias(true);
        paint.setColor(getResources().getColor(R.color.BW_93));
        paint.setAlpha(127);
    }

    public final void a(RectF bounds, float f16) {
        o.g(bounds, "bounds");
        Path path = this.f93195d;
        path.reset();
        path.addRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), f16, f16, Path.Direction.CW);
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Path path = this.f93197f;
        path.reset();
        path.addPath(this.f93195d);
        path.addRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), Path.Direction.CCW);
        canvas.drawPath(path, this.f93196e);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorOutsideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
