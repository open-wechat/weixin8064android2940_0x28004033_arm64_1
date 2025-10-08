package y62;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jr4;
import wq4.v12;

/* loaded from: classes3.dex */
public final class qx implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ sx f431579d;

    public qx(sx sxVar) {
        this.f431579d = sxVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ArrayList arrayList;
        v12 v12Var = (v12) obj;
        sx sxVar = this.f431579d;
        if (v12Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(sxVar.f431738m, "get vipInfo = null", null);
            return;
        }
        if (v12Var.getInteger(2) != 0) {
            LinkedList list = v12Var.getList(0);
            if (!(list == null || list.isEmpty())) {
                String str = sxVar.f431738m;
                StringBuilder sb6 = new StringBuilder("on new vip info ");
                LinkedList list2 = v12Var.getList(0);
                if (list2 != null) {
                    arrayList = new ArrayList(ph5.d0.q(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((jr4) it.next()).getString(0));
                    }
                } else {
                    arrayList = null;
                }
                sb6.append(arrayList);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                LinkedList list3 = v12Var.getList(0);
                kotlin.jvm.internal.o.f(list3, "getPag_animation_info(...)");
                sxVar.f431739n = list3;
                View viewFindViewById = sxVar.findViewById(R.id.by4);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new rx(sxVar));
                }
                sx sxVar2 = this.f431579d;
                ld2.u.p(sxVar2, null, null, new px(sxVar2, null), 3, null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(sxVar.f431738m, "get hide flag or empty animationList, hide bubble", null);
        FrameBubbleContentLayout frameBubbleContentLayoutR3 = sxVar.R3();
        if (frameBubbleContentLayoutR3 != null) {
            frameBubbleContentLayoutR3.c();
        }
    }
}
