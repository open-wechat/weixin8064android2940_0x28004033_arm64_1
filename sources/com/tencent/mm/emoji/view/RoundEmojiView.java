package com.tencent.mm.emoji.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u001d\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/emoji/view/RoundEmojiView;", "Lcom/tencent/mm/emoji/view/BaseEmojiView;", "Landroid/graphics/Path;", "p", "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", ConstantsKinda.INTENT_LITEAPP_PATH, "Landroid/graphics/RectF;", "q", "Landroid/graphics/RectF;", "getRect", "()Landroid/graphics/RectF;", "rect", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "emojisdk-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RoundEmojiView extends BaseEmojiView {

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final Path path;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final RectF rect;

    public RoundEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.path = new Path();
        this.rect = new RectF();
    }

    public final Path getPath() {
        return this.path;
    }

    public final RectF getRect() {
        return this.rect;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (getDrawable() == null) {
            super.onDraw(canvas);
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int i16 = getDrawable().getBounds().right;
        RectF rectF = this.rect;
        if (measuredWidth >= i16 && getMeasuredHeight() >= getDrawable().getBounds().bottom) {
            float f16 = 2;
            rectF.set((getMeasuredWidth() - getDrawable().getBounds().right) / f16, (getMeasuredHeight() - getDrawable().getBounds().bottom) / f16, ((getMeasuredWidth() - getDrawable().getBounds().right) / f16) + getDrawable().getBounds().right, ((getMeasuredHeight() - getDrawable().getBounds().bottom) / f16) + getDrawable().getBounds().bottom);
        } else if (getMeasuredWidth() >= getDrawable().getBounds().right) {
            float f17 = 2;
            rectF.set((getMeasuredWidth() - getDrawable().getBounds().right) / f17, 0.0f, ((getMeasuredWidth() - getDrawable().getBounds().right) / f17) + getDrawable().getBounds().right, getMeasuredHeight());
        } else if (getMeasuredHeight() >= getDrawable().getBounds().bottom) {
            float f18 = 2;
            rectF.set(0.0f, (getMeasuredHeight() - getDrawable().getBounds().bottom) / f18, getMeasuredWidth(), ((getMeasuredHeight() - getDrawable().getBounds().bottom) / f18) + getDrawable().getBounds().bottom);
        } else {
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        Path path = this.path;
        path.addRoundRect(rectF, getMeasuredWidth() / 10.0f, getMeasuredHeight() / 10.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        super.onDraw(canvas);
        canvas.restore();
    }

    public RoundEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
