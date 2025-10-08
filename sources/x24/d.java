package x24;

import bv4.n0;
import ph5.c1;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f419534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar) {
        super(0);
        this.f419534d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        i iVar = this.f419534d;
        ((kq1.a) vVar).lc("view_clk", c1.j(new oh5.l("key_report_session_id", iVar.B3()), new oh5.l("view_id", "friends_add_button")), 33926);
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.Wc(iVar.getActivity());
        kq1.a aVar2 = (kq1.a) aVar.Ld(iVar.getActivity(), qq1.c.AddFriendsPage);
        aVar2.Rd(iVar.getActivity(), "AddFriendsPage");
        aVar2.Wd(iVar.getActivity(), "add_friends_sessionid", iVar.B3());
        aVar2.Ed(iVar.getActivity(), "page_in", "", "");
        aVar2.ae(iVar.getActivity(), 4, 33926);
        return oh5.f0.f319900a;
    }
}
