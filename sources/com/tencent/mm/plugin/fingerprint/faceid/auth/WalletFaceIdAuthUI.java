package com.tencent.mm.plugin.fingerprint.faceid.auth;

import android.os.Bundle;
import android.widget.Button;
import bq2.d;
import bq2.e;
import bq2.f;
import bq2.i;
import bq2.k;
import bq2.n;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.lite.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import i40.g0;
import mq4.p;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.a;
import tw4.e1;

@a(3)
/* loaded from: classes10.dex */
public class WalletFaceIdAuthUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public Button f128785e;

    /* renamed from: f, reason: collision with root package name */
    public n f128786f;

    /* renamed from: g, reason: collision with root package name */
    public int f128787g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f128788h = false;

    /* renamed from: i, reason: collision with root package name */
    public String f128789i = "verifyFail";

    public void L6(String str) {
        e1.D(this, str, "", getString(R.string.f46426vj), false, new f(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aap;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Button button = (Button) findViewById(R.id.g6j);
        this.f128785e = button;
        button.setOnClickListener(new e(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        return this.f128786f.d();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f128787g = getIntent().getIntExtra("key_scene", 1);
        boolean booleanExtra = getIntent().getBooleanExtra("key_show_succ_toast", true);
        this.f128788h = pg.a.i("clicfg_android_pay_liteapp_success_page", false) || ((p) n0.c(p.class)).isKindaLitePaying();
        m2.j("MicroMsg.WalletFaceIdAuthUI", "scene: %s", Integer.valueOf(this.f128787g));
        int i16 = this.f128787g;
        if (i16 == 0) {
            k kVar = new k(this);
            this.f128786f = kVar;
            kVar.f17385f = booleanExtra;
        } else if (i16 == 1) {
            this.f128786f = new i(this, this.f128788h);
        }
        super.onCreate(bundle);
        setBackBtn(new d(this));
        setMMTitle(R.string.c8y);
        this.f128786f.f();
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        if (this.f128788h && !this.f128789i.isEmpty()) {
            m2.j("MicroMsg.WalletFaceIdAuthUI", "useLiteApp successpage", null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("event_name", "openFaceIdPayFail");
                jSONObject.put(StateEvent.Name.ERROR_CODE, this.f128789i);
            } catch (JSONException e16) {
                m2.j("MicroMsg.WalletFaceIdAuthUI", "JSONException %s", e16.toString());
            }
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
            w.k("wxalite2264f3d3bd4efb9d089e6893879d404f@pay", "pay.notifyAll", jSONObject);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return this.f128786f.i(i16, i17, str, n1Var);
    }
}
