package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import di5.l;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uq0.p;
import uq0.q;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010:\u001a\u000209\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020\t\u00a2\u0006\u0004\b>\u0010?J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tJ\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0007J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\tJ\b\u0010\u0012\u001a\u00020\tH\u0007J\u0006\u0010\u0013\u001a\u00020\tR0\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR2\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR*\u0010(\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020!8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R.\u00108\u001a\u0004\u0018\u0001012\b\u0010\u0007\u001a\u0004\u0018\u0001018\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107\u00a8\u0006@"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJTextSeekBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/graphics/drawable/Drawable;", "icon", "Loh5/f0;", "setIcon", "", "value", "setValue", "", "getValue", "margin", "setFirstMargin", "setSecondMargin", "min", "setMin", "max", "setMax", "getMin", "getMax", "Lkotlin/Function1;", "", "y", "Ldi5/l;", "getCustomText", "()Ldi5/l;", "setCustomText", "(Ldi5/l;)V", "customText", "z", "getGetIconByValue", "setGetIconByValue", "getIconByValue", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Z", "getValid", "()Z", "setValid", "(Z)V", "valid", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "B", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "getOnSeekBarChangeListener", "()Landroid/widget/SeekBar$OnSeekBarChangeListener;", "setOnSeekBarChangeListener", "(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V", "onSeekBarChangeListener", "Landroid/view/View$OnClickListener;", "C", "Landroid/view/View$OnClickListener;", "getOnIconClickListener", "()Landroid/view/View$OnClickListener;", "setOnIconClickListener", "(Landroid/view/View$OnClickListener;)V", "onIconClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MJTextSeekBar extends ConstraintLayout {
    public static final /* synthetic */ int D = 0;

    /* renamed from: A */
    public boolean valid;

    /* renamed from: B, reason: from kotlin metadata */
    public SeekBar.OnSeekBarChangeListener onSeekBarChangeListener;

    /* renamed from: C, reason: from kotlin metadata */
    public View.OnClickListener onIconClickListener;

    /* renamed from: v */
    public final ImageView f65317v;

    /* renamed from: w */
    public final TextView f65318w;

    /* renamed from: x */
    public final SeekBar f65319x;

    /* renamed from: y, reason: from kotlin metadata */
    public l customText;

    /* renamed from: z, reason: from kotlin metadata */
    public l getIconByValue;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MJTextSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final void setIcon(Drawable drawable) {
        this.f65317v.setImageDrawable(drawable);
    }

    public final void A(float f16) {
        Drawable drawable;
        l lVar = this.getIconByValue;
        if (lVar == null || (drawable = (Drawable) lVar.invoke(Float.valueOf(f16))) == null) {
            return;
        }
        setIcon(drawable);
    }

    public final l getCustomText() {
        return this.customText;
    }

    public final l getGetIconByValue() {
        return this.getIconByValue;
    }

    public final int getMax() {
        return this.f65319x.getMax();
    }

    public final int getMin() {
        return this.f65319x.getMin();
    }

    public final View.OnClickListener getOnIconClickListener() {
        return this.onIconClickListener;
    }

    public final SeekBar.OnSeekBarChangeListener getOnSeekBarChangeListener() {
        return this.onSeekBarChangeListener;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final int getValue() {
        return this.f65319x.getProgress();
    }

    public final void setCustomText(l lVar) {
        this.customText = lVar;
    }

    public final void setFirstMargin(int i16) {
        SeekBar seekBar = this.f65319x;
        ViewGroup.LayoutParams layoutParams = seekBar.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(i16);
        seekBar.setLayoutParams(layoutParams2);
    }

    public final void setGetIconByValue(l lVar) {
        this.getIconByValue = lVar;
    }

    public final void setMax(int i16) {
        this.f65319x.setMax(i16);
    }

    public final void setMin(int i16) {
        this.f65319x.setMin(i16);
    }

    public final void setOnIconClickListener(View.OnClickListener onClickListener) {
        this.onIconClickListener = onClickListener;
        this.f65317v.setOnClickListener(onClickListener);
    }

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.onSeekBarChangeListener = onSeekBarChangeListener;
    }

    public final void setSecondMargin(int i16) {
        SeekBar seekBar = this.f65319x;
        ViewGroup.LayoutParams layoutParams = seekBar.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginEnd(i16);
        seekBar.setLayoutParams(layoutParams2);
    }

    public final void setValid(boolean z16) throws Resources.NotFoundException {
        int i16;
        this.valid = z16;
        SeekBar seekBar = this.f65319x;
        if (z16) {
            seekBar.setAlpha(1.0f);
            i16 = R.color.ac_;
        } else {
            seekBar.setAlpha(0.15f);
            i16 = R.color.ad0;
        }
        seekBar.setEnabled(z16);
        this.f65318w.setTextColor(getResources().getColor(i16, null));
        this.f65317v.setEnabled(z16);
    }

    public final void setValue(float f16) {
        String strValueOf;
        int i16 = (int) f16;
        this.f65319x.setProgress(i16);
        l lVar = this.customText;
        if (lVar == null || (strValueOf = (String) lVar.invoke(Float.valueOf(f16))) == null) {
            strValueOf = String.valueOf(i16);
        }
        this.f65318w.setText(strValueOf);
        A(f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MJTextSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.valid = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ps0.l.f330463g, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(5);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        int integer = typedArrayObtainStyledAttributes.getInteger(2, 100);
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, m.a(a3.f181960a).getDisplayMetrics().density * 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, m.a(a3.f181960a).getDisplayMetrics().density * 0.0f);
        float f16 = typedArrayObtainStyledAttributes.getFloat(8, 14.0f);
        int color = typedArrayObtainStyledAttributes.getColor(7, m.a(context).getColor(R.color.ac_, null));
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = ad.b(context).inflate(R.layout.dgf, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.qbd);
        o.f(viewFindViewById, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewFindViewById;
        this.f65319x = seekBar;
        ViewGroup.LayoutParams layoutParams = seekBar.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart((int) dimension);
        layoutParams2.setMarginEnd((int) dimension2);
        seekBar.setMax(integer);
        seekBar.setOnSeekBarChangeListener(new p(this));
        View viewFindViewById2 = viewInflate.findViewById(R.id.qbh);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f65318w = textView;
        textView.setTextSize(f16);
        textView.setTextColor(color);
        View viewFindViewById3 = viewInflate.findViewById(R.id.h5n);
        o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.f65317v = imageView;
        int i17 = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 20);
        Object parent = imageView.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.c(view) || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new q(imageView, i17, view));
        } else {
            Rect rect = new Rect();
            imageView.getHitRect(rect);
            rect.top -= i17;
            rect.left -= i17;
            rect.bottom += i17;
            rect.right += i17;
            view.setTouchDelegate(new TouchDelegate(rect, imageView));
        }
        if (z16) {
            imageView.setVisibility(8);
        }
        if (drawable != null) {
            seekBar.setThumb(drawable);
        }
        if (drawable2 != null) {
            seekBar.setProgressDrawable(drawable2);
        }
    }
}
