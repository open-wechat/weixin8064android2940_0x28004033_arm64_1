package uk2;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.wm1;

/* loaded from: classes3.dex */
public final class u1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ boolean f373860a;

    /* renamed from: b */
    public final /* synthetic */ v1 f373861b;

    public u1(boolean z16, v1 v1Var) {
        this.f373860a = z16;
        this.f373861b = v1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        WxRefreshLayout wxRefreshLayout;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = fVar != null && fVar.f66520a == 0;
        boolean z17 = this.f373860a;
        v1 v1Var = this.f373861b;
        if (!z16 || fVar.f66521b != 0) {
            if (!z17 && (wxRefreshLayout = v1Var.f373870d) != null) {
                wxRefreshLayout.f(false);
            }
            String str = v1Var.f373868b;
            StringBuilder sb6 = new StringBuilder("get pairingTab failed, errType = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb6.append(", errCode = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
            return oh5.f0.f319900a;
        }
        wm1 wm1Var = (wm1) i62.k0.f267332v.a(fVar, new wm1());
        if (wm1Var == null) {
            return null;
        }
        v1Var.f373871e = wm1Var.getBoolean(0);
        v1Var.f373872f = wm1Var.getString(1);
        vk2.p1 p1Var = v1Var.f373873g;
        if (z17) {
            LinkedList list = wm1Var.getList(2);
            kotlin.jvm.internal.o.f(list, "getPairings(...)");
            p1Var.getClass();
            ArrayList arrayList = (ArrayList) p1Var.f383868h;
            arrayList.clear();
            arrayList.addAll(list);
            p1Var.notifyDataSetChanged();
        } else {
            LinkedList list2 = wm1Var.getList(2);
            kotlin.jvm.internal.o.f(list2, "getPairings(...)");
            p1Var.getClass();
            ArrayList arrayList2 = (ArrayList) p1Var.f383868h;
            int size = arrayList2.size();
            arrayList2.addAll(list2);
            p1Var.notifyItemRangeInserted(size, list2.size());
        }
        boolean z18 = v1Var.f373871e;
        WxRefreshLayout wxRefreshLayout2 = v1Var.f373870d;
        if (z18) {
            if (wxRefreshLayout2 == null) {
                return null;
            }
            wxRefreshLayout2.f(true);
        } else {
            if (wxRefreshLayout2 == null) {
                return null;
            }
            wxRefreshLayout2.h();
        }
        return wxRefreshLayout2;
    }
}
