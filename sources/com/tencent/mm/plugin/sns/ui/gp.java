package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;

/* loaded from: classes7.dex */
public class gp implements xp4.c2 {

    /* renamed from: a */
    public final /* synthetic */ SnsTagDetailUI f158650a;

    public gp(SnsTagDetailUI snsTagDetailUI) {
        this.f158650a = snsTagDetailUI;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemDelClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
        SnsTagDetailUI snsTagDetailUI = this.f158650a;
        String strC = zw.a.c(snsTagDetailUI.f157658g, i16);
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(2, null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(strC)) {
            tw4.e1.i(snsTagDetailUI.getContext(), R.string.i4t, R.string.yv);
            SnsMethodCalculate.markEndTimeMs("onItemDelClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
            return;
        }
        snsTagDetailUI.P6(strC);
        if (!(snsTagDetailUI.f157661m + " " + com.tencent.mm.sdk.platformtools.x8.c1(snsTagDetailUI.f157659h, ",")).equals(snsTagDetailUI.f157662n) || snsTagDetailUI.f157660i == 0) {
            snsTagDetailUI.enableOptionMenu(true);
        } else {
            snsTagDetailUI.enableOptionMenu(false);
        }
        SnsMethodCalculate.markEndTimeMs("onItemDelClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemMoreClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
        SnsMethodCalculate.markEndTimeMs("onItemMoreClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemAddClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
        int i17 = SnsTagDetailUI.f157655r;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        SnsTagDetailUI snsTagDetailUI = this.f158650a;
        snsTagDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("dealAddMemberBtn", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(snsTagDetailUI.f157659h, ",");
        Intent intent = new Intent();
        intent.putExtra("titile", snsTagDetailUI.getString(R.string.fx));
        intent.putExtra("list_type", 1);
        intent.putExtra("KBlockOpenImFav", true);
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193827c, 1024) & (-16777217));
        intent.putExtra("always_select_contact", strC1);
        oq4.l.v(snsTagDetailUI, ".ui.contact.SelectContactUI", intent, 1);
        SnsMethodCalculate.markEndTimeMs("dealAddMemberBtn", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI");
        SnsMethodCalculate.markEndTimeMs("onItemAddClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemCancelClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
        ContactListExpandPreference contactListExpandPreference = this.f158650a.f157658g;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.V();
        }
        SnsMethodCalculate.markEndTimeMs("onItemCancelClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemNormalClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
        SnsTagDetailUI snsTagDetailUI = this.f158650a;
        String strC = zw.a.c(snsTagDetailUI.f157658g, i16);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strC);
        long j16 = snsTagDetailUI.f157660i;
        if (j16 == 4) {
            intent.putExtra("CONTACT_INFO_UI_SOURCE", 18);
        } else if (j16 == 5) {
            intent.putExtra("CONTACT_INFO_UI_SOURCE", 19);
        }
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, snsTagDetailUI);
        SnsMethodCalculate.markEndTimeMs("onItemNormalClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$9");
    }
}
