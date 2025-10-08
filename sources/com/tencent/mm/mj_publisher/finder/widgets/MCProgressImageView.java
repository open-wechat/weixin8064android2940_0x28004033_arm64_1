package com.tencent.mm.mj_publisher.finder.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u3.f;
import u3.j;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/widgets/MCProgressImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "progress", "Loh5/f0;", "setProgress", "colorRes", "setProgressColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MCProgressImageView extends AppCompatImageView {

    /* renamed from: f, reason: collision with root package name */
    public int f65581f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f65582g;

    /* renamed from: h, reason: collision with root package name */
    public int f65583h;

    public MCProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65581f = -1;
        Paint paint = new Paint();
        this.f65582g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f65581f == -1 || this.f65583h == 0) {
            return;
        }
        float fB = a.b(getContext(), 2);
        Paint paint = this.f65582g;
        paint.setStrokeWidth(fB);
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        float width2 = (getWidth() / 2) - (fB / 2);
        Context context = getContext();
        Object obj = j.f369215a;
        paint.setColor(f.a(context, R.color.f36233pp));
        canvas.drawCircle(width, height, width2, paint);
        paint.setColor(f.a(getContext(), this.f65583h));
        canvas.drawArc(width - width2, height - width2, width + width2, height + width2, -90.0f, (this.f65581f / 100) * v2helper.VOIP_ENC_HEIGHT_LV1, false, paint);
    }

    public final void setProgress(int i16) {
        this.f65581f = i16;
        postInvalidate();
    }

    public final void setProgressColor(int i16) {
        this.f65583h = i16;
    }
}
