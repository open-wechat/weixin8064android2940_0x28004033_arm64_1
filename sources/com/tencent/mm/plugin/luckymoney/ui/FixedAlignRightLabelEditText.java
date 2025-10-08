package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.EditText;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B%\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0012\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/FixedAlignRightLabelEditText;", "Landroid/widget/EditText;", "", "labelText", "Loh5/f0;", "setFixedLabelText", "", "f", "Z", "getAlwaysShowLabel", "()Z", "setAlwaysShowLabel", "(Z)V", "alwaysShowLabel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FixedAlignRightLabelEditText extends EditText {

    /* renamed from: d, reason: collision with root package name */
    public String f137250d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f137251e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean alwaysShowLabel;

    public FixedAlignRightLabelEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f137251e = new Paint();
    }

    public final boolean getAlwaysShowLabel() {
        return this.alwaysShowLabel;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        String str = this.f137250d;
        if (str != null) {
            if (!(getText().toString().length() == 0) || this.alwaysShowLabel) {
                float width = getWidth() - getPaint().measureText(str + ((Object) getText()));
                Paint paint = this.f137251e;
                paint.setAntiAlias(true);
                paint.setTextSize(getPaint().getTextSize());
                paint.setColor(getCurrentTextColor());
                canvas.drawText(str, width, getBaseline(), paint);
            }
        }
        super.onDraw(canvas);
    }

    public final void setAlwaysShowLabel(boolean z16) {
        this.alwaysShowLabel = z16;
    }

    public final void setFixedLabelText(String labelText) {
        kotlin.jvm.internal.o.g(labelText, "labelText");
        this.f137250d = labelText;
        invalidate();
    }

    public FixedAlignRightLabelEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f137251e = new Paint();
    }
}
