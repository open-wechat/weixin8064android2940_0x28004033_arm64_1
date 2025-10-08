package com.tencent.mm.plugin.brandservice.ui;

import android.os.Bundle;
import android.view.Menu;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import cx.c;
import dk1.i;
import dx.n;
import iw0.r;
import l50.q;
import m50.j;
import m50.k;
import m50.l;
import mv0.g0;
import rg0.j1;
import tw4.a;
import u3.f;
import vw4.m;

@a(3)
/* loaded from: classes7.dex */
public class BrandServiceLocalSearchUI extends MMActivity implements j, i {

    /* renamed from: e, reason: collision with root package name */
    public k f88567e;

    /* renamed from: f, reason: collision with root package name */
    public BrandServiceSortView f88568f;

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
        m2.j("MicroMsg.BrandServiceLocalSearchUI", "search biz, key word : %s", str);
        this.f88568f.a(str);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44348o1;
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
        BrandServiceSortView brandServiceSortView = (BrandServiceSortView) findViewById(R.id.ndr);
        this.f88568f = brandServiceSortView;
        brandServiceSortView.setMode(1);
        this.f88568f.setReturnResult(getIntent().getBooleanExtra("is_return_result", false));
        BrandServiceSortView brandServiceSortView2 = this.f88568f;
        brandServiceSortView2.f186282p = false;
        m mVar = brandServiceSortView2.f186276g;
        mVar.c(mVar.f387044d);
        this.f88568f.d(false);
        this.f88568f.setShowFooterView(false);
        this.f88568f.setITransferToChildOnTouchListener(this);
        this.f88568f.setServiceType(getIntent().getIntExtra("intent_service_type", 251658241));
        ((q) ((l) n0.c(l.class))).getClass();
        r rVar = new r();
        this.f88567e = rVar;
        rVar.c(true);
        r rVar2 = (r) this.f88567e;
        rVar2.f273177u = this;
        rVar2.f197216i = this;
        rVar2.f273174r = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppCompatActivity context = getContext();
        Object obj = u3.j.f369215a;
        setActionbarColor(f.a(context, R.color.a07));
        initView();
        ((c) ((n) n0.c(n.class))).getClass();
        j1.d().g(new g0(18));
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ((k7) this.f88567e).j(this, menu);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f88568f.j();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((r) this.f88567e).s();
        ((k7) this.f88567e).a();
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        ((r) this.f88567e).m(this, menu);
        return true;
    }

    @Override // m50.j
    public void y2() {
    }
}
