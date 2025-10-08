package com.tencent.mm.plugin.game.media;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes3.dex */
public class TextViewWithBottomLine extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public Paint f131670g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f131671h;

    public TextViewWithBottomLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        Paint paint = new Paint();
        this.f131670g = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f131670g.setColor(getResources().getColor(R.color.a0c));
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.f131671h;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f131671h) {
            canvas.drawRoundRect(0.0f, getHeight() - lk.a(getContext(), 2), getWidth(), getHeight(), lk.a(getContext(), 1), lk.a(getContext(), 1), this.f131670g);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z16) {
        this.f131671h = z16;
        if (z16) {
            setTextColor(getResources().getColor(R.color.a0c));
        } else {
            setTextColor(getResources().getColor(R.color.f35705jj));
        }
        invalidate();
    }

    public TextViewWithBottomLine(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
