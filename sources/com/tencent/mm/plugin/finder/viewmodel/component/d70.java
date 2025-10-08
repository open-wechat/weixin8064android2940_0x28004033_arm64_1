package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class d70 extends FinderFragmentChangeObserver {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTabUIC f126070d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d70(FinderTabUIC finderTabUIC, AppCompatActivity appCompatActivity, List list) {
        super((MMActivity) appCompatActivity, list);
        this.f126070d = finderTabUIC;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        StringBuilder sb6 = new StringBuilder("to :");
        sb6.append(i17);
        sb6.append(" lastIndex:");
        FinderTabUIC finderTabUIC = this.f126070d;
        sb6.append(finderTabUIC.f125646d);
        com.tencent.mm.sdk.platformtools.m2.j(FinderFragmentChangeObserver.TAG, sb6.toString(), null);
        finderTabUIC.f125646d = i17;
        FinderTabUIC.h4(finderTabUIC, i17, false, 2, null);
        Iterator it = finderTabUIC.f125654o.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.r9) it.next()).i(i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        Iterator it = this.f126070d.f125654o.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.r9) it.next()).l(z16, i16, fragment);
        }
    }
}
