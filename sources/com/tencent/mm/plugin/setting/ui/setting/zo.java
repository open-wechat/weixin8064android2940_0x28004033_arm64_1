package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class zo implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ap f152280d;

    public zo(ap apVar, UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f152280d = apVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.tencent.mm.storage.v9 v9VarG0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$ContactViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        ap apVar = this.f152280d;
        xo xoVarV = apVar.f151403p.f151358r.v(iIntValue);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "position:%s", Integer.valueOf(iIntValue), xoVarV.f152203b);
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = apVar.f151403p;
        if (unfamiliarContactDetailUI.A) {
            ep.f151546e++;
        } else {
            ep.f151547f++;
        }
        String str = xoVarV.f152203b;
        String strH1 = xoVarV.f152204c.h1();
        String strS0 = xoVarV.f152204c.S0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) && (v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(strH1)) != null && !com.tencent.mm.sdk.platformtools.x8.K0(v9VarG0.field_encryptUsername)) {
            str = v9VarG0.field_conRemark;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", strH1);
            intent.putExtra("Contact_RemarkName", str);
            intent.putExtra("Contact_Nick", strS0);
            ((com.tencent.mm.app.p7) hp3.g.b()).i(intent, unfamiliarContactDetailUI);
            unfamiliarContactDetailUI.f151364x = iIntValue;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$ContactViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
