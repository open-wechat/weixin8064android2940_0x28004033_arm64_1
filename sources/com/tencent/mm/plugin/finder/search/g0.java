package com.tencent.mm.plugin.finder.search;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI31;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFansSearchUI f118258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(FinderFansSearchUI finderFansSearchUI) {
        super(1);
        this.f118258d = finderFansSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent fansId = (Intent) obj;
        kotlin.jvm.internal.o.g(fansId, "fansId");
        FinderFansSearchUI finderFansSearchUI = this.f118258d;
        com.tencent.mm.plugin.finder.view.w2 w2Var = finderFansSearchUI.D;
        if (w2Var != null) {
            w2Var.h();
        }
        Intent intent = new Intent();
        intent.putExtra("FansId", fansId);
        intent.setClass(finderFansSearchUI.getContext(), OccupyFinderUI31.class);
        AppCompatActivity context = finderFansSearchUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$FansSearchAdapter$onBindViewHolder$1$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$FansSearchAdapter$onBindViewHolder$1$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
