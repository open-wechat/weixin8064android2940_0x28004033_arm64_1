package com.tencent.mm.mj_publisher.finder.shoot_composing;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/RecordButtonCircularCustomProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RecordButtonCircularCustomProgressBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f65436d;

    /* renamed from: e, reason: collision with root package name */
    public final int f65437e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f65438f;

    /* renamed from: g, reason: collision with root package name */
    public float f65439g;

    /* renamed from: h, reason: collision with root package name */
    public float f65440h;

    /* renamed from: i, reason: collision with root package name */
    public float f65441i;

    /* renamed from: m, reason: collision with root package name */
    public final Context f65442m;

    public RecordButtonCircularCustomProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65436d = Color.parseColor("#FFFFFF");
        this.f65437e = 102;
        this.f65442m = context;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Paint paint = this.f65438f;
        if (paint != null) {
            canvas.drawCircle(width, height, this.f65441i, paint);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Resources resources;
        super.onLayout(z16, i16, i17, i18, i19);
        m2.j("MicroMsg.RecordButtonCircularCustomProgressBar", "initData " + getWidth() + ", " + getHeight(), null);
        Context context = this.f65442m;
        float dimensionPixelSize = (context == null || (resources = context.getResources()) == null) ? 0.0f : resources.getDimensionPixelSize(R.dimen.f36464bn);
        this.f65439g = dimensionPixelSize;
        this.f65440h = dimensionPixelSize / 2;
        this.f65441i = (getWidth() / 2.0f) - this.f65440h;
        Paint paint = new Paint();
        this.f65438f = paint;
        paint.setColor(this.f65436d);
        paint.setAlpha(this.f65437e);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f65439g);
        paint.setAntiAlias(true);
    }

    public RecordButtonCircularCustomProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f65436d = Color.parseColor("#FFFFFF");
        this.f65437e = 102;
        this.f65442m = context;
    }
}
