package com.tencent.mm.wepicker.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m1;
import g4.w1;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b \u0010!R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0019\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/wepicker/view/PickerView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "U1", "Z", "getEnableAlpha", "()Z", "setEnableAlpha", "(Z)V", "enableAlpha", "", "V1", "F", "getOffset", "()F", "setOffset", "(F)V", "offset", "W1", "getMinScaleRate", "setMinScaleRate", "minScaleRate", "X1", "getMinAlpha", "setMinAlpha", "minAlpha", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ja5/a", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class PickerView extends RecyclerView {

    /* renamed from: U1, reason: from kotlin metadata */
    public boolean enableAlpha;

    /* renamed from: V1, reason: from kotlin metadata */
    public float offset;

    /* renamed from: W1, reason: from kotlin metadata */
    public float minScaleRate;

    /* renamed from: X1, reason: from kotlin metadata */
    public float minAlpha;
    public float Y1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f16;
        float height;
        o.g(canvas, "canvas");
        w1 w1Var = new w1(this);
        while (w1Var.hasNext()) {
            View view = (View) w1Var.next();
            float top = ((view.getTop() + view.getBottom()) / 2.0f) / (getMeasuredHeight() / 2.0f);
            boolean z16 = top > 1.0f;
            if (z16) {
                top = 2 - top;
            }
            float f17 = 1;
            float f18 = f17 - top;
            float f19 = f17 - (f18 * f18);
            if (this.Y1 < 0.0f) {
                this.Y1 = view.getX();
            }
            float f26 = this.minScaleRate;
            float f27 = f26 + ((f17 - f26) * f19);
            if (Float.isNaN(f27)) {
                return;
            }
            view.setScaleX(f27);
            view.setScaleY(f27);
            if (this.enableAlpha) {
                float f28 = this.minAlpha + ((f17 - this.minScaleRate) * f19);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Float.valueOf(f28));
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/wepicker/view/PickerView", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                a.f(view, "com/tencent/mm/wepicker/view/PickerView", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            float f29 = 90;
            float f36 = f29 - (f19 * f29);
            view.getRotation();
            view.setRotationX(z16 ? -f36 : f36);
            if (f36 < 90.0f) {
                float fPow = (float) Math.pow(((int) f36) / 90.0f, 3.0f);
                if (z16) {
                    fPow = -fPow;
                }
                view.setTranslationY(fPow * view.getHeight());
            } else {
                if (z16) {
                    height = view.getHeight();
                    f16 = 1.0f;
                } else {
                    f16 = 1.0f;
                    height = -view.getHeight();
                }
                view.setTranslationY(height / f16);
            }
            view.setX(this.Y1 + ((f17 - f19) * this.offset));
            drawChild(canvas, view, getDrawingTime());
            view.invalidate();
        }
    }

    public final boolean getEnableAlpha() {
        return this.enableAlpha;
    }

    public final float getMinAlpha() {
        return this.minAlpha;
    }

    public final float getMinScaleRate() {
        return this.minScaleRate;
    }

    public final float getOffset() {
        return this.offset;
    }

    public final void setEnableAlpha(boolean z16) {
        this.enableAlpha = z16;
    }

    public final void setMinAlpha(float f16) {
        this.minAlpha = f16;
    }

    public final void setMinScaleRate(float f16) {
        this.minScaleRate = f16;
    }

    public final void setOffset(float f16) {
        this.offset = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setLayoutManager(new SmoothCalendarLayoutManager(context));
        setOverScrollMode(1);
        new m1().b(this);
        this.enableAlpha = true;
        this.minScaleRate = 0.7f;
        this.minAlpha = 0.3f;
        this.Y1 = -1.0f;
    }
}
