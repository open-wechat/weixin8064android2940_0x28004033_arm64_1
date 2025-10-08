package com.tencent.mm.plugin.sns.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class HalfScreenAddBrandView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f160781d;

    /* renamed from: e, reason: collision with root package name */
    public View f160782e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f160783f;

    public HalfScreenAddBrandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.view.HalfScreenAddBrandView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/sns/ui/view/HalfScreenAddBrandView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.f40185b01 || view.getId() == R.id.bys) {
            throw null;
        }
        a.h(this, "com/tencent/mm/plugin/sns/ui/view/HalfScreenAddBrandView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.view.HalfScreenAddBrandView");
    }

    public HalfScreenAddBrandView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f160781d = context;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.view.HalfScreenAddBrandView");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45220bj5, this);
        this.f160782e = viewInflate;
        this.f160783f = (WeImageView) viewInflate.findViewById(R.id.bys);
        ((Button) this.f160782e.findViewById(R.id.f40185b01)).setOnClickListener(this);
        this.f160783f.setOnClickListener(this);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.view.HalfScreenAddBrandView");
    }
}
