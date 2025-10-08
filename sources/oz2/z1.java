package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f323490d;

    /* renamed from: e */
    public final /* synthetic */ ContactLabelManagerUI f323491e;

    public z1(ContactLabelManagerUI contactLabelManagerUI, boolean z16) {
        this.f323491e = contactLabelManagerUI;
        this.f323490d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayListM1 = kz2.r.aa().m1();
        ContactLabelManagerUI contactLabelManagerUI = this.f323491e;
        contactLabelManagerUI.C = arrayListM1;
        if (contactLabelManagerUI.C == null) {
            contactLabelManagerUI.C = new ArrayList();
        }
        if (contactLabelManagerUI.f134780y && contactLabelManagerUI.A) {
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < contactLabelManagerUI.C.size(); i16++) {
                com.tencent.mm.storage.h3 h3Var = (com.tencent.mm.storage.h3) contactLabelManagerUI.C.get(i16);
                int i17 = h3Var.field_labelID;
                ArrayList arrayListO2 = kz2.r.aa().o2(i17 + "");
                if (arrayListO2 == null || arrayListO2.size() <= 0) {
                    arrayList.add(h3Var);
                }
            }
            if (arrayList.size() > 0) {
                contactLabelManagerUI.C.removeAll(arrayList);
            }
        }
        contactLabelManagerUI.H.clear();
        ArrayList arrayList2 = contactLabelManagerUI.C;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "cpan[updateData] Empty", null);
            if (contactLabelManagerUI.I) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11346, 1, 0);
                contactLabelManagerUI.I = false;
            }
            ContactLabelManagerUI.N6(contactLabelManagerUI);
            com.tencent.mm.sdk.platformtools.x3.h(new x1(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "cpan[updateData] Normal", null);
        if (contactLabelManagerUI.I) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11346, 1, 1);
            contactLabelManagerUI.I = false;
        }
        ArrayList arrayList3 = contactLabelManagerUI.C;
        if (arrayList3 != null && arrayList3.size() > 0) {
            int size = contactLabelManagerUI.C.size();
            kz2.r.aa().G0();
            for (int i18 = 0; i18 < size; i18++) {
                int i19 = ((com.tencent.mm.storage.h3) contactLabelManagerUI.C.get(i18)).field_labelID;
                ArrayList arrayListO22 = kz2.r.aa().o2(i19 + "");
                if (arrayListO22 == null || arrayListO22.size() <= 0) {
                    contactLabelManagerUI.G.put(Integer.valueOf(i19), 0);
                } else {
                    contactLabelManagerUI.H.addAll(arrayListO22);
                    contactLabelManagerUI.G.put(Integer.valueOf(i19), Integer.valueOf(arrayListO22.size()));
                }
            }
        }
        if (!contactLabelManagerUI.f134780y && !contactLabelManagerUI.f134778w) {
            contactLabelManagerUI.C.add(0, contactLabelManagerUI.B.f368301s);
        }
        ContactLabelManagerUI.N6(contactLabelManagerUI);
        com.tencent.mm.sdk.platformtools.x3.h(new y1(this));
    }

    public String toString() {
        return super.toString() + "|updateData";
    }
}
