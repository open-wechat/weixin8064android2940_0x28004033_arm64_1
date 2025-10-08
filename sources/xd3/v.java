package xd3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class v extends Preference {
    public View K;
    public boolean L;
    public boolean M;
    public boolean N;

    public v(Context context) {
        super(context);
        this.K = null;
        this.L = false;
        this.M = false;
        this.N = true;
        this.G = R.layout.bwh;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View B(View view, ViewGroup viewGroup) {
        if (this.K == null) {
            this.K = G(viewGroup);
        }
        F(this.K);
        return this.K;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        View viewFindViewById = view.findViewById(R.id.j_c);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        int iD = com.tencent.mm.sdk.platformtools.j.d(this.f186180d, 10.0f);
        int i16 = this.L ? iD : 0;
        if (!this.M) {
            iD = 0;
        }
        layoutParams.setMargins(0, i16, 0, iD);
        viewFindViewById.setLayoutParams(layoutParams);
        if (this.N) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/order/ui/preference/MallOrderDividerPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/order/ui/preference/MallOrderDividerPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/order/ui/preference/MallOrderDividerPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/order/ui/preference/MallOrderDividerPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
