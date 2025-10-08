package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandNumberKeyboardView f86353d;

    public p2(AppBrandNumberKeyboardView appBrandNumberKeyboardView) {
        this.f86353d = appBrandNumberKeyboardView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/AppBrandNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandNumberKeyboardView appBrandNumberKeyboardView = this.f86353d;
        if (appBrandNumberKeyboardView.f86012z == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.tenpay_keyboard_x) {
            int i16 = appBrandNumberKeyboardView.f86010x;
            if (i16 == 1) {
                str = "X";
            } else {
                if (i16 != 2) {
                    ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                str = ".";
            }
        } else {
            String strValueOf = null;
            for (int i17 = 0; i17 < appBrandNumberKeyboardView.f86011y.size(); i17++) {
                if (view.getId() == appBrandNumberKeyboardView.f86011y.valueAt(i17)) {
                    strValueOf = String.valueOf(appBrandNumberKeyboardView.f86011y.keyAt(i17));
                }
            }
            str = strValueOf;
        }
        if (TextUtils.isEmpty(str)) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            appBrandNumberKeyboardView.f86012z.commitText(str, str.length());
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
