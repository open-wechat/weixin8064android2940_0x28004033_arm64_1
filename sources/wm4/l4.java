package wm4;

import com.tencent.mm.autogen.mmdata.rpt.WeVisionModelResStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.cv6;

/* loaded from: classes6.dex */
public final class l4 {

    /* renamed from: a */
    public static final l4 f393854a = new l4();

    public final WeVisionModelResStruct a() {
        WeVisionModelResStruct weVisionModelResStruct = new WeVisionModelResStruct();
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        weVisionModelResStruct.f60019d = qa5.i.f334114a;
        weVisionModelResStruct.f60024i = ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).fa();
        return weVisionModelResStruct;
    }

    public final void b(int i16, int i17, int i18) {
        WeVisionModelResStruct weVisionModelResStructA = a();
        weVisionModelResStructA.f60022g = i16;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i17);
        sb6.append('.');
        sb6.append(i18);
        weVisionModelResStructA.f60020e = weVisionModelResStructA.b("ModelList", sb6.toString(), true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisionModelReporter", "reportAction: " + weVisionModelResStructA.n(), null);
        weVisionModelResStructA.k();
    }

    public final void c() {
        boolean z16;
        WeVisionModelResStruct weVisionModelResStructA = a();
        weVisionModelResStructA.f60022g = 1;
        LinkedList NewConfigList = p3.f393890c.f395944d;
        kotlin.jvm.internal.o.f(NewConfigList, "NewConfigList");
        weVisionModelResStructA.f60020e = weVisionModelResStructA.b("ModelList", ph5.n0.e0(NewConfigList, ";", null, null, 0, null, j3.f393803d, 30, null), true);
        LinkedList linkedList = p3.f393892e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            int iIntValue = ((Number) obj).intValue();
            LinkedList NewConfigList2 = p3.f393890c.f395944d;
            kotlin.jvm.internal.o.f(NewConfigList2, "NewConfigList");
            if (NewConfigList2.isEmpty()) {
                z16 = true;
            } else {
                Iterator it = NewConfigList2.iterator();
                while (it.hasNext()) {
                    z16 = false;
                    if (((cv6) it.next()).f396829d == iIntValue) {
                        break;
                    }
                }
                z16 = true;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        weVisionModelResStructA.f60021f = weVisionModelResStructA.b("InvalidModelList", ph5.n0.e0(ph5.n0.O(arrayList), ";", null, null, 0, null, e3.f393750d, 30, null), true);
        LinkedList NewConfigList3 = p3.f393891d.f395944d;
        kotlin.jvm.internal.o.f(NewConfigList3, "NewConfigList");
        weVisionModelResStructA.f60023h = weVisionModelResStructA.b("CgiModelList", ph5.n0.e0(NewConfigList3, ";", null, null, 0, null, d3.f393735d, 30, null), true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisionModelReporter", "reportModelInfo: " + weVisionModelResStructA.n(), null);
        weVisionModelResStructA.k();
    }
}
