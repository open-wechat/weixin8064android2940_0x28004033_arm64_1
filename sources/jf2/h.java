package jf2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import oh5.f0;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i f279626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f279626d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse resp = (IResponse) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        resp.getHasMore();
        i iVar = this.f279626d;
        iVar.getClass();
        if (!resp.getHasMore()) {
            iVar.e().f279644d.setEnableRefresh(false);
            iVar.e().f279644d.setEnableLoadMore(false);
        }
        iVar.e().a(false);
        if (iVar.c().v() == 0 && iVar.f279627d.getDataListJustForAdapter().size() == 0 && resp.getPullType() != 1000) {
            p pVarE = iVar.e();
            pVarE.a(false);
            pVarE.f279647g.setVisibility(0);
        } else {
            p pVarE2 = iVar.e();
            pVarE2.a(false);
            pVarE2.f279647g.setVisibility(8);
        }
        iVar.c().notifyDataSetChanged();
        return f0.f319900a;
    }
}
