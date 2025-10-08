package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import is4.a;
import u3.f;
import u3.j;

/* loaded from: classes9.dex */
public class ProgressImageView extends AppCompatImageView {

    /* renamed from: f, reason: collision with root package name */
    public int f92016f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f92017g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f92018h;

    /* renamed from: i, reason: collision with root package name */
    public int f92019i;

    public ProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f92016f = -1;
        Paint paint = new Paint();
        this.f92017g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f92018h || this.f92016f == -1 || this.f92019i == 0) {
            return;
        }
        float fB = a.b(getContext(), 2);
        Paint paint = this.f92017g;
        paint.setStrokeWidth(fB);
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        float width2 = (getWidth() / 2) - (fB / 2.0f);
        Context context = getContext();
        Object obj = j.f369215a;
        paint.setColor(f.a(context, R.color.FG_3));
        canvas.drawCircle(width, height, width2, paint);
        paint.setColor(f.a(getContext(), this.f92019i));
        canvas.drawArc(width - width2, height - width2, width + width2, height + width2, -90.0f, (this.f92016f / 100.0f) * 360.0f, false, paint);
    }

    public void setImageResource(String str) {
        if (oj.C()) {
            str = str + "_dark";
        }
        setImageResource(getResources().getIdentifier(str, ShareConstants.DEXMODE_RAW, getContext().getPackageName()));
    }

    public void setProgress(int i16) {
        this.f92016f = i16;
        this.f92018h = false;
        postInvalidate();
    }

    public void setProgressColor(int i16) {
        this.f92019i = i16;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i16) {
        super.setImageResource(i16);
    }
}
