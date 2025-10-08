package jf2;

import ah0.v;
import cl2.d0;
import cl2.e0;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.x;
import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sf2.e3;
import sf2.j5;
import wq4.y21;
import wq4.y72;

/* loaded from: classes2.dex */
public final class b extends x {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberCardListContract$FinderMemberCardListLoader f279615d;

    public b(FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader) {
        this.f279615d = finderMemberCardListContract$FinderMemberCardListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        m2.j(getTAG(), "fetchInit initCount ", null);
        c cVar = new c(0, 0, "");
        List<j5> listI = d0.i(e0.f24667a, 30, null, 2, null);
        for (j5 j5Var : listI) {
            if (j5Var instanceof e3) {
                e3 e3Var = (e3) j5Var;
                if (e3Var.a()) {
                    this.f279615d.f114234e = true;
                }
                e3Var.f355329d.f414975h = null;
            }
        }
        cVar.setIncrementList(listI);
        return cVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader;
        c cVar = new c(i16, i17, str);
        if (fVar instanceof y21) {
            LinkedList linkedList = new LinkedList();
            y21 y21Var = (y21) fVar;
            LinkedList member_cards = y21Var.f414854d;
            kotlin.jvm.internal.o.f(member_cards, "member_cards");
            ArrayList arrayList = new ArrayList(ph5.d0.q(member_cards, 10));
            Iterator it = member_cards.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                finderMemberCardListContract$FinderMemberCardListLoader = this.f279615d;
                if (!zHasNext) {
                    break;
                }
                y72 y72Var = (y72) it.next();
                kotlin.jvm.internal.o.d(y72Var);
                e3 e3Var = new e3(y72Var);
                if (e3Var.a()) {
                    finderMemberCardListContract$FinderMemberCardListLoader.f114234e = true;
                }
                arrayList.add(e3Var);
            }
            linkedList.addAll(arrayList);
            cVar.setIncrementList(linkedList);
            if2.f fVar2 = iVar instanceof if2.f ? (if2.f) iVar : null;
            if (!(fVar2 != null && fVar2.f269762t == 2)) {
                v.J(null, new a(linkedList, this, finderMemberCardListContract$FinderMemberCardListLoader));
            }
            cVar.setLastBuffer(y21Var.f414855e);
            cVar.setHasMore(y21Var.f414856f == 1);
            kotlin.jvm.internal.o.e(iVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.member.cgi.FinderGetMemberCardListCgi");
            cVar.setPullType(((if2.f) iVar).f269762t);
        }
        return cVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader = this.f279615d;
        if2.f fVar = new if2.f(finderMemberCardListContract$FinderMemberCardListLoader.getContextObj(), finderMemberCardListContract$FinderMemberCardListLoader.getLastBuffer(), np2.c.f(finderMemberCardListContract$FinderMemberCardListLoader.getContextObj()), 0, 8, null);
        fVar.f269762t = 2;
        return fVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader = this.f279615d;
        if2.f fVar = new if2.f(finderMemberCardListContract$FinderMemberCardListLoader.getContextObj(), finderMemberCardListContract$FinderMemberCardListLoader.getLastBuffer(), np2.c.f(finderMemberCardListContract$FinderMemberCardListLoader.getContextObj()), 0, 8, null);
        fVar.f269762t = 0;
        return fVar;
    }
}
