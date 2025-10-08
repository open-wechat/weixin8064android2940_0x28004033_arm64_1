package com.tencent.mm.plugin.finder.nearby.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.nk;
import ei2.p;
import ei2.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import p55.d;
import ph5.z;
import qb2.xc;
import rg2.t2;
import tw4.a;
import wq4.ar2;

@a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/FinderLivePlayTogetherFlowUI;", "Lcom/tencent/mm/plugin/finder/nearby/ui/FinderLiveSquareSpecialTempUI;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes6.dex */
public final class FinderLivePlayTogetherFlowUI extends FinderLiveSquareSpecialTempUI {
    @Override // com.tencent.mm.plugin.finder.nearby.ui.FinderLiveSquareSpecialTempUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ds_;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.ui.FinderLiveSquareSpecialTempUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{jz.class, q.class, p.class, t2.class});
    }

    @Override // com.tencent.mm.plugin.finder.nearby.ui.FinderLiveSquareSpecialTempUI, com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ar2 ar2Var;
        String str;
        TextView textView;
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.md6);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/FinderLivePlayTogetherFlowUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/ui/FinderLivePlayTogetherFlowUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        xc xcVarA = xc.f335132j.a(getContext().getIntent());
        if (xcVarA != null && (ar2Var = xcVarA.f335136c) != null && (str = ar2Var.f395032e) != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null && (textView = (TextView) findViewById(R.id.fnn)) != null) {
                textView.setText(str);
            }
        }
        View viewFindViewById2 = findViewById(R.id.f39177ej);
        if (viewFindViewById2 != null) {
            int iH = nk.h(getContext());
            viewFindViewById2.setPadding(0, iH, 0, 0);
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iH + is4.a.b(getContext(), 48);
            }
            viewFindViewById2.requestLayout();
        }
    }
}
