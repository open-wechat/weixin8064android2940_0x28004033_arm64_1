package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFanListUI f304818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FinderMemberFanListUI finderMemberFanListUI) {
        super(1);
        this.f304818d = finderMemberFanListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        LinkedList linkedList = (LinkedList) obj;
        FinderMemberFanListUI finderMemberFanListUI = this.f304818d;
        com.tencent.mm.protobuf.g gVar = finderMemberFanListUI.f114474x;
        if (gVar != null) {
            return gVar;
        }
        if (linkedList != null) {
            ArrayList arrayList = finderMemberFanListUI.f114472v;
            if (arrayList.isEmpty()) {
                arrayList.addAll(linkedList);
                g gVar2 = finderMemberFanListUI.f114471u;
                gVar2.getClass();
                ArrayList arrayList2 = gVar2.f304779e;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                gVar2.notifyDataSetChanged();
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        return f0Var;
    }
}
