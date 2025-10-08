package com.tencent.mm.plugin.finder.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import f12.q2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB!\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000e\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderVideoSeekTimeView;", "Landroid/widget/LinearLayout;", "", "color", "Loh5/f0;", "setTextColor", "setHintTextColor", "sec", "setSumTime", "setCurrentTime", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderVideoSeekTimeView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f122958d;

    /* renamed from: e, reason: collision with root package name */
    public int f122959e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f122960f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f122961g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVideoSeekTimeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f122958d = Integer.MIN_VALUE;
        this.f122959e = Integer.MIN_VALUE;
        TextView textView = new TextView(getContext());
        oj.o0(textView.getPaint(), 0.8f);
        this.f122960f = textView;
        TextView textView2 = new TextView(getContext());
        oj.o0(textView2.getPaint(), 0.8f);
        this.f122961g = textView2;
        setOrientation(0);
        setGravity(17);
        addView(textView);
        addView(textView2);
        textView.setShadowLayer(6.0f, 0.0f, 0.0f, getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
        textView2.setShadowLayer(6.0f, 0.0f, 0.0f, getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
        b(attrs, 0);
    }

    public final String a(int i16) {
        long j16 = i16;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j16 / 60), Long.valueOf(j16 % 60)}, 2));
        o.f(str, "format(...)");
        return str;
    }

    public final void b(AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q2.f225569g, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f122958d = typedArrayObtainStyledAttributes.getColor(1, Integer.MIN_VALUE);
        this.f122959e = typedArrayObtainStyledAttributes.getColor(0, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            float f16 = dimensionPixelSize;
            this.f122960f.setTextSize(0, f16);
            this.f122961g.setTextSize(0, f16);
        }
        int i17 = this.f122958d;
        if (i17 != Integer.MIN_VALUE) {
            setTextColor(i17);
        }
        int i18 = this.f122959e;
        if (i18 != Integer.MIN_VALUE) {
            setHintTextColor(i18);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCurrentTime(int i16) {
        this.f122960f.setText(a(i16));
    }

    public final void setHintTextColor(int i16) {
        this.f122961g.setTextColor(i16);
    }

    public final void setSumTime(int i16) {
        this.f122961g.setText(" / ".concat(a(i16)));
    }

    public final void setTextColor(int i16) {
        this.f122960f.setTextColor(i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVideoSeekTimeView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f122958d = Integer.MIN_VALUE;
        this.f122959e = Integer.MIN_VALUE;
        TextView textView = new TextView(getContext());
        oj.o0(textView.getPaint(), 0.8f);
        this.f122960f = textView;
        TextView textView2 = new TextView(getContext());
        oj.o0(textView2.getPaint(), 0.8f);
        this.f122961g = textView2;
        setOrientation(0);
        setGravity(17);
        addView(textView);
        addView(textView2);
        textView.setShadowLayer(6.0f, 0.0f, 0.0f, getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
        textView2.setShadowLayer(6.0f, 0.0f, 0.0f, getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
        b(attrs, i16);
    }
}
