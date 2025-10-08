package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import java.util.ArrayList;
import r75.a0;
import s65.g0;
import s65.h0;

/* loaded from: classes3.dex */
public class ExpandTextView extends FrameLayout implements View.OnClickListener, a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f199988d;

    /* renamed from: e, reason: collision with root package name */
    public MMNeat7extView f199989e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f199990f;

    public ExpandTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f199990f = false;
    }

    public TextView getExpandTextView() {
        return this.f199988d;
    }

    public MMNeat7extView getTextView() {
        return this.f199989e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/ExpandTextView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!this.f199990f) {
            this.f199990f = true;
            this.f199989e.setMaxLines(Integer.MAX_VALUE);
            this.f199988d.animate().alpha(0.0f).setDuration(300L).setListener(new g0(this)).start();
        }
        ie0.a.h(this, "com/tencent/mm/view/ExpandTextView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f199989e = new MMNeat7extView(getContext());
        addView(this.f199989e, new FrameLayout.LayoutParams(-1, -1));
        this.f199988d = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 85;
        addView(this.f199988d, layoutParams);
        this.f199988d.setOnClickListener(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f199990f) {
            return;
        }
        rb5.a aVarI = this.f199989e.i(getMeasuredWidth(), getMeasuredHeight());
        if (aVarI == null) {
            m2.e("MicroMsg.ExpandTextView", "layout is null!", null);
            this.f199988d.setVisibility(8);
        } else if (((NeatLayout) aVarI).L > 0) {
            this.f199988d.setVisibility(0);
        } else {
            this.f199988d.setVisibility(8);
        }
    }

    public void setExpandIconText(String str) {
    }

    public void setExpandTextColor(int i16) {
        this.f199988d.setTextColor(i16);
    }

    public void setExpandTextSize(float f16) {
        this.f199988d.setTextSize(0, f16);
    }

    public void setLineSpacingExtra(int i16) {
        this.f199989e.setSpacingAdd(i16);
    }

    public void setMaxLines(int i16) {
        this.f199989e.setMaxLines(i16);
    }

    public void setOnExpandListener(h0 h0Var) {
    }

    public void setTextColor(int i16) {
        this.f199989e.setTextColor(i16);
    }

    public void setTextSize(float f16) {
        this.f199989e.l(0, f16);
    }

    public ExpandTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f199990f = false;
    }
}
