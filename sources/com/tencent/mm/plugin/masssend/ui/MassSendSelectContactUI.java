package com.tencent.mm.plugin.masssend.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.e5;
import com.tencent.mm.ui.contact.h0;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.i0;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.o4;
import com.tencent.mm.ui.contact.z4;
import com.tencent.mm.ui.tools.k7;
import com.tencent.mm.ui.xa;
import j43.g2;
import j43.h2;
import j43.i2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import nt0.w1;
import oq4.l;

/* loaded from: classes7.dex */
public class MassSendSelectContactUI extends MMBaseSelectContactUI {
    public Button D;
    public List E;
    public List F;
    public boolean G;
    public MultiSelectContactView H;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        i0 i0Var = new i0();
        i0Var.f193861b = true;
        i0Var.f193869j = "@all.contact.without.chatroom.without.openim.without.openimfavour";
        return new h0(this, this.E, true, true, i0Var);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new e5(this, this.E, true, this.B);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return getString(R.string.gtf);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        String str;
        o4 o4VarS6 = S6();
        d item = o4VarS6.getItem(i16 - this.f193522e.getHeaderViewsCount());
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        m2.j("MicroMsg.MassSendSelectContactUI", "ClickUser=%s", str);
        String str2 = item.f193927r;
        P6();
        if (((LinkedList) this.F).contains(str2)) {
            ((LinkedList) this.F).remove(str2);
            this.H.d(str2);
        } else {
            ((LinkedList) this.F).add(str2);
            this.H.d(str2);
        }
        n7(((LinkedList) this.F).size());
        o4VarS6.notifyDataSetChanged();
        P6();
        O6();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        arrayList.addAll(h5.b());
        this.E.addAll(b2.g());
        this.E.add(w1.s());
        this.F = new LinkedList();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bx5;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void h7(String str) {
        g0.INSTANCE.c(11225, 1, 0);
        Intent intent = new Intent();
        intent.putExtra("label", str);
        intent.putExtra("always_select_contact", x8.c1(new ArrayList(this.F), ","));
        intent.putExtra("list_attr", h5.g(16384, 64));
        l.v(this, ".ui.contact.SelectLabelContactUI", intent, 0);
    }

    public final void n7(int i16) {
        if (i16 <= 0) {
            updateOptionMenuText(1, getString(R.string.gtd));
            enableOptionMenu(1, false);
            return;
        }
        updateOptionMenuText(1, getString(R.string.gtd) + "(" + ((LinkedList) this.F).size() + ")");
        enableOptionMenu(1, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.MassSendSelectContactUI", "requestCode=%d | resultCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == -1 && i16 == 0) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            if (x8.K0(stringExtra)) {
                m2.j("MicroMsg.MassSendSelectContactUI", "GET_LABEL_USERS return usernames is null or empty", null);
                return;
            }
            m2.j("MicroMsg.MassSendSelectContactUI", "GET_LABEL_USERS select username=%s", stringExtra);
            for (String str : stringExtra.split(",")) {
                if (((LinkedList) this.F).add(str)) {
                    this.H.d(str);
                }
            }
            n7(((LinkedList) this.F).size());
            S6().notifyDataSetChanged();
            k7 k7Var = this.f193527m;
            if (k7Var != null) {
                k7Var.a();
                this.f193527m.b();
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.MassSendSelectContactUI", "create!", null);
        MultiSelectContactView multiSelectContactView = this.f193526i;
        this.H = multiSelectContactView;
        if (multiSelectContactView == null) {
            finish();
            return;
        }
        multiSelectContactView.setBackgroundDrawable(null);
        addTextOptionMenu(1, getString(R.string.gtd), new g2(this), null, xa.GREEN);
        Button button = (Button) findViewById(R.id.f43054mi0);
        this.D = button;
        button.setOnClickListener(new h2(this));
        this.H.setOnContactDeselectListener(new i2(this));
        n7(((LinkedList) this.F).size());
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return ((LinkedList) this.F).contains(str);
    }
}
