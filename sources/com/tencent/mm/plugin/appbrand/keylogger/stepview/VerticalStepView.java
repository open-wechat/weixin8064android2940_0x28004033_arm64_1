package com.tencent.mm.plugin.appbrand.keylogger.stepview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;
import u3.f;
import u3.j;
import z81.b;
import z81.d;

/* loaded from: classes8.dex */
public class VerticalStepView extends LinearLayout implements d {

    /* renamed from: d */
    public RelativeLayout f79304d;

    /* renamed from: e */
    public VerticalStepViewIndicator f79305e;

    /* renamed from: f */
    public List f79306f;

    /* renamed from: g */
    public final int f79307g;

    /* renamed from: h */
    public final int f79308h;

    /* renamed from: i */
    public final int f79309i;

    /* renamed from: m */
    public TextView f79310m;

    public VerticalStepView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() {
        RelativeLayout relativeLayout = this.f79304d;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            List<Float> circleCenterPointPositionList = this.f79305e.getCircleCenterPointPositionList();
            if (this.f79306f == null || circleCenterPointPositionList == null || circleCenterPointPositionList.size() <= 0) {
                return;
            }
            for (int i16 = 0; i16 < this.f79306f.size(); i16++) {
                TextView textView = new TextView(getContext());
                this.f79310m = textView;
                textView.setTextSize(2, this.f79309i);
                this.f79310m.setText(((b) this.f79306f.get(i16)).f442787a);
                this.f79310m.setY(circleCenterPointPositionList.get(i16).floatValue() - (this.f79305e.getCircleRadius() / 2.0f));
                this.f79310m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                if (i16 <= 0) {
                    this.f79310m.setTypeface(null, 1);
                    this.f79310m.setTextColor(this.f79308h);
                } else {
                    this.f79310m.setTextColor(this.f79307g);
                }
                this.f79304d.addView(this.f79310m);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public VerticalStepView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        Context context2 = getContext();
        Object obj = j.f369215a;
        this.f79307g = f.a(context2, R.color.a9r);
        this.f79308h = f.a(getContext(), android.R.color.white);
        this.f79309i = 14;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.d_h, this);
        VerticalStepViewIndicator verticalStepViewIndicator = (VerticalStepViewIndicator) viewInflate.findViewById(R.id.nid);
        this.f79305e = verticalStepViewIndicator;
        verticalStepViewIndicator.setOnDrawListener(this);
        this.f79304d = (RelativeLayout) viewInflate.findViewById(R.id.m6n);
    }
}
