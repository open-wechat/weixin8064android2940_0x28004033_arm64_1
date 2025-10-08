package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public class SelectLuckyMoneyContactUI extends MMBaseSelectContactUI {
    public View D;
    public List E;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.z4 Q6() {
        d90.j1 j1Var = (d90.j1) bv4.n0.c(d90.j1.class);
        List list = this.E;
        ((c90.z0) j1Var).getClass();
        return new com.tencent.mm.ui.contact.n8(this, list, true, false, false, 0);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.n4 R6() {
        return new com.tencent.mm.ui.contact.e5(this, this.E, false, this.B);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return getString(R.string.gnj);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        if (i16 >= this.f193522e.getHeaderViewsCount()) {
            com.tencent.mm.ui.contact.item.d dVar = (com.tencent.mm.ui.contact.item.d) this.f193522e.getAdapter().getItem(i16);
            if (dVar == null || (str = dVar.f193927r) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "doClickUser=%s", str);
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", str);
            ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).aa(this.mController, null, str, getString(R.string.i28), str, com.tencent.mm.storage.d3.E4(str) ? getString(R.string.kz7, Integer.valueOf(((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str))) : null, getString(R.string.f46523ya), new vo(this, intent));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "Click HeaderView position=%d", Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "doCallSelectContactUI", null);
        int intExtra = getIntent().getIntExtra("key_friends_num", 0);
        Intent intent2 = new Intent();
        int iG = com.tencent.mm.ui.contact.h5.g(16, 1, 2, 4, 16384, 64, 65536, 131072);
        intent2.putExtra("list_type", 0);
        intent2.putExtra("list_attr", iG);
        intent2.putExtra("max_limit_num", intExtra);
        intent2.putExtra("titile", getString(R.string.gni, Integer.valueOf(intExtra)));
        intent2.putExtra("sub_title", getString(R.string.l8q));
        oq4.l.v(this, ".ui.contact.SelectContactUI", intent2, 1);
        overridePendingTransition(R.anim.f34704df, R.anim.f34631bd);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        HashSet hashSet = new HashSet();
        hashSet.addAll(com.tencent.mm.ui.contact.h5.b());
        hashSet.addAll(nt0.b2.g());
        String stringExtra = getIntent().getStringExtra("Select_block_List");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            hashSet.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")));
        }
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        arrayList.addAll(hashSet);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        super.g7();
        hideVKB();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
        if (this.D == null) {
            View viewInflate = View.inflate(this, R.layout.cjm, null);
            this.D = viewInflate.findViewById(R.id.cgi);
            ((TextView) viewInflate.findViewById(R.id.o_q)).setText(R.string.gl9);
            listView.addHeaderView(viewInflate);
        }
        View view = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/SelectLuckyMoneyContactUI", "setHeaderView", "(Landroid/widget/ListView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/SelectLuckyMoneyContactUI", "setHeaderView", "(Landroid/widget/ListView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17 + ", data = " + intent.toString(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17 + ", data = null", null);
        }
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectRemittanceContactUI", "onActivityResult, unknown requestCode = " + i16, null);
        } else if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "getIntent = " + getIntent(), null);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            g7();
        }
        return super.onKeyUp(i16, keyEvent);
    }
}
