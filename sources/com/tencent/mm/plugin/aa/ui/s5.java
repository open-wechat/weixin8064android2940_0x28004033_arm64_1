package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$SessionIdListParcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class s5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68585d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(LaunchAAUI launchAAUI) {
        super(false);
        this.f68585d = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LaunchAAUI launchAAUI = this.f68585d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "click launchButton\uff0cmode\uff1a%s\uff0csubmode\uff1a%s", Integer.valueOf(launchAAUI.f68322i), Integer.valueOf(launchAAUI.f68324m));
        if (!launchAAUI.Z6()) {
            launchAAUI.v7(launchAAUI.f68325n);
            return;
        }
        ArrayList arrayList = new ArrayList();
        NetSceneNewAAQueryPFInfo$SessionIdListParcel netSceneNewAAQueryPFInfo$SessionIdListParcel = launchAAUI.f68333r1.f68240i;
        if (netSceneNewAAQueryPFInfo$SessionIdListParcel == null) {
            launchAAUI.d7(arrayList);
            return;
        }
        int size = netSceneNewAAQueryPFInfo$SessionIdListParcel.f68244d.size() + launchAAUI.f68333r1.f68240i.f68245e.size();
        Map map = launchAAUI.R;
        boolean z16 = true;
        if (size == 1) {
            if (launchAAUI.f68333r1.f68240i.f68244d.size() == 1) {
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) launchAAUI.f68333r1.f68240i.f68244d.get(0), true);
                if (d3VarN == null || !d3VarN.u2()) {
                    launchAAUI.d7(arrayList);
                    return;
                } else {
                    launchAAUI.v7((String) launchAAUI.f68333r1.f68240i.f68244d.get(0));
                    return;
                }
            }
            if (launchAAUI.f68333r1.f68240i.f68245e.size() != 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "num == 1 ?????", null);
                return;
            }
            List listI = iz0.o.i((String) launchAAUI.f68333r1.f68240i.f68245e.get(0));
            int i16 = launchAAUI.f68322i;
            if (i16 == 2) {
                Iterator it = launchAAUI.H.iterator();
                while (it.hasNext()) {
                    if (!listI.contains((String) it.next())) {
                        z16 = false;
                        break;
                    }
                }
            } else if (i16 == 3) {
                Iterator it5 = ((HashMap) map).keySet().iterator();
                while (it5.hasNext()) {
                    if (!listI.contains((String) it5.next())) {
                        z16 = false;
                        break;
                    }
                }
            }
            boolean zF7 = LaunchAAUI.f7(listI);
            if (z16 && zF7) {
                launchAAUI.v7((String) launchAAUI.f68333r1.f68240i.f68245e.get(0));
                return;
            }
            if (zF7) {
                arrayList.add((String) launchAAUI.f68333r1.f68240i.f68245e.get(0));
            }
            launchAAUI.d7(arrayList);
            return;
        }
        if (size > 1) {
            arrayList.addAll(launchAAUI.f68333r1.f68240i.f68245e);
            arrayList.addAll(launchAAUI.f68333r1.f68240i.f68244d);
            launchAAUI.d7(arrayList);
            return;
        }
        if ((launchAAUI.f68322i == 2 ? launchAAUI.H.size() : ((HashMap) map).size()) == 1) {
            HashMap map2 = (HashMap) map;
            if (map2.size() == 1) {
                str = "";
                for (String str : map2.keySet()) {
                }
            } else {
                str = (String) launchAAUI.H.get(0);
            }
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            if (d3VarN2 != null && d3VarN2.u2()) {
                arrayList.add(str);
            }
            launchAAUI.d7(arrayList);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        int i17 = launchAAUI.f68322i;
        if (i17 == 2) {
            for (String str2 : launchAAUI.H) {
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarN3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
                if (d3VarN3 != null) {
                    sb6.append(d3VarN3.S0());
                    sb6.append(" ");
                }
            }
        } else if (i17 == 3) {
            for (String str3 : ((HashMap) map).keySet()) {
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarN4 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str3, true);
                if (d3VarN4 != null) {
                    sb6.append(d3VarN4.S0());
                    sb6.append(" ");
                }
            }
        }
        String string = sb6.toString();
        HashSet hashSet = new HashSet();
        ((q10.s) bv4.n0.c(q10.s.class)).getClass();
        fs2.t tVarA = fs2.t.a(string, new int[]{131075}, null, 5, hashSet, hs2.b.f264699d, new b3(launchAAUI, arrayList, string), new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()));
        tVarA.f233110b = 96;
        ((q10.s) bv4.n0.c(q10.s.class)).getClass();
        tVarA.f233120l = hs2.a.f264698d;
        fs2.c cVarOb = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVarA);
        launchAAUI.f68339u1 = true;
        Dialog dialog = launchAAUI.f68337t1;
        if (dialog == null) {
            launchAAUI.f68337t1 = tw4.e1.N(launchAAUI, null, 3, R.style.f49779i6, launchAAUI.getString(R.string.ggc), true, true, new c3(launchAAUI, cVarOb));
        } else {
            dialog.show();
        }
        com.tencent.mm.sdk.platformtools.x3.i(new d3(launchAAUI, cVarOb, arrayList), 3000L);
    }
}
