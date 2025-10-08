package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.qj6;
import wq4.te3;

/* loaded from: classes10.dex */
public class ExdeviceRankDataSourceUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: g */
    public static final /* synthetic */ int f93785g = 0;

    /* renamed from: e */
    public ListView f93786e;

    /* renamed from: f */
    public q5 f93787f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a_a;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f93786e = (ListView) findViewById(R.id.i3y);
        View viewInflate = View.inflate(this, R.layout.a_c, null);
        View viewInflate2 = View.inflate(this, R.layout.a_b, null);
        this.f93786e.addHeaderView(viewInflate, null, false);
        this.f93786e.addFooterView(viewInflate2, null, false);
        q5 q5Var = new q5();
        this.f93787f = q5Var;
        this.f93786e.setAdapter((ListAdapter) q5Var);
        ((ScrollView) findViewById(R.id.mcq)).scrollTo(0, 0);
        viewInflate2.setOnClickListener(new m5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        o5 o5Var;
        if (i16 == 1 && i17 == -1 && intent != null) {
            long longExtra = intent.getLongExtra("device_mac", 0L);
            intent.getIntExtra(TPReportKeys.Common.COMMON_STEP, 0);
            if (longExtra == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceRankDataSourceUI", "onActivityResult, mac is nil.", null);
                return;
            }
            String strF = ew1.i.f(longExtra);
            if (strF == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceRankDataSourceUI", "invalid mac(%s).", strF);
                return;
            }
            q5 q5Var = this.f93787f;
            synchronized (q5Var) {
                if (x8.K0(strF)) {
                    o5Var = null;
                } else {
                    for (o5 o5Var2 : q5Var.f94086d) {
                        o5Var2.getClass();
                        if (strF.equals(null)) {
                            break;
                        }
                    }
                    o5Var2 = null;
                }
            }
            if (o5Var2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceRankDataSourceUI", "The device has been added, now switch it to be the main device.", null);
                return;
            }
            zv1.b bVarE1 = com.tencent.mm.plugin.exdevice.model.l3.ya().e1(longExtra);
            if (bVarE1 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExdeviceRankDataSourceUI", "hard device info is null.(mac : %s)", Long.valueOf(longExtra));
                return;
            }
            q5 q5Var2 = this.f93787f;
            String str = bVarE1.field_deviceID;
            String str2 = bVarE1.field_deviceType;
            synchronized (q5Var2) {
                Iterator it = q5Var2.f94086d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        o5Var = null;
                        break;
                    }
                    o5Var = (o5) it.next();
                    if (o5Var != null) {
                        qj6 qj6Var = o5Var.f94062a;
                        if ((qj6Var == null || str == null || str2 == null || !str.equals(qj6Var.f408332d) || !str2.equals(qj6Var.f408333e)) ? false : true) {
                            break;
                        }
                    }
                }
            }
            if (o5Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceRankDataSourceUI", "The device has been added, now switch it to be the main device.", null);
            } else {
                rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX, this);
                rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.exdevice.model.i2());
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new l5(this));
        setMMTitle(R.string.bgi);
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX, this);
        initView();
        rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.exdevice.model.i2());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceRankDataSourceUI", "onSceneEnd, scene is null.", null);
            return;
        }
        if (n1Var instanceof com.tencent.mm.plugin.exdevice.model.i2) {
            rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX, this);
            if (i16 == 0 && i17 == 0) {
                te3 te3Var = (te3) ((com.tencent.mm.plugin.exdevice.model.i2) n1Var).f93376e.f66621b.f66604a;
                LinkedList linkedList = te3Var.f410718d;
                if (linkedList != null) {
                    linkedList.size();
                }
                runOnUiThread(new n5(this, te3Var.f410718d));
            }
        }
    }
}
