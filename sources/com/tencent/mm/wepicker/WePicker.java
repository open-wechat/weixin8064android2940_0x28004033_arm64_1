package com.tencent.mm.wepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.wepicker.view.PickerView;
import di5.l;
import fl3.y4;
import ia5.e;
import ia5.h;
import ia5.k;
import ja5.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001@B'\b\u0007\u0012\u0006\u0010:\u001a\u000209\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020\n\u00a2\u0006\u0004\b>\u0010?R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010R0\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0011\u00104\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b3\u0010\u000eR\u0011\u00108\u001a\u0002058F\u00a2\u0006\u0006\u001a\u0004\b6\u00107\u00a8\u0006A"}, d2 = {"Lcom/tencent/mm/wepicker/WePicker;", "Lcom/tencent/mm/wepicker/view/PickerView;", "", "a2", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "", "b2", "I", "getTextColor", "()I", "setTextColor", "(I)V", "textColor", "c2", "getTextSideColor", "setTextSideColor", "textSideColor", "", "d2", "Z", "getTextSelectMedium", "()Z", "setTextSelectMedium", "(Z)V", "textSelectMedium", "e2", "getShowSize", "setShowSize", "showSize", "Lkotlin/Function1;", "Loh5/f0;", "f2", "Ldi5/l;", "getListener", "()Ldi5/l;", "setListener", "(Ldi5/l;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lja5/a;", "g2", "Lja5/a;", "getDrawListener", "()Lja5/a;", "setDrawListener", "(Lja5/a;)V", "drawListener", "getCurrentIndex", "currentIndex", "", "getCurrentValue", "()Ljava/lang/String;", "currentValue", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ia5/h", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class WePicker extends PickerView {
    public int Z1;

    /* renamed from: a2, reason: collision with root package name and from kotlin metadata */
    public float textSize;

    /* renamed from: b2, reason: collision with root package name and from kotlin metadata */
    public int textColor;

    /* renamed from: c2, reason: collision with root package name and from kotlin metadata */
    public int textSideColor;

    /* renamed from: d2, reason: collision with root package name and from kotlin metadata */
    public boolean textSelectMedium;

    /* renamed from: e2, reason: collision with root package name and from kotlin metadata */
    public int showSize;

    /* renamed from: f2, reason: collision with root package name and from kotlin metadata */
    public l listener;

    /* renamed from: g2, reason: collision with root package name and from kotlin metadata */
    public a drawListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void f1(List list, int i16) {
        o.g(list, "list");
        post(new k(this, list, i16));
    }

    public final int getCurrentIndex() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return ((LinearLayoutManager) layoutManager).t();
    }

    public final String getCurrentValue() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iT = ((LinearLayoutManager) layoutManager).t();
        if (iT == -1) {
            return "";
        }
        c2 adapter = getAdapter();
        o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.wepicker.WePicker.WePickerAdapter");
        return (String) ((h) adapter).f269018d.get(iT);
    }

    public final a getDrawListener() {
        return this.drawListener;
    }

    public final l getListener() {
        return this.listener;
    }

    public final int getShowSize() {
        return this.showSize;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean getTextSelectMedium() {
        return this.textSelectMedium;
    }

    public final int getTextSideColor() {
        return this.textSideColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        a aVar = this.drawListener;
        if (aVar != null) {
            int measuredWidth = getMeasuredWidth();
            getMeasuredHeight();
            int i16 = this.Z1;
            y4 y4Var = (y4) aVar;
            float f16 = i16;
            WePicker wePicker = y4Var.f231531a;
            canvas.drawLine(0.0f, (wePicker.getShowSize() / 2) * f16, measuredWidth, (wePicker.getShowSize() / 2) * f16, y4Var.f231532b);
            float f17 = i16;
            canvas.drawLine(0.0f, ((wePicker.getShowSize() / 2) + 1) * f17, measuredWidth, ((wePicker.getShowSize() / 2) + 1) * f17, y4Var.f231532b);
        }
        super.onDraw(canvas);
        if (this.drawListener != null) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.Z1 = View.MeasureSpec.getSize(i17) / this.showSize;
        setMeasuredDimension(View.MeasureSpec.getSize(i16), this.Z1 * this.showSize);
        c2 adapter = getAdapter();
        h hVar = adapter instanceof h ? (h) adapter : null;
        if (hVar != null) {
            hVar.f269024m = this.Z1;
        }
        measureChildren(i16, i17);
    }

    public final void setDrawListener(a aVar) {
        this.drawListener = aVar;
    }

    public final void setListener(l lVar) {
        this.listener = lVar;
    }

    public final void setShowSize(int i16) {
        this.showSize = i16;
    }

    public final void setTextColor(int i16) {
        this.textColor = i16;
    }

    public final void setTextSelectMedium(boolean z16) {
        this.textSelectMedium = z16;
    }

    public final void setTextSideColor(int i16) {
        this.textSideColor = i16;
    }

    public final void setTextSize(float f16) {
        this.textSize = f16;
    }

    public /* synthetic */ WePicker(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WePicker(Context context, AttributeSet attributeSet, int i16) throws Throwable {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352121w);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i17 = typedArrayObtainStyledAttributes.getInt(2, 5);
        this.showSize = i17;
        if (i17 % 2 != 0 && i17 >= 3) {
            int color = typedArrayObtainStyledAttributes.getColor(4, -16777216);
            this.textColor = color;
            this.textSideColor = typedArrayObtainStyledAttributes.getColor(5, color);
            this.textSelectMedium = false;
            this.textSize = typedArrayObtainStyledAttributes.getDimension(6, 18 * getResources().getDisplayMetrics().density);
            setOffset(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
            setMinScaleRate(typedArrayObtainStyledAttributes.getDimension(1, 0.7f));
            setMinAlpha(typedArrayObtainStyledAttributes.getDimension(0, 0.3f));
            typedArrayObtainStyledAttributes.recycle();
            f(new e(this));
            return;
        }
        throw new Throwable("showSize must be  odd number and must be bigger than 2");
    }
}
