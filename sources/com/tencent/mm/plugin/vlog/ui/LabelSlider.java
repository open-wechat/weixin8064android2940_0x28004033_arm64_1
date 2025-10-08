package com.tencent.mm.plugin.vlog.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import ph5.c0;
import ph5.n0;
import qb4.a;
import qb4.c;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB!\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cB\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001b\u0010\u001dJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u0014\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/LabelSlider;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "color", "Loh5/f0;", "setTrackColor", "count", "setLabelCount", "", "", "labelList", "setLabels", b.INDEX, "setSelection", "Lqb4/b;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lqb4/b;", "getCallback", "()Lqb4/b;", "setCallback", "(Lqb4/b;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LabelSlider extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public qb4.b callback;

    /* renamed from: v, reason: collision with root package name */
    public int f165762v;

    /* renamed from: w, reason: collision with root package name */
    public final SliderTrackView f165763w;

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f165764x;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f165765y;

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f165766z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelSlider(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f165762v = 5;
        this.f165764x = new LinkedList();
        this.f165765y = new LinkedList();
        this.f165766z = new LinkedList();
        SliderTrackView sliderTrackView = new SliderTrackView(context, null);
        this.f165763w = sliderTrackView;
        Drawable drawable = context.getDrawable(R.drawable.f38617c60);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, drawable != null ? drawable.getIntrinsicHeight() : 48);
        layoutParams.f6583s = 0;
        layoutParams.f6581q = 0;
        layoutParams.f6568h = 0;
        addView(sliderTrackView, layoutParams);
        sliderTrackView.setThumbDrawable(drawable);
        sliderTrackView.setCallback(new a(this));
    }

    public final void A() {
        int i16 = this.f165762v;
        SliderTrackView sliderTrackView = this.f165763w;
        sliderTrackView.setPointCount(i16);
        sliderTrackView.setStartOffset(getContext().getResources().getDimensionPixelOffset(R.dimen.f36530db));
        LinkedList linkedList = this.f165765y;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            removeView((TextView) it.next());
        }
        linkedList.clear();
        LinkedList linkedList2 = this.f165764x;
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            removeView((Guideline) it5.next());
        }
        linkedList2.clear();
        if (getWidth() > 0) {
            int i17 = 0;
            for (Object obj : sliderTrackView.getTrackPoint()) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                float fFloatValue = ((Number) obj).floatValue();
                Guideline guideline = new Guideline(getContext());
                guideline.setId(View.generateViewId());
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
                layoutParams.f6581q = 0;
                layoutParams.f6580p = 0;
                layoutParams.R = 1;
                layoutParams.f6554a = (int) fFloatValue;
                addView(guideline, layoutParams);
                linkedList2.add(guideline);
                TextView textView = new TextView(getContext());
                textView.setText((CharSequence) n0.Y(this.f165766z, i17));
                textView.setTextColor(-855638017);
                textView.setGravity(17);
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams2.f6570i = sliderTrackView.getId();
                layoutParams2.f6581q = guideline.getId();
                layoutParams2.f6583s = guideline.getId();
                layoutParams2.f6574k = 0;
                addView(textView, layoutParams2);
                linkedList.add(textView);
                i17 = i18;
            }
        }
    }

    public final qb4.b getCallback() {
        return this.callback;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        post(new c(this));
    }

    public final void setCallback(qb4.b bVar) {
        this.callback = bVar;
    }

    public final void setLabelCount(int i16) {
        this.f165762v = i16;
        A();
    }

    public final void setLabels(List<? extends CharSequence> labelList) {
        o.g(labelList, "labelList");
        LinkedList linkedList = this.f165766z;
        linkedList.clear();
        linkedList.addAll(labelList);
        int i16 = 0;
        for (Object obj : this.f165765y) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ((TextView) obj).setText((CharSequence) n0.Y(linkedList, i16));
            i16 = i17;
        }
    }

    public final void setSelection(int i16) {
        this.f165763w.setSelection(i16);
    }

    public final void setTrackColor(int i16) {
        this.f165763w.setTrackColor(i16);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
