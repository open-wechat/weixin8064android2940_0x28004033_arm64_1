package com.tencent.mm.plugin.emoji.editor.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import s65.x;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextColorView;", "Landroid/view/View;", "", "value", "h", "I", "getColor", "()I", "setColor", "(I)V", "color", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class EmojiEditorTextColorView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f92106d;

    /* renamed from: e, reason: collision with root package name */
    public final int f92107e;

    /* renamed from: f, reason: collision with root package name */
    public final int f92108f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f92109g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int color;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiEditorTextColorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final int getColor() {
        return this.color;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        boolean zIsSelected = isSelected();
        int i16 = this.f92108f;
        if (zIsSelected) {
            canvas.save();
            float f16 = this.f92107e / i16;
            canvas.scale(f16, f16, getWidth() / 2.0f, getHeight() / 2.0f);
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Paint paint = this.f92109g;
        paint.setColor(-1);
        canvas.drawCircle(width, height, i16, paint);
        paint.setColor(this.color);
        canvas.drawCircle(width, height, i16 - this.f92106d, paint);
        if (isSelected()) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f92108f * 2, 1073741824);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public final void setColor(int i16) {
        this.color = i16;
        invalidate();
    }

    public /* synthetic */ EmojiEditorTextColorView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiEditorTextColorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f92106d = x.a(context, 2.0f);
        this.f92107e = x.a(context, 16.0f);
        this.f92108f = x.a(context, 12.0f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f92109g = paint;
        this.color = -1;
    }
}
