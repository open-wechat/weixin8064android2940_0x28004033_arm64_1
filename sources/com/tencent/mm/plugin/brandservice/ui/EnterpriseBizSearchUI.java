package com.tencent.mm.plugin.brandservice.ui;

import android.os.Bundle;
import android.view.Menu;
import android.widget.TextView;
import bu0.x2;
import bv4.n0;
import ck1.j0;
import ck1.k0;
import ck1.t0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import iw0.r;
import java.util.ArrayList;
import l50.q;
import m50.j;
import m50.k;
import m50.l;
import tw4.a;
import vw4.m;

@a(3)
/* loaded from: classes7.dex */
public class EnterpriseBizSearchUI extends MMActivity implements j, t0 {

    /* renamed from: e */
    public String f88599e;

    /* renamed from: f */
    public k f88600f;

    /* renamed from: g */
    public EnterpriseBizContactListView f88601g;

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        m2.j("MicroMsg.EnterpriseBizSearchUI", "search biz, key word : %s", str);
        this.f88601g.a(str);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a96;
    }

    @Override // m50.j
    public void h2(boolean z16, String[] strArr, long j16, int i16) {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        hideVKB();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (x8.K0(this.f88599e)) {
            String stringExtra = getIntent().getStringExtra("enterprise_biz_name");
            this.f88599e = stringExtra;
            if (x8.K0(stringExtra)) {
                finish();
            }
        }
        EnterpriseBizContactListView enterpriseBizContactListView = (EnterpriseBizContactListView) findViewById(R.id.ndr);
        this.f88601g = enterpriseBizContactListView;
        enterpriseBizContactListView.setFatherBizName(this.f88599e);
        this.f88601g.setExcludeBizChat(true);
        this.f88601g.i();
        this.f88601g.setMode(1);
        EnterpriseBizContactListView enterpriseBizContactListView2 = this.f88601g;
        enterpriseBizContactListView2.getClass();
        enterpriseBizContactListView2.setOnItemClickListener(new j0(enterpriseBizContactListView2));
        if (enterpriseBizContactListView2.getMode() == 0) {
            enterpriseBizContactListView2.setOnItemLongClickListener(new k0(enterpriseBizContactListView2));
        }
        EnterpriseBizContactListView enterpriseBizContactListView3 = this.f88601g;
        enterpriseBizContactListView3.f186282p = false;
        m mVar = enterpriseBizContactListView3.f186276g;
        mVar.c(mVar.f387044d);
        this.f88601g.d(false);
        this.f88601g.setOnTouchListener(this);
        ((TextView) this.f88601g.getNoResultView()).setText(R.string.c1k);
        ((q) ((l) n0.c(l.class))).getClass();
        r rVar = new r();
        this.f88600f = rVar;
        rVar.c(true);
        r rVar2 = (r) this.f88600f;
        rVar2.f273177u = this;
        rVar2.f197216i = this;
        rVar2.f273174r = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ((k7) this.f88600f).j(this, menu);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f88601g != null) {
            ((ArrayList) x2.Ta().f17852a).clear();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((r) this.f88600f).s();
        ((k7) this.f88600f).a();
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        ((r) this.f88600f).m(this, menu);
        return true;
    }

    @Override // m50.j
    public void y2() {
    }
}
