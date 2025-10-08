package jf2;

import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class i implements gj2.a {

    /* renamed from: d, reason: collision with root package name */
    public final FinderMemberCardListContract$FinderMemberCardListLoader f279627d;

    /* renamed from: e, reason: collision with root package name */
    public p f279628e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerAdapter f279629f;

    public i(FinderMemberCardListContract$FinderMemberCardListLoader loader) {
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f279627d = loader;
    }

    public final WxRecyclerAdapter c() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f279629f;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public final p e() {
        p pVar = this.f279628e;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // gj2.a
    public void onDetach() {
        this.f279627d.unregister(e().f279648h);
    }
}
