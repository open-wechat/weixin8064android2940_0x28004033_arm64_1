package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import nt0.n8;

/* loaded from: classes10.dex */
public class w3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323462d;

    public w3(ContactLabelUI contactLabelUI) {
        this.f323462d = contactLabelUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<String> listI;
        ArrayList arrayListV1 = kz2.r.aa().v1();
        ContactLabelUI contactLabelUI = this.f323462d;
        contactLabelUI.D = arrayListV1;
        if (contactLabelUI.K) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = contactLabelUI.E.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!contactLabelUI.D.contains(str)) {
                    arrayList2.add(str);
                }
            }
            if (contactLabelUI.F) {
                v9 v9VarG0 = ((x9) n8.b().C()).G0(contactLabelUI.f134824w);
                if (v9VarG0 != null) {
                    contactLabelUI.f134825x = v9VarG0.field_contactLabels;
                    listI = ((kz2.b) lz2.a.a()).f(contactLabelUI.f134825x);
                } else {
                    listI = null;
                }
            } else {
                contactLabelUI.f134825x = ((com.tencent.mm.storage.o3) n8.b().r()).n(contactLabelUI.f134824w, true).K0();
                listI = ((kz2.b) lz2.a.a()).i(contactLabelUI.f134825x);
            }
            if (listI == null) {
                listI = new ArrayList();
            }
            ArrayList arrayList4 = contactLabelUI.f134826y;
            if (arrayList4 != null) {
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    String str2 = (String) it5.next();
                    if (!listI.contains(str2)) {
                        arrayList3.add(str2);
                    }
                }
                contactLabelUI.f134826y.clear();
                contactLabelUI.f134826y.addAll(listI);
            }
            Iterator<String> it6 = contactLabelUI.f134815n.getSelectTagList().iterator();
            while (it6.hasNext()) {
                String next = it6.next();
                if (!arrayList2.contains(next)) {
                    if (!arrayList.contains(next) && !arrayList3.contains(next)) {
                        arrayList.add(next);
                    }
                    if (contactLabelUI.A.contains(next)) {
                        hashSet.add(next);
                    }
                }
            }
            for (String str3 : listI) {
                if (!arrayList.contains(str3)) {
                    arrayList.add(str3);
                }
            }
            Iterator it7 = contactLabelUI.D.iterator();
            while (it7.hasNext()) {
                String str4 = (String) it7.next();
                if (!arrayList2.contains(str4) && contactLabelUI.f134827z.contains(str4)) {
                    hashSet2.add(str4);
                }
            }
            contactLabelUI.f134827z.clear();
            contactLabelUI.f134827z.addAll(hashSet2);
            contactLabelUI.A.clear();
            contactLabelUI.B.clear();
            contactLabelUI.A.addAll(hashSet);
            contactLabelUI.B.addAll(arrayList);
            contactLabelUI.E.clear();
            contactLabelUI.E.addAll(contactLabelUI.D);
        } else {
            contactLabelUI.B.addAll(contactLabelUI.f134826y);
            contactLabelUI.K = true;
        }
        MMLabelPanel mMLabelPanel = contactLabelUI.f134815n;
        ArrayList arrayList5 = contactLabelUI.B;
        mMLabelPanel.r(arrayList5, arrayList5);
        if (contactLabelUI.f134820s != null) {
            ArrayList arrayList6 = contactLabelUI.D;
            if (arrayList6 == null || arrayList6.size() <= 0) {
                contactLabelUI.f134820s.r(contactLabelUI.B, contactLabelUI.D);
                if (contactLabelUI.f134809J) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11346, 0, 0);
                    contactLabelUI.f134809J = false;
                }
            } else {
                if (contactLabelUI.F) {
                    contactLabelUI.f134820s.r(contactLabelUI.B, contactLabelUI.D);
                } else {
                    contactLabelUI.f134820s.r(contactLabelUI.B, contactLabelUI.D);
                }
                if (contactLabelUI.f134809J) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11346, 0, 1);
                    contactLabelUI.f134809J = false;
                }
            }
        }
        ArrayList arrayList7 = contactLabelUI.f134826y;
        contactLabelUI.getClass();
        if (arrayList7 != null && arrayList7.size() > 0) {
            com.tencent.mm.sdk.platformtools.x3.i(new t3(contactLabelUI), 50L);
        }
        contactLabelUI.U6(g4.Normal);
    }
}
