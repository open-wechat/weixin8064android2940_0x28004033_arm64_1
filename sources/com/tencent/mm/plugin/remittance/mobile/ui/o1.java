package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class o1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f147391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147392e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(MobileRemittanceUI mobileRemittanceUI, List list) {
        super(false);
        this.f147392e = mobileRemittanceUI;
        this.f147391d = list;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        for (View view2 : this.f147391d) {
            View viewFindViewById = view2.findViewById(R.id.jnc);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemittanceUI$25", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemittanceUI$25", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setContentDescription(((TextView) view2.findViewById(R.id.jnd)).getText());
        }
        ImageView imageView = (ImageView) view.getTag();
        int iIntValue = ((Integer) imageView.getTag()).intValue();
        MobileRemittanceUI mobileRemittanceUI = this.f147392e;
        mobileRemittanceUI.T = iIntValue;
        imageView.setVisibility(0);
        view.setContentDescription(mobileRemittanceUI.getString(R.string.hhu) + ((Object) ((TextView) view.findViewById(R.id.jnd)).getText()));
        view.sendAccessibilityEvent(32768);
    }
}
