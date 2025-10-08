package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class rk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f103074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(zk zkVar) {
        super(1);
        this.f103074d = zkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        zk zkVar = this.f103074d;
        zkVar.j(false);
        zk.a(zkVar, false);
        View viewD = zkVar.d();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract$requestRefresh$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewD, "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract$requestRefresh$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMActivity activity = zkVar.f105435d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        kotlin.jvm.internal.o.d(pgVar);
        boolean z16 = true;
        pgVar.K3(true, false);
        pgVar.G3();
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.P5).getValue()).p()).intValue();
        if (iIntValue != 1 && iIntValue != 2) {
            z16 = false;
        }
        if (z16) {
            View view = (View) ((oh5.n) zkVar.g().f100715h).getValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract$requestRefresh$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract$requestRefresh$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
