package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.xm3;

/* loaded from: classes10.dex */
public class u implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f147413d;

    public u(v vVar) {
        this.f147413d = vVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        x xVar = this.f147413d.f147421m;
        if (xVar == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        l lVar = (l) xVar;
        lVar.getClass();
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "mHistroyRecordRv longclick!", null);
        xm3 xm3Var = (xm3) view.getTag();
        MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI = lVar.f147379a;
        o55.r rVar = new o55.r(mobileRemitHistoryRecodUI, view);
        j jVar = new j(lVar);
        k kVar = new k(lVar, xm3Var);
        int[] iArr = mobileRemitHistoryRecodUI.f147264q;
        rVar.h(view, jVar, kVar, iArr[0], iArr[1]);
        ie0.a.i(true, this, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
