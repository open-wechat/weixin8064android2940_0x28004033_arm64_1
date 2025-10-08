package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class SelectSpecialContactUI extends MMBaseSelectContactUI {
    public String D;
    public int E;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return new dc(this, getIntent().getStringExtra("filter_type"));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return null;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return this.D;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        com.tencent.mm.ui.contact.item.d item = S6().getItem(i16);
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectSpecialContactUI", "ClickUser=%s", str);
        String str2 = this.D;
        if (str2 != null && str2.equals(getString(R.string.ix6))) {
            j05.d dVar = (j05.d) component(j05.d.class);
            dVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactBlackListPageReportUIC", "reportClick user=" + str + ", position=" + i16, null);
            if (((Boolean) ((oh5.n) dVar.f275510d).getValue()).booleanValue()) {
                ah0.v.J(null, new j05.c(dVar, str, i16));
            }
        }
        Intent intent = new Intent();
        if (h5.d(this.E, 16384)) {
            intent.putExtra("Select_Contact", str);
            setResult(-1, intent);
            finish();
            return;
        }
        if (h5.d(this.E, 32768)) {
            intent.putExtra("Contact_User", str);
            intent.putExtra("CONTACT_INFO_UI_SOURCE", 20);
            oq4.l.n(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent, 1);
            return;
        }
        intent.setClass(this, ChattingUI.class);
        intent.putExtra("Chat_User", str);
        intent.putExtra("finish_direct", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/contact/SelectSpecialContactUI", "handleItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/contact/SelectSpecialContactUI", "handleItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.D = getIntent().getStringExtra("titile");
        this.E = getIntent().getIntExtra("list_attr", 0);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1) {
            return;
        }
        this.f193524g.s();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(j05.d.class);
    }
}
