package xd3;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.base.preference.h0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f422817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f422818e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f422819f;

    public t(u uVar, TextView textView, LinearLayout linearLayout) {
        this.f422819f = uVar;
        this.f422817d = textView;
        this.f422818e = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        u uVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/order/ui/preference/MallOrderDeployablePreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = this.f422817d;
        textView.setVisibility(8);
        int i16 = 0;
        while (true) {
            uVar = this.f422819f;
            String[] strArr = uVar.N;
            if (i16 >= strArr.length) {
                break;
            }
            String str = strArr[i16];
            uVar.getClass();
            TextView textView2 = new TextView(uVar.f186180d);
            textView2.setText(str);
            textView2.setTextSize(16.0f);
            textView2.setTextColor(u.R);
            if (uVar.Q) {
                textView2.setSingleLine(true);
                textView2.setEllipsize(uVar.P);
            } else {
                textView2.setSingleLine(false);
            }
            this.f422818e.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
            i16++;
        }
        textView.setOnClickListener(null);
        com.tencent.mm.ui.base.preference.r rVar = uVar.L;
        if (rVar != null) {
            ((h0) rVar).notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/order/ui/preference/MallOrderDeployablePreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
