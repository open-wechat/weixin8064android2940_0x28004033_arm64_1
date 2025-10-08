package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.n62;

/* loaded from: classes.dex */
public final class hd extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoteHistoryUI f104362d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(FinderLiveVoteHistoryUI finderLiveVoteHistoryUI) {
        super(1);
        this.f104362d = finderLiveVoteHistoryUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n62 cfg = (n62) obj;
        kotlin.jvm.internal.o.g(cfg, "cfg");
        Intent intent = new Intent();
        FinderLiveVoteHistoryUI finderLiveVoteHistoryUI = this.f104362d;
        intent.setClass(finderLiveVoteHistoryUI.getContext(), FinderLiveVoteHistoryItemUI.class);
        intent.putExtra("finderlivedetailparamvotinginfo", cfg.toByteArray());
        AppCompatActivity context = finderLiveVoteHistoryUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryUI$onCreate$1$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveVotingInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryUI$onCreate$1$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveVotingInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
