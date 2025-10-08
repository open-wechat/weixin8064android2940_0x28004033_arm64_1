package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.ay1;
import wq4.jp1;
import wq4.uz1;

/* loaded from: classes2.dex */
public final class hs extends c75.r {
    public hs() {
        oh5.h.a(gs.f97902d);
    }

    @Override // c75.r
    public int e() {
        return R.layout.b7_;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        uz1 uz1Var;
        sf2.o2 item = (sf2.o2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.lyh);
        String strR1 = item.R1();
        if (viewN != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.f().c(new oe2.z3(strR1, f40.f119622f), (ImageView) viewN, p1Var.h(oe2.o1.f319025d));
        }
        FinderObject finderObject = item.f355502n;
        jp1 liveInfo = finderObject.getLiveInfo();
        long j16 = (liveInfo == null || (uz1Var = (uz1) liveInfo.getCustom(44)) == null) ? 0L : uz1Var.getLong(1);
        StringBuilder sb6 = new StringBuilder("replay:");
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        oh5.f0 f0Var = null;
        String description = objectDesc != null ? objectDesc.getDescription() : null;
        if (description == null) {
            description = "";
        }
        sb6.append(description);
        sb6.append("(feedId:");
        sb6.append(ah0.v.t(finderObject.getId()));
        sb6.append(",liveId:");
        jp1 liveInfo2 = finderObject.getLiveInfo();
        sb6.append(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null);
        sb6.append("),");
        sb6.append(item.T1());
        sb6.append(',');
        jp1 liveInfo3 = finderObject.getLiveInfo();
        qd2.a aVar = qd2.a.f335566a;
        sb6.append(liveInfo3 != null ? qd2.a.i(aVar, liveInfo3, "FinderLiveReplayFeed", false, 2, null) : "");
        sb6.append(" ,watchUV:");
        sb6.append(j16);
        sb6.append(", purchaseInfo:");
        jp1 liveInfo4 = finderObject.getLiveInfo();
        sb6.append(aVar.l(liveInfo4 != null ? (ay1) liveInfo4.getCustom(28) : null));
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileReplayLiveConvert", sb6.toString(), null);
        View viewN2 = holder.n(R.id.lyd);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileReplayLiveForAllConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLiveReplayFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderProfileReplayLiveForAllConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLiveReplayFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (finderObject.getLiveInfo() != null) {
            ((TextView) holder.n(R.id.lyj)).setText(com.tencent.mm.plugin.finder.assist.w2.l(com.tencent.mm.sdk.platformtools.a3.f181960a, r1.getInteger(6) * 1000));
            ((TextView) holder.n(R.id.lyj)).setVisibility(0);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ((TextView) holder.n(R.id.lyj)).setVisibility(4);
        }
        View viewN3 = holder.n(R.id.f42921lz0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileReplayLiveForAllConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLiveReplayFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderProfileReplayLiveForAllConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLiveReplayFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) holder.n(R.id.ly6)).setVisibility(8);
        ((WeImageView) holder.n(R.id.lyk)).setVisibility(8);
        ((TextView) holder.n(R.id.lyt)).setVisibility(8);
        View viewN4 = holder.n(R.id.lyq);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileReplayLiveForAllConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLiveReplayFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderProfileReplayLiveForAllConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLiveReplayFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.lyr);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        j42.n.b((TextView) viewN, false);
    }
}
