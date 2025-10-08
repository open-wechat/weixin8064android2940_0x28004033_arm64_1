package ng3;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes13.dex */
public final class x implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTopicFlowView f311187d;

    public x(BizProfileTopicFlowView bizProfileTopicFlowView) {
        this.f311187d = bizProfileTopicFlowView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        di5.l lVar;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        hg3.y yVar = (hg3.y) holder.f20435i;
        if (yVar != null) {
            BizProfileTopicFlowView bizProfileTopicFlowView = this.f311187d;
            WxRecyclerAdapter wxRecyclerAdapter = bizProfileTopicFlowView.adapter;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = bizProfileTopicFlowView.foldAdapter;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyDataSetChanged();
            }
            s presenter = bizProfileTopicFlowView.getPresenter();
            if (presenter == null || (lVar = presenter.f311181f) == null) {
                return;
            }
            lVar.invoke(yVar);
        }
    }
}
