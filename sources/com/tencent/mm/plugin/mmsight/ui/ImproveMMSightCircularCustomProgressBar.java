package com.tencent.mm.plugin.mmsight.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/mmsight/ui/ImproveMMSightCircularCustomProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mmsightui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ImproveMMSightCircularCustomProgressBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f140325d;

    /* renamed from: e, reason: collision with root package name */
    public final int f140326e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f140327f;

    /* renamed from: g, reason: collision with root package name */
    public float f140328g;

    /* renamed from: h, reason: collision with root package name */
    public float f140329h;

    /* renamed from: i, reason: collision with root package name */
    public float f140330i;

    /* renamed from: m, reason: collision with root package name */
    public final Context f140331m;

    public ImproveMMSightCircularCustomProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140325d = Color.parseColor("#FFFFFF");
        this.f140326e = 102;
        this.f140331m = context;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Paint paint = this.f140327f;
        if (paint != null) {
            canvas.drawCircle(width, height, this.f140330i, paint);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Resources resources;
        super.onLayout(z16, i16, i17, i18, i19);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightCircularCustomProgressBar", "initData " + getWidth() + ", " + getHeight(), null);
        Context context = this.f140331m;
        float dimensionPixelSize = (context == null || (resources = context.getResources()) == null) ? 0.0f : resources.getDimensionPixelSize(R.dimen.f36464bn);
        this.f140328g = dimensionPixelSize;
        this.f140329h = dimensionPixelSize / 2;
        this.f140330i = (getWidth() / 2.0f) - this.f140329h;
        Paint paint = new Paint();
        this.f140327f = paint;
        paint.setColor(this.f140325d);
        paint.setAlpha(this.f140326e);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f140328g);
        paint.setAntiAlias(true);
    }

    public ImproveMMSightCircularCustomProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140325d = Color.parseColor("#FFFFFF");
        this.f140326e = 102;
        this.f140331m = context;
    }
}
