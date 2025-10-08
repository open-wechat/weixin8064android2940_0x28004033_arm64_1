package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import java.util.LinkedList;
import wq4.rn0;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f304782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMemberFanListUI f304783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(com.tencent.mm.modelbase.f fVar, FinderMemberFanListUI finderMemberFanListUI) {
        super(1);
        this.f304782d = fVar;
        this.f304783e = finderMemberFanListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedList = ((rn0) this.f304782d.f66523d).f409177d;
        if (linkedList == null) {
            return null;
        }
        FinderMemberFanListUI finderMemberFanListUI = this.f304783e;
        finderMemberFanListUI.f114468r.a();
        finderMemberFanListUI.f114468r.c(linkedList);
        return oh5.f0.f319900a;
    }
}
