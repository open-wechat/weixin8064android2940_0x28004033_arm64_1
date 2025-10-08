package oz2;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class t2 implements tz2.u {

    /* renamed from: a */
    public final /* synthetic */ ContactLabelSelectUI f323441a;

    public t2(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323441a = contactLabelSelectUI;
    }

    @Override // tz2.u
    public void T(View view, int i16) throws Resources.NotFoundException {
        ContactLabelSelectUI contactLabelSelectUI = this.f323441a;
        if (contactLabelSelectUI.f134807y) {
            return;
        }
        contactLabelSelectUI.getClass();
        com.tencent.mm.storage.h3 h3VarV = contactLabelSelectUI.C.v(i16);
        if (h3VarV == null || !h3VarV.field_isTemporary || h3VarV.field_labelID != -1000000) {
            ContactLabelSelectUI contactLabelSelectUI2 = this.f323441a;
            contactLabelSelectUI2.N.g(view, i16, -1L, contactLabelSelectUI2, contactLabelSelectUI2, contactLabelSelectUI2.P, contactLabelSelectUI2.Q);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "onItemLongClick, is no lebal title item, position = " + i16, null);
        }
    }

    @Override // tz2.u
    public void a(Intent intent) throws ClassNotFoundException {
        ContactLabelSelectUI contactLabelSelectUI = this.f323441a;
        contactLabelSelectUI.R = false;
        contactLabelSelectUI.startActivityForResult(intent, TXLiteAVCode.WARNING_VIRTUAL_BACKGROUND_DEVICE_UNSURPORTED);
    }

    @Override // tz2.u
    public void b(w4 w4Var, int i16) throws Resources.NotFoundException, NumberFormatException {
        Integer num;
        CheckBox checkBox = w4Var.f323466g;
        if (checkBox != null) {
            checkBox.setChecked(!checkBox.isChecked());
            CheckBox checkBox2 = w4Var.f323466g;
            boolean zIsChecked = checkBox2.isChecked();
            ContactLabelSelectUI contactLabelSelectUI = this.f323441a;
            tz2.v vVar = contactLabelSelectUI.C;
            if (vVar == null || i16 < 0) {
                return;
            }
            com.tencent.mm.storage.h3 h3VarV = vVar.v(i16);
            tz2.v vVar2 = contactLabelSelectUI.C;
            HashMap map = vVar2.f368300r;
            if (!((map == null || map.isEmpty() || !vVar2.f368300r.containsKey(Integer.valueOf(h3VarV.field_labelID)) || (num = (Integer) vVar2.f368300r.get(Integer.valueOf(h3VarV.field_labelID))) == null || num.intValue() > 0) ? false : true)) {
                if (zIsChecked) {
                    contactLabelSelectUI.T6(String.valueOf(h3VarV.field_labelID));
                    return;
                } else {
                    ContactLabelSelectUI.M6(contactLabelSelectUI, String.valueOf(h3VarV.field_labelID), false);
                    return;
                }
            }
            checkBox2.setChecked(false);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(contactLabelSelectUI.getContext());
            r1Var.g(contactLabelSelectUI.getResources().getString(R.string.ja8));
            r1Var.n(contactLabelSelectUI.getResources().getString(R.string.vi));
            r1Var.o();
        }
    }
}
