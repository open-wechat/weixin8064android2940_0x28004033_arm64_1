package oz2;

import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.autogen.mmdata.rpt.ContactLabelEditStruct;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelEditUI f323366d;

    public m1(ContactLabelEditUI contactLabelEditUI) {
        this.f323366d = contactLabelEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.l3 l3VarAa = kz2.r.aa();
        ContactLabelEditUI contactLabelEditUI = this.f323366d;
        ArrayList arrayListO2 = l3VarAa.o2(contactLabelEditUI.f134746g);
        if (arrayListO2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Label.ContactLabelEditUI", "result is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashMap map = kz2.r.aa().f183599g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelStorage", "getNewLabelCache() called size:%s", Integer.valueOf(map.size()));
        if (map.containsKey(contactLabelEditUI.f134746g)) {
            HashMap map2 = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) zs4.b.c(arrayListO2, 100)).iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                lt4.i0 i0Var = gl.b2.G1;
                lt4.a aVar = gl.b2.I1;
                lt4.d0 d0VarG = i0Var.g(ph5.c0.i(aVar, gl.b2.Q1));
                d0VarG.f300465d = aVar.l(list);
                Iterator it5 = ((ArrayList) d0VarG.a().k(rg0.j1.u().f345459f, com.tencent.mm.storage.d3.class)).iterator();
                while (it5.hasNext()) {
                    com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) it5.next();
                    String strH1 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    map2.put(strH1, d3Var);
                }
                Iterator it6 = list.iterator();
                while (it6.hasNext()) {
                    com.tencent.mm.storage.d3 d3Var2 = (com.tencent.mm.storage.d3) map2.get((String) it6.next());
                    if (d3Var2 != null) {
                        arrayList2.add(d3Var2);
                    }
                }
            }
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                com.tencent.mm.storage.d3 d3Var3 = (com.tencent.mm.storage.d3) it7.next();
                if (!x8.K0(d3Var3.K0()) && d3Var3.K0().contains(contactLabelEditUI.f134746g)) {
                    arrayList.add(d3Var3.h1());
                }
            }
        } else {
            arrayList.addAll(arrayListO2);
        }
        ContactLabelEditStruct contactLabelEditStruct = contactLabelEditUI.F;
        contactLabelEditStruct.f53009g = contactLabelEditStruct.b("CurrentLabelUinList", x8.c1(arrayList, ";"), true);
        contactLabelEditUI.f134759w = arrayList;
        ArrayList arrayList3 = contactLabelEditUI.f134760x;
        if (arrayList3 == null) {
            contactLabelEditUI.f134760x = new ArrayList();
        } else {
            arrayList3.clear();
        }
        contactLabelEditUI.f134760x.addAll(arrayList);
        q3 q3Var = contactLabelEditUI.G;
        if (q3Var != null) {
            q3Var.sendEmptyMessage(TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE);
        }
    }

    public String toString() {
        return super.toString() + "|initView";
    }
}
