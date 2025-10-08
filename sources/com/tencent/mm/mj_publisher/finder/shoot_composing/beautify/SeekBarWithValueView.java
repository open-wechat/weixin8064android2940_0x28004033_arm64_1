package com.tencent.mm.mj_publisher.finder.shoot_composing.beautify;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;
import yq0.n3;
import yq0.o3;
import yq0.p3;
import yq0.q3;
import yq0.r3;
import yq0.s3;
import yq0.t3;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B'\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u00a2\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00028F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/SeekBarWithValueView;", "Landroid/widget/LinearLayout;", "", "progress", "Loh5/f0;", "setValueChangeWithProgress", "Lyq0/p3;", "onSeekBarChangeListener", "setOnSeekBarChangeListener", "Landroid/view/View;", "d", "Loh5/g;", "getBarWithValue", "()Landroid/view/View;", "barWithValue", "Landroid/widget/TextView;", "e", "getBarText", "()Landroid/widget/TextView;", "barText", "Landroid/widget/SeekBar;", "f", "getBar", "()Landroid/widget/SeekBar;", "bar", "value", "getProgress", "()I", "setProgress", "(I)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SeekBarWithValueView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g barWithValue;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g barText;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g bar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeekBarWithValueView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SeekBar getBar() {
        Object value = this.bar.getValue();
        o.f(value, "getValue(...)");
        return (SeekBar) value;
    }

    private final TextView getBarText() {
        Object value = this.barText.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final View getBarWithValue() {
        Object value = this.barWithValue.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setValueChangeWithProgress(int i16) {
        getBarText().setText(String.valueOf(i16));
        getBarText().measure(0, 0);
        o.e(getBar().getLayoutParams(), "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        float width = (((((getBar().getWidth() - getBar().getPaddingStart()) - getBar().getPaddingEnd()) * (i16 / getBar().getMax())) + getBar().getPaddingStart()) + ((ViewGroup.MarginLayoutParams) r1).getMarginStart()) - (getBarText().getMeasuredWidth() / 2);
        ViewGroup.LayoutParams layoutParams = getBarText().getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart((int) width);
        getBarText().setLayoutParams(layoutParams2);
    }

    public final int getProgress() {
        return getBar().getProgress();
    }

    public final void setOnSeekBarChangeListener(p3 onSeekBarChangeListener) {
        o.g(onSeekBarChangeListener, "onSeekBarChangeListener");
        getBar().setOnSeekBarChangeListener(new t3(this, onSeekBarChangeListener));
    }

    public final void setProgress(int i16) {
        getBar().setProgress(i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarWithValueView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        i iVar = i.f319905f;
        this.barWithValue = h.b(iVar, new s3(this));
        this.barText = h.b(iVar, new r3(this));
        this.bar = h.b(iVar, new q3(this));
        LayoutInflater.from(context).inflate(R.layout.dde, (ViewGroup) this, true);
        setOnSeekBarChangeListener(new n3());
        setValueChangeWithProgress(getProgress());
        getBarWithValue().setOnTouchListener(new o3(this));
    }
}
