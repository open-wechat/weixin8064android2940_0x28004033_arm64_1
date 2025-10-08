package com.tencent.mm.ui.container;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.pluginsdk.ui.otherway.halfscreen.i;
import com.tencent.mm.ui.component.UIComponentActivity;
import d05.g;
import hl.k1;
import kotlin.Metadata;
import ob3.m;
import oh5.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/container/MMCommonActivity;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "common-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MMCommonActivity extends BaseMvvmActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return 0;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean isContentAtTop() {
        for (g gVar : UIComponentActivity.activeUIComponents$default(this, false, 1, null)) {
            if (gVar instanceof m) {
                k1 k1Var = (k1) ((n) ((i) ((m) gVar)).f180530e).getValue();
                if (k1Var.f262755c == null) {
                    k1Var.f262755c = (RecyclerView) k1Var.f262753a.findViewById(R.id.tku);
                }
                if (!k1Var.f262755c.canScrollVertically(-1)) {
                    return true;
                }
            }
        }
        return false;
    }
}
