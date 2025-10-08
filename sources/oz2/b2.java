package oz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b2 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f323274d;

    /* renamed from: e */
    public final /* synthetic */ ContactLabelManagerUI f323275e;

    public b2(ContactLabelManagerUI contactLabelManagerUI, ArrayList arrayList) {
        this.f323275e = contactLabelManagerUI;
        this.f323274d = arrayList;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 != 0) {
            return;
        }
        kz2.l lVar = kz2.l.f294663a;
        ContactLabelManagerUI contactLabelManagerUI = this.f323275e;
        int i17 = 0;
        kz2.l.a(lVar, contactLabelManagerUI.getIntent().getIntExtra("key_label_click_source", 0), 12, 0, 0, 0, 28, null);
        ArrayList arrayList = this.f323274d;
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
                ContactLabelManagerUI.P6(contactLabelManagerUI, arrayList2, arrayList);
                contactLabelManagerUI.Q = 1;
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        tz2.v vVar = contactLabelManagerUI.B;
        if (vVar != null && vVar.f368291f.size() > 0) {
            while (i17 < contactLabelManagerUI.B.f368291f.size()) {
                com.tencent.mm.storage.h3 h3VarG1 = kz2.r.aa().G1((String) contactLabelManagerUI.B.f368291f.get(i17));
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
            ContactLabelManagerUI.P6(contactLabelManagerUI, arrayList4, arrayList3);
        }
        contactLabelManagerUI.Q = 2;
    }
}
