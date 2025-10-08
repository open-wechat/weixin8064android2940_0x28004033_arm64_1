package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class rc implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ zc f117283d;

    public rc(zc zcVar) {
        this.f117283d = zcVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        rc rcVar;
        Integer numValueOf;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("Post Template [SHOW NEW] red=");
        sb6.append(j9Var != null && j9Var.f99557a);
        View view = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostUIC", sb6.toString(), null);
        kr2 kr2Var = j9Var.f99558b;
        if (kr2Var != null) {
            numValueOf = Integer.valueOf(kr2Var.f403372d);
            rcVar = this;
        } else {
            rcVar = this;
            numValueOf = null;
        }
        zc zcVar = rcVar.f117283d;
        if (numValueOf != null && numValueOf.intValue() == 6) {
            view = zcVar.f117563o;
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            view = zcVar.f117564p;
        }
        if ((j9Var.f99557a) && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true)) {
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view2 = view;
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$postRedDotsObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$postRedDotsObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("ProfilePublish");
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("ProfilePublish");
            if (kr2VarG0 == null || raVarI0 == null) {
                return;
            }
            fk2.q2.f230565a.e("3", raVarI0, kr2VarG0, 1, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
            return;
        }
        View view3 = zcVar.f117564p;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$postRedDotsObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$postRedDotsObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view4 = zcVar.f117563o;
        if (view4 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$postRedDotsObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfilePostUIC$postRedDotsObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
