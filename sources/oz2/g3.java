package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class g3 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f323315d;

    /* renamed from: e */
    public final /* synthetic */ ContactLabelSelectUI f323316e;

    public g3(ContactLabelSelectUI contactLabelSelectUI, ArrayList arrayList) {
        this.f323316e = contactLabelSelectUI;
        this.f323315d = arrayList;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 != 0) {
            return;
        }
        int i17 = 0;
        ArrayList arrayList = this.f323315d;
        ContactLabelSelectUI contactLabelSelectUI = this.f323316e;
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = new ArrayList();
                while (i17 < arrayList.size()) {
                    com.tencent.mm.storage.h3 h3Var = (com.tencent.mm.storage.h3) arrayList.get(i17);
                    if (h3Var != null) {
                        if (!arrayList2.contains(h3Var.field_labelID + "")) {
                            arrayList2.add(h3Var.field_labelID + "");
                        }
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16097, 2, 2, 2);
                    }
                    i17++;
                }
                ContactLabelSelectUI.O6(contactLabelSelectUI, arrayList2, arrayList);
                contactLabelSelectUI.S = 1;
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        tz2.v vVar = contactLabelSelectUI.C;
        if (vVar != null && vVar.f368291f.size() > 0) {
            while (i17 < contactLabelSelectUI.C.f368291f.size()) {
                com.tencent.mm.storage.h3 h3VarG1 = kz2.r.aa().G1((String) contactLabelSelectUI.C.f368291f.get(i17));
                if (h3VarG1 != null) {
                    if (!arrayList4.contains(h3VarG1.field_labelID + "")) {
                        arrayList4.add(h3VarG1.field_labelID + "");
                        arrayList3.add(h3VarG1);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16097, 2, 2, 2);
                }
                i17++;
            }
        }
        if (arrayList4.size() > 0) {
            ContactLabelSelectUI.O6(contactLabelSelectUI, arrayList4, arrayList3);
        }
        contactLabelSelectUI.S = 2;
    }
}
