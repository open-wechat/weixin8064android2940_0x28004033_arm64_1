package oz2;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class r1 implements tz2.u {

    /* renamed from: a */
    public final /* synthetic */ ContactLabelManagerUI f323418a;

    public r1(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323418a = contactLabelManagerUI;
    }

    @Override // tz2.u
    public void T(View view, int i16) throws Resources.NotFoundException {
        ContactLabelManagerUI contactLabelManagerUI = this.f323418a;
        if (contactLabelManagerUI.f134780y || contactLabelManagerUI.f134778w) {
            return;
        }
        com.tencent.mm.storage.h3 h3VarV = contactLabelManagerUI.B.v(i16);
        if (h3VarV == null || !h3VarV.field_isTemporary || h3VarV.field_labelID != -1000000) {
            ContactLabelManagerUI contactLabelManagerUI2 = this.f323418a;
            contactLabelManagerUI2.K.g(view, i16, -1L, contactLabelManagerUI2, contactLabelManagerUI2, contactLabelManagerUI2.M, contactLabelManagerUI2.N);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "onItemLongClick, is no lebal title item, position = " + i16, null);
        }
    }

    @Override // tz2.u
    public void a(Intent intent) throws ClassNotFoundException {
        ContactLabelManagerUI contactLabelManagerUI = this.f323418a;
        contactLabelManagerUI.P = false;
        contactLabelManagerUI.startActivityForResult(intent, TXLiteAVCode.WARNING_VIRTUAL_BACKGROUND_DEVICE_UNSURPORTED);
    }

    @Override // tz2.u
    public void b(w4 w4Var, int i16) throws Resources.NotFoundException {
        com.tencent.mm.storage.h3 h3VarV;
        ContactLabelManagerUI contactLabelManagerUI = this.f323418a;
        if (contactLabelManagerUI.B.getItemViewType(i16) == 2) {
            contactLabelManagerUI.getClass();
            rg0.j1.e().j(new w1(contactLabelManagerUI));
            return;
        }
        tz2.v vVar = contactLabelManagerUI.B;
        if (vVar == null || i16 < 0 || (h3VarV = vVar.v(i16)) == null) {
            return;
        }
        if (contactLabelManagerUI.f134778w) {
            ContactLabelManagerUI.M6(contactLabelManagerUI, w4Var.f323465f, h3VarV);
            return;
        }
        if (contactLabelManagerUI.f134780y) {
            if (contactLabelManagerUI.A) {
                ContactLabelManagerUI.M6(contactLabelManagerUI, w4Var.f323465f, h3VarV);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("label_id", h3VarV.field_labelID);
            contactLabelManagerUI.setResult(-1, intent);
            contactLabelManagerUI.finish();
            return;
        }
        String str = h3VarV.field_labelID + "";
        String str2 = h3VarV.field_labelName;
        contactLabelManagerUI.getClass();
        j5 j5Var = j5.f323348a;
        if (j5Var.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "startLabelEditUIV2() called with: labelID = [" + str + "], mLabelName = [" + str2 + "]", null);
            j5Var.d(contactLabelManagerUI, str, str2);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("label_id", str);
        intent2.putExtra("label_name", str2);
        intent2.putExtra("label_source", "label_source_Address");
        intent2.putExtra("last_page_source_type", 1);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "startActivity ContactEditLabel ", null);
            intent2.setClass(contactLabelManagerUI, ContactEditLabel.class);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "startActivity ContactLabelEditUI ", null);
            intent2.setClass(contactLabelManagerUI, ContactLabelEditUI.class);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(contactLabelManagerUI, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "startLabelEditUI", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contactLabelManagerUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contactLabelManagerUI, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI", "startLabelEditUI", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        kz2.n.a(contactLabelManagerUI.getIntent().getIntExtra("key_label_click_source", 0), 2L, 0L, 0L, 0L);
        if (x8.K0(str)) {
            ArrayList arrayList2 = contactLabelManagerUI.C;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11347, 1, 0);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11347, 1, 1);
            }
        }
    }
}
