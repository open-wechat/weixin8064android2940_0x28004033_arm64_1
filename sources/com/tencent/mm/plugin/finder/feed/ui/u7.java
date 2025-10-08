package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.io1;
import wq4.l62;

/* loaded from: classes.dex */
public final class u7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorCreateVoteUI f104777a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f104778b;

    public u7(FinderLiveAnchorCreateVoteUI finderLiveAnchorCreateVoteUI, String str) {
        this.f104777a = finderLiveAnchorCreateVoteUI;
        this.f104778b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        FinderLiveAnchorCreateVoteUI finderLiveAnchorCreateVoteUI = this.f104777a;
        if (i16 == 0 && fVar.f66521b == 0) {
            Intent intent = new Intent();
            intent.setClass(finderLiveAnchorCreateVoteUI.getContext(), FinderLiveVoteHistoryUI.class);
            l62 l62Var = new l62();
            l62Var.set(0, ((io1) fVar.f66523d).getList(1));
            l62Var.set(2, Integer.valueOf(((io1) fVar.f66523d).getInteger(3)));
            l62Var.set(1, ((io1) fVar.f66523d).getByteString(2));
            intent.putExtra("finderlivehistoryparamvotinginfo", l62Var.toByteArray());
            intent.putExtra("finderlivedetailparamusername", this.f104778b);
            AppCompatActivity context = finderLiveAnchorCreateVoteUI.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorCreateVoteUI$onCreate$1$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorCreateVoteUI$onCreate$1$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            tw4.u7.g(finderLiveAnchorCreateVoteUI.getContext(), finderLiveAnchorCreateVoteUI.getContext().getResources().getString(R.string.ejg));
        }
        return oh5.f0.f319900a;
    }
}
