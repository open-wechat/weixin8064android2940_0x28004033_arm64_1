package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.net.wifi.WifiManager;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class ExdeviceConnectWifiUI extends MMActivity {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f93670J = 0;
    public long A;
    public rv1.b C;
    public s1 D;
    public com.tencent.mm.network.s0 E;
    public com.tencent.mm.plugin.exdevice.model.b2 F;
    public WifiManager.MulticastLock G;

    /* renamed from: e, reason: collision with root package name */
    public View f93671e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f93672f;

    /* renamed from: g, reason: collision with root package name */
    public View f93673g;

    /* renamed from: h, reason: collision with root package name */
    public EditText f93674h;

    /* renamed from: i, reason: collision with root package name */
    public View f93675i;

    /* renamed from: m, reason: collision with root package name */
    public TextWatcher f93676m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f93677n;

    /* renamed from: o, reason: collision with root package name */
    public String f93678o;

    /* renamed from: p, reason: collision with root package name */
    public rv1.a f93679p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f93680q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f93681r;

    /* renamed from: s, reason: collision with root package name */
    public int f93682s;

    /* renamed from: t, reason: collision with root package name */
    public byte[] f93683t;

    /* renamed from: u, reason: collision with root package name */
    public int f93684u;

    /* renamed from: v, reason: collision with root package name */
    public int f93685v;

    /* renamed from: w, reason: collision with root package name */
    public int f93686w;

    /* renamed from: z, reason: collision with root package name */
    public int f93689z;

    /* renamed from: x, reason: collision with root package name */
    public String f93687x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f93688y = "";
    public boolean B = false;
    public final Runnable H = new e1(this);
    public boolean I = true;

    public static void K6(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        exdeviceConnectWifiUI.B = true;
        exdeviceConnectWifiUI.A = System.currentTimeMillis();
        exdeviceConnectWifiUI.R6(3);
        String strO6 = exdeviceConnectWifiUI.O6();
        String str = exdeviceConnectWifiUI.f93678o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "do start AirKiss, ssid(%s).", str);
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectWifiUI", "ssid is invalid", null);
            co.a.makeText(exdeviceConnectWifiUI.getContext(), "SSID is invalid", 0).show();
        } else {
            exdeviceConnectWifiUI.S6(s1.SETTING);
            ((rd5.t0) rd5.t0.f344539d).g(new v0(exdeviceConnectWifiUI, strO6, str));
        }
    }

    public final void L6(boolean z16, boolean z17, boolean z18) {
        View view = this.f93671e;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceConnectWifiUI", "changeUiStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceConnectWifiUI", "changeUiStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z17) {
            runOnUiThread(new a1(this));
        } else {
            runOnUiThread(new b1(this));
            if (this.G.isHeld()) {
                this.G.release();
            }
        }
        if (z18) {
            co.a.makeText(getContext(), R.string.c2z, 0).show();
        }
    }

    public final void M6() {
        rv1.a aVar = this.f93679p;
        aVar.f349732f = "";
        aVar.f349731e = "";
        String str = this.f93678o;
        rv1.a aVarN6 = N6(this.f93682s, str);
        if (aVarN6 == null || x8.K0(str)) {
            return;
        }
        if (x8.K0(aVarN6.f349732f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "Do not have a local password to fill for the current wifi.", null);
            this.C.f349733d.remove(aVarN6);
            this.f93680q = true;
            return;
        }
        rv1.a aVar2 = this.f93679p;
        m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
        String str2 = aVarN6.f349732f;
        String strA = r1.a(this.f93682s, aVarN6.f349731e);
        ((l90.e) hVar).getClass();
        aVar2.f349732f = qi1.c.h(str2, strA);
        this.f93679p.f349731e = aVarN6.f349731e;
        com.tencent.mm.sdk.platformtools.x3.h(this.H);
    }

    public final rv1.a N6(int i16, String str) {
        if (x8.K0(str) || this.C == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "ssid or wifiInfoList is null or nil.", null);
            return null;
        }
        int i17 = 0;
        while (i17 < this.C.f349733d.size()) {
            rv1.a aVar = (rv1.a) this.C.f349733d.get(i17);
            if (aVar == null) {
                this.C.f349733d.remove(i17);
                this.f93680q = true;
                i17--;
            } else if (aVar.f349730d == i16 && str.equals(aVar.f349731e)) {
                return aVar;
            }
            i17++;
        }
        return null;
    }

    public final String O6() {
        if (this.f93674h.getText() != null) {
            return this.f93674h.getText().toString();
        }
        return null;
    }

    public final void P6() {
        Intent intent = new Intent();
        intent.putExtra("device_scan_mode", getIntent().getStringExtra("device_scan_mode"));
        intent.putExtra("device_scan_conn_proto", getIntent().getStringExtra("device_scan_conn_proto"));
        intent.putExtra(TPDownloadProxyEnum.USER_DEVICE_ID, getIntent().getStringExtra(TPDownloadProxyEnum.USER_DEVICE_ID));
        intent.putExtra("device_type", getIntent().getStringExtra("device_type"));
        intent.putExtra("device_title", getIntent().getStringExtra("device_title"));
        intent.putExtra("device_desc", getIntent().getStringExtra("device_desc"));
        intent.putExtra("device_icon_url", getIntent().getStringExtra("device_icon_url"));
        intent.putExtra("device_category_id", getIntent().getStringExtra("device_category_id"));
        intent.putExtra("device_brand_name", getIntent().getStringExtra("device_brand_name"));
        intent.putExtra("bind_ticket", getIntent().getStringExtra("bind_ticket"));
        oq4.l.j(getContext(), "exdevice", ".ui.ExdeviceBindDeviceUI", intent, null);
    }

    public final void Q6(boolean z16) {
        s1 s1Var = z16 ? s1.NORMAL : this.D;
        if (com.tencent.mm.sdk.platformtools.w4.i(this) != 0) {
            s1Var = s1.NO_WIFI_CONNECTED;
        } else {
            String strE = com.tencent.mm.sdk.platformtools.v0.f182545a.e(false);
            this.f93678o = strE;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "Get SSID(%s)", strE);
            if (x8.K0(this.f93678o)) {
                this.f93672f.setText("");
            } else {
                this.f93672f.setText(this.f93678o);
            }
        }
        S6(s1Var);
    }

    public final void R6(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13503, Integer.valueOf(i16), Integer.valueOf(this.f93686w), Long.valueOf(i16 == 4 ? System.currentTimeMillis() - this.A : 0L), this.f93687x, this.f93688y, Integer.valueOf(this.f93689z));
    }

    public synchronized void S6(s1 s1Var) {
        if (s1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectWifiUI", "Status is null.", null);
            return;
        }
        this.D = s1Var;
        int iOrdinal = s1Var.ordinal();
        if (iOrdinal == 0) {
            L6(true, false, false);
        } else if (iOrdinal == 1) {
            L6(false, false, false);
        } else if (iOrdinal == 2) {
            L6(true, true, false);
        } else if (iOrdinal == 3) {
            R6(4);
            L6(true, false, true);
            this.f93681r = true;
            setResult(-1);
            rg0.j1.e().j(new y0(this));
            if (getIntent().getBooleanExtra("jumpToBindDevice", false)) {
                P6();
            }
            finish();
        } else if (iOrdinal == 4) {
            R6(5);
            this.f93681r = true;
            setResult(1);
            finish();
        }
        if (s1Var != s1.NORMAL) {
            this.f93674h.clearFocus();
            hideVKB();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9n;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.c2x);
        setBackBtn(new m1(this));
        this.f93671e = findViewById(R.id.mn8);
        this.f93672f = (TextView) findViewById(R.id.k3h);
        this.f93673g = findViewById(R.id.f39669s3);
        this.f93674h = (EditText) findViewById(R.id.kpu);
        this.f93675i = findViewById(R.id.f40510ca0);
        this.f93676m = new n1(this);
        this.f93671e.setOnTouchListener(new o1(this));
        this.f93675i.setOnClickListener(new p1(this));
        this.f93674h.setTransformationMethod(new PasswordTransformationMethod());
        this.f93674h.addTextChangedListener(this.f93676m);
        this.f93674h.setOnEditorActionListener(new q1(this));
        this.f93674h.setOnKeyListener(new u0(this));
        this.f93674h.requestFocus();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.ui.ExdeviceConnectWifiUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.B) {
            R6(2);
        }
        com.tencent.mm.plugin.exdevice.model.c2.a().d(0, this.F);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 77 && iArr.length > 0 && iArr[0] == -1) {
            this.I = false;
            tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new c1(this), new d1(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Q6(false);
        rg0.j1.n().a(this.E);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        rg0.j1.n().d(this.E);
    }
}
