package com.tencent.mm.ui.contact;

import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.ui.ic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class r9 extends ns4.d {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f194212l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194213m;

    public r9(SelectContactUI selectContactUI, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f194213m = selectContactUI;
        this.f194212l = aVar;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        String string;
        ns4.d dVar = (ns4.d) bVar;
        SelectContactUI selectContactUI = this.f194213m;
        selectContactUI.H1 = false;
        if (ic.a(selectContactUI, i16, i17, str, 4)) {
            return;
        }
        boolean z16 = true;
        String string2 = "";
        com.tencent.mm.roomsdk.model.factory.a aVar = this.f194212l;
        if (i16 == 0 && i17 == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(this.f314064i)) {
            if (aVar.f181768a) {
                nt0.q1.c(this.f314064i, dVar.f314056a, selectContactUI.getString(R.string.b06), false, "");
            }
            List list = dVar.f314060e;
            if (list != null && list.size() > 0) {
                LinkedList linkedList = new LinkedList();
                for (int i18 = 0; i18 < list.size(); i18++) {
                    linkedList.add((String) list.get(i18));
                }
                String str2 = "weixin://findfriend/verifycontact/" + this.f314064i + "/";
                if (aVar.f181768a) {
                    nt0.q1.c(this.f314064i, linkedList, selectContactUI.getString(R.string.b07), true, str2);
                }
            }
            selectContactUI.y7(com.tencent.mm.sdk.platformtools.x8.P1(new String[]{this.f314064i}), false);
            return;
        }
        boolean z17 = aVar.f181768a;
        String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b08);
        if (!z17) {
            if (dVar != null && !com.tencent.mm.sdk.platformtools.x8.K0(dVar.f314065j)) {
                tw4.e1.r(selectContactUI, dVar.f314065j, "");
                return;
            } else if (!z17 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                tw4.e1.r(selectContactUI, str, "");
                return;
            }
        }
        if (i17 == -23) {
            String string4 = selectContactUI.getString(R.string.i5f);
            string2 = selectContactUI.getString(R.string.i5e);
            string = string4;
        } else {
            string = "";
        }
        List list2 = dVar.f314060e;
        List list3 = dVar.f314058c;
        if (list2 != null && list2.size() > 0 && (list2.size() == dVar.f314063h || (list3 != null && list3.size() > 0 && dVar.f314063h == list2.size() + list3.size()))) {
            LinkedList linkedList2 = new LinkedList();
            for (int i19 = 0; i19 < list2.size(); i19++) {
                linkedList2.add((String) list2.get(i19));
            }
            nh5.a.g(null, linkedList2.size() > 0);
            String string5 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b08);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(linkedList2);
            arrayList.addAll(list3);
            tw4.e1.B(selectContactUI, selectContactUI.getString(R.string.fcr, com.tencent.mm.sdk.platformtools.x8.c1(selectContactUI.G7(arrayList), string5)), selectContactUI.getString(R.string.f48215gb0), selectContactUI.getString(R.string.fcq), selectContactUI.getString(R.string.fcp), true, new v9(selectContactUI, linkedList2), null);
            return;
        }
        List list4 = dVar.f314058c;
        if (list4 != null && list4.size() > 0 && dVar.f314063h == list4.size()) {
            string = selectContactUI.getString(R.string.f48215gb0);
            string2 = string2 + selectContactUI.getString(R.string.fcg, com.tencent.mm.sdk.platformtools.x8.c1(selectContactUI.G7(list4), string3));
        }
        List list5 = dVar.f314057b;
        if (list5 != null && list5.size() > 0) {
            Iterator it = list5.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (com.tencent.mm.storage.d3.d4((String) it.next())) {
                        string = selectContactUI.getString(R.string.f48215gb0);
                        string2 = selectContactUI.getString(R.string.f48216gb1);
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (!z16) {
                string = selectContactUI.getString(R.string.f48215gb0);
                string2 = string2 + selectContactUI.getString(R.string.fcj, com.tencent.mm.sdk.platformtools.x8.c1(selectContactUI.G7(list5), string3));
            }
        }
        if (string == null || string.length() <= 0) {
            Toast.makeText(selectContactUI, selectContactUI.getString(R.string.f47981fc1, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        } else {
            tw4.e1.r(selectContactUI, string2, string);
        }
    }
}
