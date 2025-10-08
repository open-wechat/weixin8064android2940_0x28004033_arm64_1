package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/FilterDividerView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FilterDividerView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f65287d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f65288e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterDividerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        int i16 = this.f65287d;
        canvas.drawLine(getWidth() / 2.0f, (getHeight() / 2.0f) - (i16 / 2.0f), getWidth() / 2.0f, (getHeight() / 2.0f) + (i16 / 2.0f), this.f65288e);
    }

    public /* synthetic */ FilterDividerView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterDividerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setLayoutParams(new ViewGroup.LayoutParams((int) (m.a(a3.f181960a).getDisplayMetrics().density * 8), (int) (m.a(a3.f181960a).getDisplayMetrics().density * 56)));
        this.f65287d = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 20);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(m.a(a3.f181960a).getDisplayMetrics().density * 1.0f);
        paint.setColor(m.a(context).getColor(R.color.f36235ad2, null));
        this.f65288e = paint;
    }
}
