package jf2;

import cl2.e0;
import cl2.n0;
import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import sf2.e3;
import sf2.j5;

/* loaded from: classes2.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f279612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f279613e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMemberCardListContract$FinderMemberCardListLoader f279614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(LinkedList linkedList, b bVar, FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader) {
        super(0);
        this.f279612d = linkedList;
        this.f279613e = bVar;
        this.f279614f = finderMemberCardListContract$FinderMemberCardListLoader;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.f279612d;
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            j5 j5Var = (j5) it.next();
            kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderMemberCardData");
            linkedList.add(new n0(73729, (e3) j5Var));
        }
        m2.j(this.f279613e.getTAG(), "[saveData] infoList.size=" + linkedList2.size() + ", firstPage.size=" + linkedList.size(), null);
        if (linkedList.size() > 0) {
            e0.f24667a.a(30, np2.c.f(this.f279614f.getContextObj()), linkedList);
        }
        return f0.f319900a;
    }
}
