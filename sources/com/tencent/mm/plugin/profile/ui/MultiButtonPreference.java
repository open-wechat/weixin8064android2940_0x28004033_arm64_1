package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes.dex */
public class MultiButtonPreference extends Preference {
    public String K;
    public String L;
    public View.OnClickListener M;
    public View.OnClickListener N;

    public MultiButtonPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.f45382cb2;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        Integer num;
        Integer num2;
        int i16;
        Button button;
        int i17;
        Button button2;
        Integer num3;
        super.F(view);
        Button button3 = (Button) view.findViewById(R.id.b38);
        View viewFindViewById = view.findViewById(R.id.b39);
        Button button4 = (Button) view.findViewById(R.id.b3_);
        View viewFindViewById2 = view.findViewById(R.id.b3a);
        Button button5 = (Button) view.findViewById(R.id.b3b);
        view.setBackgroundColor(0);
        if (x8.K0(this.K)) {
            button3.setVisibility(8);
        } else {
            button3.setVisibility(0);
            button3.setText(this.K);
        }
        if (x8.K0(this.L)) {
            num = 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            num2 = 8;
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i16 = 8;
            button4.setVisibility(8);
        } else {
            if (x8.K0(this.K)) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                num3 = 8;
                a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                num = 0;
            } else {
                num3 = 8;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                num = 0;
                a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            button4.setVisibility(0);
            button4.setText(this.L);
            num2 = num3;
            i16 = 8;
        }
        if (x8.K0(null)) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(num2);
            Collections.reverse(arrayList4);
            a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            button = button5;
            a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            button.setVisibility(i16);
        } else {
            if (x8.K0(this.L)) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(num2);
                Collections.reverse(arrayList5);
                a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                button2 = button5;
                i17 = 0;
                a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                i17 = 0;
                button2 = button5;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(num);
                Collections.reverse(arrayList6);
                a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/MultiButtonPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            button2.setVisibility(i17);
            button2.setText((CharSequence) null);
            button = button2;
        }
        button3.setOnClickListener(this.M);
        button4.setOnClickListener(this.N);
        button.setOnClickListener(null);
    }

    public MultiButtonPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.G = R.layout.f45382cb2;
    }

    public MultiButtonPreference(Context context) {
        super(context);
        this.G = R.layout.f45382cb2;
    }
}
