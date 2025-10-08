package mf2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberTimelineLoader;
import com.tencent.mm.plugin.finder.feed.nl;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberTimelineUI;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.pg;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o0 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderMemberTimelineUI f304816a;

    /* renamed from: b */
    public final /* synthetic */ FinderMemberTimelineLoader f304817b;

    public o0(FinderMemberTimelineUI finderMemberTimelineUI, FinderMemberTimelineLoader finderMemberTimelineLoader) {
        this.f304816a = finderMemberTimelineUI;
        this.f304817b = finderMemberTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderMemberTimelineUI activity = this.f304816a;
        nl nlVar = activity.f114501v;
        if (nlVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = nlVar.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            int initPos = this.f304817b.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberTimelineUI$initOnCreate$1$3", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/member/ui/FinderMemberTimelineUI$initOnCreate$1$3", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        pg pgVar = (pg) d05.z.f207384a.a(activity).a(pg.class);
        nl nlVar2 = activity.f114501v;
        if (nlVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        pgVar.D3(nlVar2.getRecyclerView());
        nl nlVar3 = activity.f114501v;
        if (nlVar3 != null) {
            nlVar3.getRecyclerView().f(activity.I);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
