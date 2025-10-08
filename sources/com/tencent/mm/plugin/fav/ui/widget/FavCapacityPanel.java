package com.tencent.mm.plugin.fav.ui.widget;

import a12.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import vz1.o1;

/* loaded from: classes10.dex */
public class FavCapacityPanel extends LinearLayout {

    /* renamed from: d */
    public LinearLayout f95858d;

    /* renamed from: e */
    public long f95859e;

    /* renamed from: f */
    public TextView f95860f;

    /* renamed from: g */
    public int f95861g;

    /* renamed from: h */
    public long f95862h;

    public FavCapacityPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f95861g = 0;
        a aVar = new a(this);
        this.f95858d = this;
        View viewInflate = View.inflate(getContext(), R.layout.aby, null);
        viewInflate.measure(-2, -2);
        View viewFindViewById = viewInflate.findViewById(R.id.dtk);
        View viewFindViewById2 = viewInflate.findViewById(R.id.dtl);
        this.f95860f = (TextView) viewInflate.findViewById(R.id.dti);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.width = viewInflate.getMeasuredWidth();
        viewFindViewById.setLayoutParams(layoutParams);
        viewFindViewById2.setOnClickListener(aVar);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 1.0f;
        this.f95858d.addView(viewInflate, layoutParams2);
        this.f95859e = o1.H() / 1048576;
        this.f95862h = o1.X() / 1048576;
        TextView textView = this.f95860f;
        Context context2 = textView.getContext();
        Object[] objArr = new Object[2];
        long j16 = this.f95862h - this.f95859e;
        objArr[0] = Long.valueOf(j16 <= 0 ? 0L : j16);
        objArr[1] = Long.valueOf(this.f95859e);
        textView.setText(context2.getString(R.string.c9f, objArr));
    }
}
