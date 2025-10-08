package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI31;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFansListUI f121713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(FinderFansListUI finderFansListUI) {
        super(1);
        this.f121713d = finderFansListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        kotlin.jvm.internal.o.g(intent, "intent");
        FinderFansListUI finderFansListUI = this.f121713d;
        com.tencent.mm.plugin.finder.view.w2 w2Var = finderFansListUI.f120890y;
        if (w2Var != null) {
            w2Var.h();
        }
        intent.setClass(finderFansListUI.getContext(), OccupyFinderUI31.class);
        AppCompatActivity context = finderFansListUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderFansListUI$initView$3$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/ui/FinderFansListUI$initView$3$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
