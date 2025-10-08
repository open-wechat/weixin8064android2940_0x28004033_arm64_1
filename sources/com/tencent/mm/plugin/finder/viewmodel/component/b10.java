package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class b10 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m10 f125808d;

    public b10(m10 m10Var) {
        this.f125808d = m10Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        RecyclerView recyclerView;
        String string;
        FinderObject feedObject;
        g4Var.clear();
        m10 m10Var = this.f125808d;
        BaseFinderFeed baseFinderFeed = m10Var.f127065e;
        if (baseFinderFeed == null || m10Var.f127067g == null) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        v4Var.j(m10Var.getContext(), g4Var, baseFinderFeed);
        v4Var.r(m10Var.getContext(), g4Var, baseFinderFeed);
        v4Var.o(m10Var.getContext(), g4Var, baseFinderFeed);
        FinderItem feedObject2 = baseFinderFeed.getFeedObject();
        boolean zQ = (feedObject2 == null || (feedObject = feedObject2.getFeedObject()) == null) ? false : j42.i0.q(feedObject);
        RecyclerView recyclerView2 = ((RefreshLoadMoreLayout) m10Var.getContext().findViewById(R.id.m6e)).getRecyclerView();
        if (!zQ) {
            if (recyclerView2 != null) {
                string = FinderSpeedControlUIC.B.b(recyclerView2);
            } else {
                string = m10Var.getContext().getString(R.string.gue);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            g4Var.g(116, string, R.raw.icons_outlined_play_control_2);
        }
        v4Var.c(m10Var.getContext(), g4Var, baseFinderFeed);
        v4Var.l(m10Var.getContext(), g4Var, baseFinderFeed);
        if (g4Var.z()) {
            com.tencent.mm.plugin.finder.view.xh xhVar = m10Var.f127064d;
            TextView textView = xhVar != null ? xhVar.f125333p : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.view.xh xhVar2 = m10Var.f127064d;
            recyclerView = xhVar2 != null ? xhVar2.f125327j : null;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
            return;
        }
        com.tencent.mm.plugin.finder.view.xh xhVar3 = m10Var.f127064d;
        TextView textView2 = xhVar3 != null ? xhVar3.f125333p : null;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        com.tencent.mm.plugin.finder.view.xh xhVar4 = m10Var.f127064d;
        recyclerView = xhVar4 != null ? xhVar4.f125327j : null;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        m10.B3(m10Var, g4Var);
    }
}
