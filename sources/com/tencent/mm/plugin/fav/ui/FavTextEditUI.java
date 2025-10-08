package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.MMTextInputUI;
import java.util.LinkedList;
import wq4.cd4;
import wq4.fd4;
import wq4.tl0;

/* loaded from: classes13.dex */
public class FavTextEditUI extends MMTextInputUI {
    @Override // com.tencent.mm.ui.tools.MMTextInputUI
    public void L6(CharSequence charSequence) {
        if (charSequence == null || com.tencent.mm.sdk.platformtools.x8.K0(charSequence.toString())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavTextEditUI", "text is null", null);
            return;
        }
        int intExtra = getIntent().getIntExtra("key_fav_item_id", -1);
        String string = charSequence.toString();
        if (intExtra <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavTextEditUI", "modEditText favid:%d", Integer.valueOf(intExtra));
            return;
        }
        LinkedList linkedList = new LinkedList();
        cd4 cd4Var = new cd4();
        cd4Var.f396337d = 4;
        cd4Var.f396338e = 0;
        linkedList.add(cd4Var);
        LinkedList linkedList2 = new LinkedList();
        fd4 fd4Var = new fd4();
        fd4Var.f398986d = "favitem.desc";
        fd4Var.f398988f = string == null ? "" : string;
        linkedList2.add(fd4Var);
        fd4 fd4Var2 = new fd4();
        fd4Var2.f398986d = "favitem.edittime";
        fd4Var2.f398988f = String.valueOf(com.tencent.mm.sdk.platformtools.x8.i1());
        linkedList2.add(fd4Var2);
        vz1.d2 d2VarZ7 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().z7(intExtra);
        if (d2VarZ7 != null) {
            long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
            d2VarZ7.field_edittime = jI1;
            d2VarZ7.field_favProto.f(jI1);
            tl0 tl0Var = d2VarZ7.field_favProto;
            if (string == null) {
                string = "";
            }
            tl0Var.e(string);
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().update(d2VarZ7, gl.d4.COL_LOCALID);
        }
        rg0.j1.d().g(new vz1.m4(intExtra, linkedList, linkedList2, 0));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10874, 1);
    }

    @Override // com.tencent.mm.ui.tools.MMTextInputUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44850ab1;
    }

    @Override // com.tencent.mm.ui.tools.MMTextInputUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        customfixStatusbar(true);
        super.onCreate(bundle);
        setMMTitle(R.string.ca6);
    }
}
