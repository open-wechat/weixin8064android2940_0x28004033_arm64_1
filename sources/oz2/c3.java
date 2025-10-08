package oz2;

import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f323285d;

    /* renamed from: e */
    public final /* synthetic */ ContactLabelSelectUI f323286e;

    public c3(ContactLabelSelectUI contactLabelSelectUI, boolean z16) {
        this.f323286e = contactLabelSelectUI;
        this.f323285d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map;
        ArrayList arrayListM1 = kz2.r.aa().m1();
        ContactLabelSelectUI contactLabelSelectUI = this.f323286e;
        contactLabelSelectUI.D = arrayListM1;
        if (arrayListM1 == null) {
            contactLabelSelectUI.D = new ArrayList();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "updateData allContactLabel size:%d", Integer.valueOf(contactLabelSelectUI.D.size()));
        boolean z16 = contactLabelSelectUI.f134807y;
        int i16 = 0;
        if (z16 && contactLabelSelectUI.B) {
            ArrayList arrayList = new ArrayList();
            for (int i17 = 0; i17 < contactLabelSelectUI.D.size(); i17++) {
                com.tencent.mm.storage.h3 h3Var = (com.tencent.mm.storage.h3) contactLabelSelectUI.D.get(i17);
                int i18 = h3Var.field_labelID;
                ArrayList arrayListO2 = kz2.r.aa().o2(i18 + "");
                if (arrayListO2 == null || arrayListO2.size() <= 0) {
                    arrayList.add(h3Var);
                }
            }
            if (arrayList.size() > 0) {
                contactLabelSelectUI.D.removeAll(arrayList);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "updateData: filterContactLabel size:%d", Integer.valueOf(arrayList.size()));
        }
        HashSet hashSet = contactLabelSelectUI.f134790J;
        hashSet.clear();
        ArrayList arrayList2 = contactLabelSelectUI.D;
        if (arrayList2 != null && arrayList2.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "cpan[updateData] Normal", null);
            if (contactLabelSelectUI.L) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11346, 1, 1);
                contactLabelSelectUI.L = false;
            }
            ArrayList arrayList3 = contactLabelSelectUI.D;
            if (arrayList3 != null && arrayList3.size() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "updateData run: mAllContactLabel size:%d", Integer.valueOf(contactLabelSelectUI.D.size()));
                int size = contactLabelSelectUI.D.size();
                kz2.r.aa().G0();
                HashMap map2 = contactLabelSelectUI.H;
                map2.clear();
                HashMap map3 = contactLabelSelectUI.I;
                map3.clear();
                int i19 = 0;
                while (true) {
                    map = contactLabelSelectUI.G;
                    if (i19 >= size) {
                        break;
                    }
                    com.tencent.mm.storage.h3 h3Var2 = (com.tencent.mm.storage.h3) contactLabelSelectUI.D.get(i19);
                    int i26 = h3Var2.field_labelID;
                    String str = h3Var2.field_labelName;
                    String str2 = i26 + "";
                    if (x8.K0(str2) || x8.K0(str)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Label.ContactLabelSelectUI", "updateData label error, id:%s, name:%s", str2, str);
                    } else {
                        map2.put(str2, str);
                        map3.put(str, str2);
                    }
                    ArrayList arrayListO22 = kz2.r.aa().o2(i26 + "");
                    if (arrayListO22 == null || arrayListO22.size() <= 0) {
                        map.put(Integer.valueOf(i26), 0);
                    } else {
                        hashSet.addAll(arrayListO22);
                        map.put(Integer.valueOf(i26), Integer.valueOf(arrayListO22.size()));
                    }
                    i19++;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "updateData run finish, size of LabelCountMap:%d, LabelIdNameMap:%d, LabelNameIdMap:%d", Integer.valueOf(map.size()), Integer.valueOf(map2.size()), Integer.valueOf(map3.size()));
            }
            com.tencent.mm.sdk.platformtools.x3.h(new b3(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "cpan[updateData] Empty", null);
        if (contactLabelSelectUI.L) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11346, 1, 0);
            contactLabelSelectUI.L = false;
        }
        if (!z16) {
            ArrayList arrayList4 = new ArrayList();
            if (hashSet != null && hashSet.size() > 0) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    arrayList4.add((String) it.next());
                }
            }
            String strS = nt0.w1.s();
            if (!arrayList4.contains("filehelper")) {
                arrayList4.add("filehelper");
            }
            if (!arrayList4.contains(strS)) {
                arrayList4.add(strS);
            }
            rg0.j1.i();
            Cursor cursorU = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().U(null, "", "@all.contact.without.chatroom.without.openim.without.openimfavour", "", arrayList4);
            HashMap map4 = new HashMap();
            if (cursorU.getCount() != 0) {
                ArrayList arrayList5 = new ArrayList();
                while (cursorU.moveToPosition(i16)) {
                    i16++;
                    com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                    d3Var.convertFrom(cursorU);
                    arrayList5.add(d3Var.h1());
                    if (arrayList5.size() > 10) {
                        break;
                    }
                }
                if (arrayList5.size() > 0) {
                    map4.put(Integer.valueOf(cursorU.getCount()), arrayList5);
                }
                cursorU.close();
            }
            if (map4.size() > 0) {
                tz2.p pVar = new tz2.p();
                pVar.field_labelName = contactLabelSelectUI.getResources().getString(R.string.g9c);
                pVar.field_labelID = -1000000;
                pVar.field_isTemporary = true;
                Iterator it5 = map4.keySet().iterator();
                if (it5.hasNext()) {
                    Integer num = (Integer) it5.next();
                    pVar.G = num.intValue();
                    pVar.F = (List) map4.get(num);
                }
                contactLabelSelectUI.C.f368294i = pVar;
            } else {
                contactLabelSelectUI.C.f368294i = null;
            }
        }
        com.tencent.mm.sdk.platformtools.x3.h(new a3(this));
    }

    public String toString() {
        return super.toString() + "|updateData";
    }
}
