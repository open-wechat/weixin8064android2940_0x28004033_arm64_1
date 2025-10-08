package com.tencent.mm.plugin.brandservice.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bu0.m;
import bu0.x2;
import ck1.i1;
import ck1.j1;
import ck1.k1;
import ck1.l1;
import ck1.m1;
import ck1.n1;
import ck1.p1;
import ck1.s1;
import ck1.u1;
import ck1.v1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import r53.i3;
import wq4.at6;
import wq4.zi;

/* loaded from: classes7.dex */
public class EnterpriseBizEntranceListUI extends MMActivity {

    /* renamed from: n */
    public static final /* synthetic */ int f88592n = 0;

    /* renamed from: e */
    public s1 f88593e;

    /* renamed from: f */
    public ListView f88594f;

    /* renamed from: g */
    public String f88595g;

    /* renamed from: h */
    public AdapterView.OnItemClickListener f88596h;

    /* renamed from: i */
    public j1 f88597i;

    /* renamed from: m */
    public final p1 f88598m = new p1(new n1(this));

    public final void K6(List list) {
        if (this.f88593e == null) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            s1 s1Var = this.f88593e;
            s1Var.getClass();
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedList.add(new v1((at6) it.next()));
            }
            s1Var.f24548e = linkedList;
            return;
        }
        s1 s1Var2 = this.f88593e;
        s1Var2.getClass();
        LinkedList linkedList2 = new LinkedList();
        v1 v1Var = new v1();
        v1Var.f24566b = R.raw.enterprise_chat_entry_avatar;
        at6 at6Var = v1Var.f24565a;
        at6Var.f395100d = 1;
        Context context = s1Var2.f24547d;
        at6Var.f395101e = context.getString(R.string.c13);
        at6Var.f395102f = "https://" + w9.a(R.string.fyw) + "/node/wework/images/icon_im.48490d44c5.png";
        linkedList2.add(v1Var);
        v1 v1Var2 = new v1();
        String string = context.getString(R.string.c1l);
        at6 at6Var2 = v1Var2.f24565a;
        at6Var2.f395101e = string;
        at6Var2.f395102f = "https://" + w9.a(R.string.fyw) + "/node/wework/images/icon_workspace.cb133ed72e.png";
        at6Var2.f395100d = 2;
        linkedList2.add(v1Var2);
        s1Var2.f24548e = linkedList2;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a93;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        LinkedList linkedList;
        this.f88594f = (ListView) findViewById(R.id.dh2);
        if (this.f88593e == null) {
            this.f88593e = new s1(this, this);
            try {
                m mVarX0 = x2.Ia().x0(this.f88595g);
                zi ziVar = new zi();
                ziVar.parseFrom(mVarX0.field_raw_attrs);
                linkedList = ziVar.f416029d;
            } catch (Throwable unused) {
                linkedList = null;
            }
            K6(linkedList);
            x2.Ia().g1(this.f88595g, new u1(this));
            this.f88596h = new k1(this);
        }
        m2.j("MicroMsg.BrandService.EnterpriseBizEntranceListUI", "count = %s", Integer.valueOf(this.f88593e.getCount()));
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f88595g, true);
        setMMTitle(d3VarN.k2());
        if (!d3VarN.u2() || this.f88593e.getCount() <= 0) {
            this.f88594f.setVisibility(8);
            TextView textView = (TextView) findViewById(R.id.dh3);
            textView.setText(R.string.c1g);
            textView.setVisibility(0);
        } else {
            this.f88594f.setVisibility(0);
            this.f88594f.setAdapter((ListAdapter) this.f88593e);
            this.f88594f.setOnItemClickListener(this.f88596h);
        }
        setBackBtn(new l1(this));
        setToTop(new m1(this));
        j1 j1Var = this.f88597i;
        j1Var.getClass();
        addIconOptionMenu(1, R.string.cl, R.raw.actionbar_icon_dark_add, new i1(j1Var));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f88597i.a(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getIntent().getIntExtra("enterprise_scene", 2);
        String stringExtra = getIntent().getStringExtra("enterprise_biz_name");
        this.f88595g = stringExtra;
        this.f88597i = new j1(this, stringExtra);
        m2.j("MicroMsg.BrandService.EnterpriseBizEntranceListUI", "bizName = %s", stringExtra);
        initView();
        x2.Ka().add(this.f88593e);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().a(this.f88593e);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        x2.Ka().remove(this.f88593e);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().e(this.f88593e);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (b2.H(this.f88595g)) {
            return;
        }
        m2.e("MicroMsg.BrandService.EnterpriseBizEntranceListUI", "%s !isContact", this.f88595g);
        finish();
    }
}
