package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.x2c.X2CTextView;
import tw4.n;

/* loaded from: classes4.dex */
public class EllipsizeTextView extends X2CTextView {

    /* renamed from: g, reason: collision with root package name */
    public String f185642g;

    /* renamed from: h, reason: collision with root package name */
    public int f185643h;

    /* renamed from: i, reason: collision with root package name */
    public int f185644i;

    /* renamed from: m, reason: collision with root package name */
    public n f185645m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f185646n;

    public EllipsizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(CharSequence charSequence, String str, int i16, int i17) {
        this.f185642g = str;
        this.f185643h = i16;
        this.f185644i = i17;
        this.f185646n = charSequence;
        setText(((Object) this.f185646n) + "  " + str);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (getMeasuredWidth() <= 0 || x8.K0(this.f185642g) || this.f185645m == null || getText() == null || getText().length() <= 0) {
            return;
        }
        CharSequence charSequenceA = this.f185645m.a(this, this.f185646n, this.f185642g, this.f185643h, this.f185644i);
        this.f185642g = null;
        setText(charSequenceA, TextView.BufferType.SPANNABLE);
        requestLayout();
    }

    public void setLayoutCallback(n nVar) {
        this.f185645m = nVar;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public EllipsizeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
