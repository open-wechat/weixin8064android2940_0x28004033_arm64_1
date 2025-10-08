package com.tencent.mm.plugin.recordvideo.ui.editor.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\u0006\u0010*\u001a\u00020\u0006\u00a2\u0006\u0004\b+\u0010,B\u001d\b\u0016\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u00a2\u0006\u0004\b+\u0010-J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0019\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\"\u0010\u001d\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R0\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/view/TextColorSelector;", "Landroid/view/View;", "", "colorArray", "Loh5/f0;", "setColorList", "", "select", "setSelected", "getSelected", "", "m", "F", "getRadiusNormalInner", "()F", "setRadiusNormalInner", "(F)V", "radiusNormalInner", "n", "getRadiusNormalOuter", "setRadiusNormalOuter", "radiusNormalOuter", "o", "getRadiusSelectInner", "setRadiusSelectInner", "radiusSelectInner", "p", "getRadiusSelectOuter", "setRadiusSelectOuter", "radiusSelectOuter", "Lkotlin/Function1;", "q", "Ldi5/l;", "getColorSelectedCallback", "()Ldi5/l;", "setColorSelectedCallback", "(Ldi5/l;)V", "colorSelectedCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TextColorSelector extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f147135d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f147136e;

    /* renamed from: f, reason: collision with root package name */
    public float f147137f;

    /* renamed from: g, reason: collision with root package name */
    public int[] f147138g;

    /* renamed from: h, reason: collision with root package name */
    public int f147139h;

    /* renamed from: i, reason: collision with root package name */
    public int f147140i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public float radiusNormalInner;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public float radiusNormalOuter;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public float radiusSelectInner;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public float radiusSelectOuter;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public l colorSelectedCallback;

    public TextColorSelector(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f147135d = -1;
        Paint paint = new Paint(1);
        this.f147136e = paint;
        this.f147138g = new int[0];
        this.f147139h = -1;
        this.f147140i = -1;
        this.radiusNormalInner = getResources().getDimension(R.dimen.f37137uh);
        this.radiusNormalOuter = getResources().getDimension(R.dimen.f37138ui);
        this.radiusSelectInner = getResources().getDimension(R.dimen.f37139uj);
        this.radiusSelectOuter = getResources().getDimension(R.dimen.f37140uk);
        paint.setStyle(Paint.Style.FILL);
    }

    public final int a(float f16, float f17) {
        int iRound;
        int measuredHeight = getMeasuredHeight();
        int i16 = (int) f17;
        boolean z16 = false;
        if (i16 >= 0 && i16 <= measuredHeight) {
            z16 = true;
        }
        if (!z16 || (iRound = Math.round(((f16 - getPaddingLeft()) - this.radiusNormalOuter) / this.f147137f)) < 0 || iRound >= this.f147138g.length) {
            return -1;
        }
        return iRound;
    }

    public final l getColorSelectedCallback() {
        return this.colorSelectedCallback;
    }

    public final float getRadiusNormalInner() {
        return this.radiusNormalInner;
    }

    public final float getRadiusNormalOuter() {
        return this.radiusNormalOuter;
    }

    public final float getRadiusSelectInner() {
        return this.radiusSelectInner;
    }

    public final float getRadiusSelectOuter() {
        return this.radiusSelectOuter;
    }

    /* renamed from: getSelected, reason: from getter */
    public final int getF147140i() {
        return this.f147140i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        this.f147137f = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - (this.radiusNormalOuter * 2)) / (this.f147138g.length - 1);
        float height = getHeight() / 2.0f;
        int length = this.f147138g.length;
        for (int i16 = 0; i16 < length; i16++) {
            float paddingLeft = (this.f147137f * i16) + this.radiusNormalOuter + getPaddingLeft();
            Paint paint = this.f147136e;
            paint.setColor(this.f147135d);
            if (i16 == this.f147140i) {
                canvas.drawCircle(paddingLeft, height, this.radiusSelectOuter, paint);
            } else {
                canvas.drawCircle(paddingLeft, height, this.radiusNormalOuter, paint);
            }
            paint.setColor(this.f147138g[i16]);
            if (i16 == this.f147140i) {
                canvas.drawCircle(paddingLeft, height, this.radiusSelectInner, paint);
            } else {
                canvas.drawCircle(paddingLeft, height, this.radiusNormalInner, paint);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.f147139h = a(event.getX(), event.getY());
        } else if (actionMasked == 1) {
            int iA = a(event.getX(), event.getY());
            if (iA >= 0 && iA == this.f147139h) {
                this.f147140i = iA;
                l lVar = this.colorSelectedCallback;
                if (lVar != null) {
                    lVar.invoke(Integer.valueOf(iA));
                }
            }
            this.f147139h = -1;
            postInvalidate();
        } else if (actionMasked == 3) {
            this.f147139h = -1;
        }
        return true;
    }

    public final void setColorList(int[] colorArray) {
        o.g(colorArray, "colorArray");
        this.f147138g = colorArray;
    }

    public final void setColorSelectedCallback(l lVar) {
        this.colorSelectedCallback = lVar;
    }

    public final void setRadiusNormalInner(float f16) {
        this.radiusNormalInner = f16;
    }

    public final void setRadiusNormalOuter(float f16) {
        this.radiusNormalOuter = f16;
    }

    public final void setRadiusSelectInner(float f16) {
        this.radiusSelectInner = f16;
    }

    public final void setRadiusSelectOuter(float f16) {
        this.radiusSelectOuter = f16;
    }

    public final void setSelected(int i16) {
        this.f147140i = i16;
    }

    public TextColorSelector(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
