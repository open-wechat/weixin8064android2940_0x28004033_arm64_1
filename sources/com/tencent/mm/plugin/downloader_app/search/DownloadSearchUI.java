package com.tencent.mm.plugin.downloader_app.search;

import android.os.Bundle;
import android.view.Menu;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.appbrand.jsapi.pay.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.j7;
import com.tencent.mm.ui.tools.k7;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import js1.r;
import js1.s;
import js1.v;
import org.json.JSONException;
import org.json.JSONObject;
import vs1.a;
import ws1.j;
import ws1.k;

/* loaded from: classes9.dex */
public class DownloadSearchUI extends MMActivity implements j7 {

    /* renamed from: e, reason: collision with root package name */
    public DownloadSearchListView f91971e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressBar f91972f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f91973g;

    /* renamed from: h, reason: collision with root package name */
    public k7 f91974h;

    /* renamed from: i, reason: collision with root package name */
    public String f91975i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f91976m;

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
        m2.j("MicroMsg.DownloadSearchUI", "onSearchEditTextReady", null);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
        m2.j("MicroMsg.DownloadSearchUI", "onClickClearText", null);
        a.b(13, n.CTRL_INDEX, 2, 81, "", "", "");
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        m2.j("MicroMsg.DownloadSearchUI", "onEnterSearch", null);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) throws JSONException, UnsupportedEncodingException {
        m2.j("MicroMsg.DownloadSearchUI", "onSearchChange", null);
        this.f91973g.setVisibility(8);
        String str2 = this.f91975i;
        String strEncode = "";
        if (str2 != null) {
            boolean z16 = x8.f182599a;
            if (str2.equals(str == null ? "" : str)) {
                return;
            }
        }
        this.f91975i = str;
        if (x8.K0(str)) {
            this.f91972f.setVisibility(8);
            this.f91971e.n1();
            this.f91976m = true;
            return;
        }
        this.f91971e.m1();
        this.f91976m = false;
        this.f91971e.m1();
        this.f91972f.setVisibility(0);
        l lVar = new l();
        r rVar = new r();
        rVar.f283878d = str;
        v vVar = new v();
        vVar.f283889d = 0;
        vVar.f283890e = 5;
        rVar.f283879e = vVar;
        lVar.f66574a = rVar;
        lVar.f66575b = new s();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgamesearch";
        lVar.f66577d = 2688;
        c3.d(lVar.a(), new k(this, str), false);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_key_word", str);
        } catch (JSONException unused) {
        }
        try {
            strEncode = URLEncoder.encode(jSONObject.toString(), ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException unused2) {
        }
        a.b(13, n.CTRL_INDEX, 1, 2, "", "", strEncode);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.ui.tools.j7
    public void T2() {
        m2.j("MicroMsg.DownloadSearchUI", "onQuitSearch", null);
        hideVKB();
        onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a4q;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        m2.j("MicroMsg.DownloadSearchUI", "onSearchKeyDown", null);
        if (x8.K0(str)) {
            return true;
        }
        this.f91971e.j1(str);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        this.f91971e = (DownloadSearchListView) findViewById(R.id.mfc);
        this.f91972f = (ProgressBar) findViewById(R.id.mf_);
        this.f91973g = (TextView) findViewById(R.id.kch);
        k7 k7Var = new k7();
        this.f91974h = k7Var;
        k7Var.c(true);
        this.f91974h.f197216i = this;
        this.f91971e.setOnItemClickListener(new j(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        a.b(13, 0, 0, 1, "", "", "");
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        this.f91974h.j(this, menu);
        this.f91974h.q(getString(R.string.bsn));
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.f91974h.m(this, menu);
        return true;
    }
}
