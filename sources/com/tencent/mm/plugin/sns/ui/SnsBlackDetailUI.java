package com.tencent.mm.plugin.sns.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class SnsBlackDetailUI extends SnsTagDetailUI {
    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI
    public void M6(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("__onCreate", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this);
        SnsMethodCalculate.markEndTimeMs("__onCreate", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI
    public void N6() {
        SnsMethodCalculate.markStartTimeMs("__onDestroy", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            rg0.j1.i();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
        }
        SnsMethodCalculate.markEndTimeMs("__onDestroy", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI
    public void O6() {
        SnsMethodCalculate.markStartTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        if ((this.f157661m + " " + com.tencent.mm.sdk.platformtools.x8.c1(this.f157659h, ",")).equals(this.f157662n) && this.f157660i != 0) {
            finish();
            SnsMethodCalculate.markEndTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
            return;
        }
        if (com.tencent.mm.plugin.sns.model.l4.Mc().e1(this.f157660i, this.f157661m)) {
            tw4.e1.r(this, getString(R.string.jfg, this.f157661m), getString(R.string.yv));
            SnsMethodCalculate.markEndTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
            return;
        }
        List<String> listS6 = S6();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (String str : listS6) {
            if (!this.f157659h.contains(str)) {
                linkedList.add(str);
            }
        }
        for (String str2 : this.f157659h) {
            if (!listS6.contains(str2)) {
                linkedList2.add(str2);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            nt0.b2.j0((String) it.next(), false);
        }
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            nt0.b2.j0((String) it5.next(), true);
        }
        finish();
        SnsMethodCalculate.markEndTimeMs("dealBack", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI
    public void P6(String str) {
        SnsMethodCalculate.markStartTimeMs("dealDelChatRoomMember", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        super.P6(str);
        SnsMethodCalculate.markEndTimeMs("dealDelChatRoomMember", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI
    public void Q6(List list) {
        SnsMethodCalculate.markStartTimeMs("dealOnAddContact", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        com.tencent.mm.storage.h7 h7VarTa = com.tencent.mm.plugin.sns.model.l4.Ta();
        String strS = nt0.w1.s();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!this.f157659h.contains(str) && ((com.tencent.mm.storage.o3) h7VarTa).n(str, true).u2() && !strS.equals(str)) {
                this.f157659h.add(str);
            }
        }
        ContactListExpandPreference contactListExpandPreference = this.f157658g;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.Z(this.f157659h);
        }
        U6();
        SnsMethodCalculate.markEndTimeMs("dealOnAddContact", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI
    public void R6() {
        SnsMethodCalculate.markStartTimeMs("deleteTag", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        SnsMethodCalculate.markEndTimeMs("deleteTag", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI
    public List S6() {
        SnsMethodCalculate.markStartTimeMs("getListUserName", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        LinkedList linkedList = new LinkedList();
        if (this.f157660i != 4) {
            SnsMethodCalculate.markEndTimeMs("getListUserName", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
            return linkedList;
        }
        SnsMethodCalculate.markStartTimeMs("updateListUserNameByContact", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        new LinkedList();
        ((m70.e) ((n70.z) bv4.n0.c(n70.z.class))).getClass();
        List listB = qp4.c.b();
        SnsMethodCalculate.markEndTimeMs("updateListUserNameByContact", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        SnsMethodCalculate.markEndTimeMs("getListUserName", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        return listB;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        super.onCreate(bundle);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        ContactListExpandPreference contactListExpandPreference = this.f157658g;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.getClass();
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157656e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(291, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(292, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.c0.CTRL_INDEX, this);
        rg0.j1.i();
        if (rg0.j1.b().m()) {
            rg0.j1.i();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
        }
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsTagDetailUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBlackDetailUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157656e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsBlackDetailUI");
    }
}
