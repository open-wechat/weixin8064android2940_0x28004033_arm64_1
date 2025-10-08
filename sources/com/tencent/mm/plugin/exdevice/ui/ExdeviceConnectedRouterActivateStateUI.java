package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;

/* loaded from: classes4.dex */
public class ExdeviceConnectedRouterActivateStateUI extends MMActivity {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f93690q = 0;

    /* renamed from: e, reason: collision with root package name */
    public ExdeviceConnectedRouterStateView f93691e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f93692f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f93693g;

    /* renamed from: h, reason: collision with root package name */
    public String f93694h;

    /* renamed from: i, reason: collision with root package name */
    public String f93695i;

    /* renamed from: m, reason: collision with root package name */
    public String f93696m;

    /* renamed from: n, reason: collision with root package name */
    public String f93697n;

    /* renamed from: o, reason: collision with root package name */
    public String f93698o;

    /* renamed from: p, reason: collision with root package name */
    public final lv1.b f93699p = new u1(this);

    public final void K6() {
        finish();
        Intent intent = new Intent();
        intent.putExtra("From_fail_notify", true);
        oq4.l.u(this, "com.tencent.mm.ui.LauncherUI", intent, null);
    }

    public void L6(int i16) {
        this.f93691e.setOnClickListener(null);
        if (i16 == 1) {
            this.f93691e.setImageResource(R.raw.connected_router_state_normal);
            this.f93691e.setState(1);
            this.f93692f.setText(R.string.f47084c32);
            return;
        }
        if (i16 == 2) {
            this.f93691e.setImageResource(R.raw.connected_router_state_succ);
            this.f93691e.setState(2);
            this.f93692f.setText(getString(R.string.c36, this.f93698o));
            addTextOptionMenu(0, getString(R.string.f47083c31), new w1(this));
            return;
        }
        if (i16 == 3) {
            this.f93691e.setImageResource(R.raw.connected_router_state_error);
            this.f93691e.setState(3);
            this.f93691e.f93703g = 2;
            this.f93692f.setText(R.string.f47085c33);
            this.f93693g.setText(getString(R.string.f47086c34, this.f93698o));
            return;
        }
        if (i16 == 4) {
            this.f93691e.setImageResource(R.raw.connected_router_state_error);
            this.f93691e.setState(3);
            this.f93691e.f93703g = 2;
            this.f93692f.setText(R.string.f47085c33);
            this.f93693g.setText(getString(R.string.f47087c35));
            return;
        }
        if (i16 != 5) {
            return;
        }
        this.f93691e.setImageResource(R.raw.connected_router_state_error);
        this.f93691e.setState(3);
        this.f93691e.f93703g = 2;
        this.f93692f.setText(R.string.f47085c33);
        this.f93693g.setText(getString(R.string.c37));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9o;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.c38);
        setBackBtn(new v1(this));
        this.f93691e = (ExdeviceConnectedRouterStateView) findViewById(R.id.diy);
        this.f93692f = (TextView) findViewById(R.id.dix);
        this.f93693g = (TextView) findViewById(R.id.diz);
        try {
            Uri uri = Uri.parse(getIntent().getStringExtra("key_connected_router"));
            this.f93694h = uri.getQueryParameter("deviceid");
            this.f93695i = uri.getQueryParameter("devicetype");
            this.f93696m = uri.getQueryParameter(ClientInfoTable.TABLE_NAME);
            this.f93697n = uri.getQueryParameter("appid");
            if (x8.K0(this.f93694h) || x8.K0(this.f93695i) || x8.K0(this.f93696m) || x8.K0(this.f93697n)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConnectedRouterActivateStateUi", "loss param %s", uri.toString());
                finish();
            }
            this.f93698o = uri.getQueryParameter(TPDownloadProxyEnum.USER_SSID);
            uri.toString();
            if (this.f93698o == null) {
                this.f93698o = "";
            }
        } catch (Exception e16) {
            e16.toString();
        }
        L6(1);
        rg0.j1.n().f345592b.g(new nv1.a(this.f93694h, this.f93695i, this.f93696m, this.f93697n, this.f93699p));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        K6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
