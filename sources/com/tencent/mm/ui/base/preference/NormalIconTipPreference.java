package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class NormalIconTipPreference extends NormalIconPreference {
    public TextView Q1;
    public String R1;

    public NormalIconTipPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        this.Q1 = (TextView) view.findViewById(R.id.h7p);
        m0();
        View viewFindViewById = view.findViewById(R.id.m4_);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/base/preference/NormalIconTipPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/base/preference/NormalIconTipPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.base.preference.NormalIconPreference, com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        return super.G(viewGroup);
    }

    public final void m0() {
        if (this.Q1 != null) {
            if (x8.K0(this.R1)) {
                this.Q1.setVisibility(8);
                this.Q1.setText("");
            } else {
                this.Q1.setVisibility(0);
                this.Q1.setText(this.R1);
            }
        }
    }

    public NormalIconTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Q1 = null;
        this.R1 = "";
    }
}
