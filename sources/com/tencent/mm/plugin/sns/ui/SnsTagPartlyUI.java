package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class SnsTagPartlyUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: i */
    public static final /* synthetic */ int f157666i = 0;

    /* renamed from: e */
    public ListView f157667e;

    /* renamed from: f */
    public op f157668f;

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.r3 f157669g = null;

    /* renamed from: h */
    public final View.OnClickListener f157670h = new mp(this);

    public static /* synthetic */ op K6(SnsTagPartlyUI snsTagPartlyUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        op opVar = snsTagPartlyUI.f157668f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        return opVar;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        return R.layout.ctv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        setMMTitle(R.string.iwz);
        setBackBtn(new hp(this));
        ListView listView = (ListView) findViewById(R.id.nbt);
        this.f157667e = listView;
        listView.setOnItemClickListener(new ip(this));
        this.f157668f = new op(this, this);
        this.f157667e.addFooterView(View.inflate(this, R.layout.ctu, null));
        this.f157667e.setAdapter((ListAdapter) this.f157668f);
        addTextOptionMenu(0, getString(R.string.jft), new jp(this));
        this.f157668f.f196428h = new kp(this);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
            return;
        }
        if (i16 == 1) {
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
                return;
            }
            String stringExtra = intent.getStringExtra("Select_Contact");
            String stringExtra2 = intent.getStringExtra("Select_room_name");
            if (stringExtra == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("k_sns_tag_id", 0);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            intent2.putExtra("k_sns_tag_name", stringExtra2);
            intent2.putExtra("k_sns_tag_list", stringExtra);
            intent2.setClass(this, SnsTagDetailUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        super.onCreate(bundle);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(292, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        initView();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        rg0.j1.i();
        rg0.j1.n().f345592b.s(292, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX, this);
        op opVar = this.f157668f;
        if (opVar != null) {
            opVar.c();
        }
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        super.onResume();
        op opVar = this.f157668f;
        if (opVar != null) {
            opVar.f();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTagPartlyUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157669g;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f157669g = null;
        }
        op opVar = this.f157668f;
        if (opVar != null) {
            opVar.f();
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
    }
}
