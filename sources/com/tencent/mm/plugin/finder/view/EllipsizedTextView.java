package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000e\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/EllipsizedTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "maxPixels", "Loh5/f0;", "setMaxWidth", "setExtraEllipsizeWidth", "getExtraEllipsizeWidth", "", "getText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class EllipsizedTextView extends AppCompatTextView {

    /* renamed from: g */
    public final String f123065g;

    /* renamed from: h */
    public int f123066h;

    /* renamed from: i */
    public CharSequence f123067i;

    /* renamed from: m */
    public TextView.BufferType f123068m;

    /* renamed from: n */
    public boolean f123069n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EllipsizedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123065g = "\u2026";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12.q2.f225565c);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.f123066h = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean a() {
        if (getEllipsize() == null) {
            return this.f123069n;
        }
        Layout layout = getLayout();
        if (layout == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i16 = 0; i16 < lineCount; i16++) {
            if (layout.getEllipsisCount(i16) > 0) {
                return true;
            }
        }
        return this.f123069n;
    }

    public final void f(int i16, int i17, boolean z16) {
        CharSequence charSequenceSubSequence;
        CharSequence charSequence = this.f123067i;
        boolean z17 = charSequence instanceof SpannableString;
        String str = this.f123065g;
        if (!z17) {
            StringBuilder sb6 = new StringBuilder();
            CharSequence charSequence2 = this.f123067i;
            sb6.append((Object) (charSequence2 != null ? charSequence2.subSequence(i16, i17) : null));
            sb6.append(str);
            super.setText(sb6.toString(), this.f123068m);
            return;
        }
        SpannableString spannableString = charSequence instanceof SpannableString ? (SpannableString) charSequence : null;
        if (spannableString == null || (charSequenceSubSequence = spannableString.subSequence(i16, i17)) == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence);
        if (z16) {
            spannableStringBuilder.append((CharSequence) str);
        }
        super.setText(spannableStringBuilder, this.f123068m);
    }

    /* renamed from: getExtraEllipsizeWidth, reason: from getter */
    public final int getF123066h() {
        return this.f123066h;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    /* renamed from: getText, reason: from getter */
    public CharSequence getF123067i() {
        return this.f123067i;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        super.onMeasure(i16, i17);
        float fMeasureText = getPaint().measureText(this.f123065g) * 1.2f;
        if (getEllipsize() != TextUtils.TruncateAt.END || (i18 = this.f123066h) <= 0 || i18 > getMeasuredWidth() || (getLayout().getEllipsisCount(getLayout().getLineCount() - 1) <= 0 && !this.f123069n)) {
            super.setText(this.f123067i, this.f123068m);
            super.onMeasure(i16, i17);
            return;
        }
        this.f123069n = false;
        int offsetForHorizontal = getLayout().getOffsetForHorizontal(getLayout().getLineCount() - 1, (getMeasuredWidth() - fMeasureText) - this.f123066h);
        CharSequence charSequence = this.f123067i;
        int length = charSequence != null ? charSequence.length() : 0;
        if (offsetForHorizontal >= length || super.getF123067i().length() != length) {
            if (offsetForHorizontal < length || super.getF123067i().length() == length) {
                return;
            }
            super.setText(this.f123067i, this.f123068m);
            super.onMeasure(i16, i17);
            return;
        }
        if (this.f123068m == TextView.BufferType.NORMAL) {
            f(0, offsetForHorizontal, true);
            this.f123069n = true;
        } else {
            f(0, offsetForHorizontal, false);
        }
        super.onMeasure(i16, i17);
    }

    public final void setExtraEllipsizeWidth(int i16) {
        this.f123066h = i16;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i16) {
        super.setMaxWidth(i16);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.f123067i = charSequence;
        this.f123068m = bufferType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EllipsizedTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123065g = "\u2026";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12.q2.f225565c);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.f123066h = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
