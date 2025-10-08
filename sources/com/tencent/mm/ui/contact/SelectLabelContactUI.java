package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public class SelectLabelContactUI extends MMBaseSelectContactUI {
    public String D;
    public int E;
    public List F;
    public HashSet G;
    public HashSet H;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        return new k3(this, h5.d(this.E, 64), ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e(this.D)), this.F);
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
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        o4 o4VarS6 = S6();
        com.tencent.mm.ui.contact.item.d item = o4VarS6.getItem(headerViewsCount);
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectLabelContactUI", "ClickUser=%s", str);
        if (!h5.d(this.E, 64)) {
            n7(str);
            return;
        }
        if (!this.H.contains(str) && !this.G.contains(str) && h5.d(this.E, 131072) && this.H.size() + this.G.size() >= getIntent().getIntExtra("max_limit_num", Integer.MAX_VALUE)) {
            tw4.e1.s(getContext(), getString(R.string.ifp, Integer.valueOf(getIntent().getIntExtra("max_limit_num", Integer.MAX_VALUE))), "", new ua(this));
            return;
        }
        if (!this.H.contains(str)) {
            if (this.G.contains(str)) {
                this.G.remove(str);
            } else {
                this.G.add(str);
            }
        }
        o7();
        o4VarS6.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.D = getIntent().getStringExtra("label");
        this.E = getIntent().getIntExtra("list_attr", 0);
        this.G = new HashSet();
        this.H = new HashSet();
        this.F = new ArrayList();
        String stringExtra = getIntent().getStringExtra("always_select_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.H.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")));
        }
        String stringExtra2 = getIntent().getStringExtra("already_select_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            this.G.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(",")));
        }
        String stringExtra3 = getIntent().getStringExtra("block_contact");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            return;
        }
        this.F.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra3.split(",")));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.H.contains(str);
    }

    public final void n7(String str) {
        if (h5.d(this.E, 16384)) {
            Intent intent = new Intent();
            intent.putExtra("Select_Contact", str);
            setResult(-1, intent);
            finish();
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClass(this, ChattingUI.class);
        intent2.putExtra("Chat_User", str);
        intent2.putExtra("finish_direct", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/contact/SelectLabelContactUI", "handleSelect", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/contact/SelectLabelContactUI", "handleSelect", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    public final void o7() {
        if (!h5.d(this.E, 64) || this.G.size() <= 0) {
            updateOptionMenuText(1, getString(R.string.f46478x1));
            enableOptionMenu(1, false);
            return;
        }
        updateOptionMenuText(1, getString(R.string.f46478x1) + "(" + this.G.size() + ")");
        enableOptionMenu(1, true);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (h5.d(this.E, 64)) {
            addTextOptionMenu(1, getString(R.string.f46478x1), new ta(this), null, com.tencent.mm.ui.xa.GREEN);
        }
        o7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.G.contains(str);
    }
}
