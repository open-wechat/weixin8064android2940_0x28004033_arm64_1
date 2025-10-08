package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes.dex */
public class MultiSummaryPreference extends Preference {
    public final Context K;

    public MultiSummaryPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = context;
        this.G = R.layout.byv;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ((TextView) view.findViewById(R.id.obc)).setText((CharSequence) null);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.ns_);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.nsa);
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(8);
        View view2 = (View) view.findViewById(R.id.m38).getParent();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/MultiSummaryPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/profile/ui/MultiSummaryPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.c2p, viewGroup2);
        return viewG;
    }

    public MultiSummaryPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = context;
        this.G = R.layout.byv;
    }
}
