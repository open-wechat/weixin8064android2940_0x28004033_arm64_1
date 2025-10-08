package com.tencent.mm.plugin.gamelive.playgame;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class g extends r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f133639e;

    public g(c cVar) {
        this.f133639e = cVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44138f6;
    }

    @Override // c75.r
    public void h(s0 s0Var, c75.c cVar, int i16, int i17, boolean z16, List list) {
        f fVar = (f) cVar;
        ((TextView) s0Var.n(R.id.kro)).setText(fVar.f133637d);
        if (fVar.f133638e == this.f133639e.f133634h) {
            View viewN = s0Var.n(R.id.krn);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameConditionConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameCondition;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameConditionConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameCondition;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN2 = s0Var.n(R.id.krn);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameConditionConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameCondition;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameConditionConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/gamelive/playgame/GameLivePlayGameConditionChoosePage$PlayGameCondition;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 s0Var, int i16) {
    }
}
