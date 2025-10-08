package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.az5;

/* loaded from: classes4.dex */
public class kt implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f159675d;

    public kt(SnsUIAction snsUIAction) {
        this.f159675d = snsUIAction;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$13");
        com.tencent.mm.plugin.sns.storage.z1 z1VarHc = com.tencent.mm.plugin.sns.model.l4.hc();
        String strE = SnsUIAction.e(this.f159675d);
        z1VarHc.getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsUserDateInfo", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        LinkedList<az5> linkedList = z1VarHc.R0(strE).E0().f398629d;
        SnsMethodCalculate.markEndTimeMs("getSnsUserDateInfo", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        pw3.p0 p0Var = new pw3.p0();
        boolean zL0 = com.tencent.mm.sdk.platformtools.x8.L0(linkedList);
        ArrayList arrayList = p0Var.f331541a;
        ArrayList arrayList2 = p0Var.f331542b;
        if (!zL0) {
            ArrayList arrayList3 = new ArrayList();
            HashMap map = new HashMap();
            String str = "";
            for (az5 az5Var : linkedList) {
                String strValueOf = String.valueOf(az5Var.f395190d);
                String strValueOf2 = String.valueOf(az5Var.f395191e);
                Long lValueOf = Long.valueOf(az5Var.f395192f);
                if (!com.tencent.mm.sdk.platformtools.x8.D0(str, strValueOf)) {
                    arrayList3 = new ArrayList();
                    map = new HashMap();
                    arrayList.add(strValueOf);
                    arrayList2.add(arrayList3);
                    ((HashMap) p0Var.f331543c).put(strValueOf, map);
                    str = strValueOf;
                }
                arrayList3.add(strValueOf2);
                map.put(strValueOf2, lValueOf);
            }
        }
        Collections.reverse(arrayList);
        Collections.reverse(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Collections.reverse((List) it.next());
        }
        com.tencent.mm.plugin.sns.model.l4.sd().post(new jt(this, p0Var));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$13");
    }
}
