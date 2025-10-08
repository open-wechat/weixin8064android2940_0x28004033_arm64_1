package com.tencent.mm.plugin.finder.ui.fav;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import java.util.ArrayList;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class d0 extends o {

    /* renamed from: o */
    public final int f121478o;

    /* renamed from: p */
    public final String f121479p = "FinderGlobalMixFavPresenter";

    /* renamed from: q */
    public final oh5.g f121480q = oh5.h.a(new c0(this));

    public d0(int i16) {
        this.f121478o = i16;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.o
    public BaseFinderFeedLoader J(al2 al2Var) {
        FinderMixAllFeedLoader finderMixAllFeedLoader = new FinderMixAllFeedLoader(false, al2Var, 4, this.f121478o);
        finderMixAllFeedLoader.f101669h = new a0(finderMixAllFeedLoader, this);
        return finderMixAllFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public ArrayList c() {
        return x().getDataList();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void i(u callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f121470e = callback;
        e().g();
        Dispatcher.register$default(x(), (b0) ((oh5.n) this.f121480q).getValue(), false, 2, null);
        n();
        e().j();
        r();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a, gj2.a
    public void onDetach() {
        super.onDetach();
        x().unregister((b0) ((oh5.n) this.f121480q).getValue());
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.o
    public int t(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.o
    public String v(int i16, long j16) throws Throwable {
        if (i16 >= 0 && i16 < c().size()) {
            Object obj = c().get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            j5 j5Var = (j5) obj;
            if (j5Var instanceof sf2.a0) {
                cl2.e0.f24667a.d(35, "", new z(j5Var.getItemId()), true);
                return ah0.v.t(j5Var.getItemId());
            }
        }
        return super.v(i16, j16);
    }
}
