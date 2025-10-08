package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class MMTabView extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public TextView f185340d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f185341e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f185342f;

    /* renamed from: g, reason: collision with root package name */
    public final int f185343g;

    /* renamed from: h, reason: collision with root package name */
    public int f185344h;

    public MMTabView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185344h = 0;
        b();
    }

    public void a() {
        getUnread();
        dw4.b.f216875a.d(this, getText(), getUnread(), this.f185343g);
    }

    public final void b() {
        this.f185344h = getResources().getDimensionPixelSize(R.dimen.j_);
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        boolean zJ = com.tencent.mm.sdk.platformtools.k2.j();
        boolean zEqualsIgnoreCase = strD.equalsIgnoreCase("en");
        int iQ = zJ ? (int) (is4.a.q(getContext()) * is4.a.b(getContext(), 2)) : 0;
        TextView textView = new TextView(getContext());
        this.f185340d = textView;
        textView.setSingleLine();
        this.f185340d.setEllipsize(TextUtils.TruncateAt.END);
        this.f185340d.setTextColor(getResources().getColorStateList(R.color.aaq));
        this.f185340d.setTextSize(0, is4.a.h(getContext(), R.dimen.f36665h2));
        this.f185340d.setText("");
        if (zJ) {
            TextView textView2 = this.f185340d;
            textView2.setTextSize(0, textView2.getTextSize() + iQ);
            this.f185340d.setTypeface(null, 0);
        } else if (zEqualsIgnoreCase) {
            this.f185340d.setTypeface(null, 1);
        }
        addView(this.f185340d);
        ImageView imageView = new ImageView(getContext());
        this.f185341e = imageView;
        imageView.setBackgroundResource(R.drawable.b8i);
        this.f185341e.setVisibility(4);
        addView(this.f185341e);
        TextView textView3 = new TextView(getContext());
        this.f185342f = textView3;
        textView3.setTextColor(getResources().getColor(R.color.f36366ab0));
        this.f185342f.setTextSize(1, 11.0f);
        this.f185342f.setBackgroundResource(com.tencent.mm.ui.tools.tb.a(getContext()));
        this.f185342f.setTypeface(Typeface.DEFAULT_BOLD);
        this.f185342f.setGravity(17);
        this.f185342f.setVisibility(4);
        addView(this.f185342f);
        setBackgroundResource(R.drawable.bfk);
    }

    public void c(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f185342f.setVisibility(4);
        } else {
            this.f185342f.setVisibility(0);
            this.f185342f.post(new sd(this, str, i16));
        }
    }

    public String getText() {
        return this.f185340d.getText().toString();
    }

    public String getUnread() {
        return this.f185342f.getText().toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int i26 = i18 - i16;
        int i27 = i19 - i17;
        int measuredWidth = (i26 - this.f185340d.getMeasuredWidth()) / 2;
        int measuredWidth2 = this.f185340d.getMeasuredWidth() + measuredWidth;
        int measuredHeight = (i27 - this.f185340d.getMeasuredHeight()) / 2;
        this.f185340d.layout(measuredWidth, measuredHeight, measuredWidth2, this.f185340d.getMeasuredHeight() + measuredHeight);
        int i28 = this.f185344h + measuredWidth2;
        int measuredWidth3 = this.f185341e.getMeasuredWidth() + i28;
        int measuredHeight2 = (i27 - this.f185341e.getMeasuredHeight()) / 2;
        this.f185341e.layout(i28, measuredHeight2, measuredWidth3, this.f185341e.getMeasuredHeight() + measuredHeight2);
        if (measuredWidth - this.f185344h < this.f185342f.getMeasuredWidth()) {
            int measuredWidth4 = i26 - this.f185342f.getMeasuredWidth();
            int measuredWidth5 = this.f185342f.getMeasuredWidth() + measuredWidth4;
            int measuredHeight3 = (i27 - this.f185342f.getMeasuredHeight()) / 2;
            this.f185342f.layout(measuredWidth4, measuredHeight3, measuredWidth5, this.f185342f.getMeasuredHeight() + measuredHeight3);
            return;
        }
        int i29 = measuredWidth2 + this.f185344h;
        int measuredWidth6 = this.f185342f.getMeasuredWidth() + i29;
        int measuredHeight4 = (i27 - this.f185342f.getMeasuredHeight()) / 2;
        this.f185342f.layout(i29, measuredHeight4, measuredWidth6, this.f185342f.getMeasuredHeight() + measuredHeight4);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int size = (View.MeasureSpec.getSize(i16) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i17) - getPaddingTop()) - getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f185340d.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), iMakeMeasureSpec);
        this.f185341e.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), iMakeMeasureSpec);
        this.f185342f.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), iMakeMeasureSpec);
        setMeasuredDimension(size, size2);
    }

    public void setText(int i16) {
        this.f185340d.setText(i16);
    }

    public void setTextColor(int i16) {
        this.f185340d.setTextColor(i16);
    }

    public void setUnread(String str) {
        c(str, com.tencent.mm.ui.tools.tb.b(getContext(), Integer.parseInt(str)));
    }

    public void setText(String str) {
        this.f185340d.setText(str);
    }

    public MMTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185344h = 0;
        b();
    }

    public MMTabView(Context context, int i16) {
        super(context);
        this.f185344h = 0;
        b();
        this.f185343g = i16;
        a();
    }
}
