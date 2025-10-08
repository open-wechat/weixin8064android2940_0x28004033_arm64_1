package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class MMDatePickerView extends LinearLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public Button f197917d;

    /* renamed from: e, reason: collision with root package name */
    public Button f197918e;

    /* renamed from: f, reason: collision with root package name */
    public Button f197919f;

    /* renamed from: g, reason: collision with root package name */
    public MMSpinnerDatePicker f197920g;

    public MMDatePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = ad.b(context).inflate(R.layout.byb, this);
        this.f197917d = (Button) viewInflate.findViewById(R.id.ptb);
        this.f197918e = (Button) viewInflate.findViewById(R.id.jqe);
        this.f197919f = (Button) viewInflate.findViewById(R.id.cqv);
        this.f197920g = (MMSpinnerDatePicker) viewInflate.findViewById(R.id.jlu);
        this.f197917d.setOnClickListener(this);
        this.f197918e.setOnClickListener(this);
        this.f197919f.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/MMDatePickerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        if (id6 == R.id.ptb) {
            this.f197920g.setPickerMode(0);
        } else if (id6 == R.id.jqe) {
            this.f197920g.setPickerMode(1);
        } else {
            this.f197920g.setPickerMode(2);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/MMDatePickerView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public MMDatePickerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
