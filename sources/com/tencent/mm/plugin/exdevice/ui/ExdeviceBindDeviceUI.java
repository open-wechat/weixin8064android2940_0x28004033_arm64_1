package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ExdeviceBindDeviceUI extends MMActivity implements com.tencent.mm.plugin.exdevice.model.m0, com.tencent.mm.modelbase.u0 {

    /* renamed from: z */
    public static final /* synthetic */ int f93651z = 0;

    /* renamed from: e */
    public ListView f93652e;

    /* renamed from: f */
    public o0 f93653f;

    /* renamed from: g */
    public View f93654g;

    /* renamed from: h */
    public TextView f93655h;

    /* renamed from: i */
    public TextView f93656i;

    /* renamed from: m */
    public ImageView f93657m;

    /* renamed from: n */
    public ScrollView f93658n;

    /* renamed from: o */
    public TextView f93659o;

    /* renamed from: p */
    public TextView f93660p;

    /* renamed from: q */
    public View f93661q;

    /* renamed from: r */
    public s0 f93662r;

    /* renamed from: s */
    public String f93663s;

    /* renamed from: t */
    public String f93664t;

    /* renamed from: u */
    public com.tencent.mm.plugin.exdevice.model.b2 f93665u;

    /* renamed from: v */
    public com.tencent.mm.plugin.exdevice.model.b2 f93666v;

    /* renamed from: w */
    public boolean f93667w = false;

    /* renamed from: x */
    public boolean f93668x = false;

    /* renamed from: y */
    public boolean f93669y = false;

    public void K6(t0 t0Var) {
        if (this.f93653f.a(t0Var.b()) >= 0) {
            return;
        }
        t0Var.a();
        o0 o0Var = this.f93653f;
        o0Var.getClass();
        if (!(o0Var.a(t0Var.b()) >= 0)) {
            t0Var.f94119a = o0Var.c(t0Var);
            ((ArrayList) o0Var.f94050d).add(t0Var);
        }
        this.f93653f.notifyDataSetChanged();
        p0 p0Var = t0Var.f94120b;
        if (p0Var == p0.CONNECT_PROTO_TYPE_BLUE) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "NetSceneSearchBLEHardDevice doScene, mac(%s), brandName(%s),categoryId(%s)", t0Var.f94121c.f94081b, this.f93664t, this.f93663s);
            rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.exdevice.model.m2(t0Var.f94121c.f94081b, this.f93664t, this.f93663s));
        } else {
            if (p0Var != p0.CONNECT_PROTO_TYPE_WIFI) {
                nh5.a.g(null, false);
                return;
            }
            r0 r0Var = t0Var.f94122d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "NetSceneSearchWiFiHardDevice doScene, deviceType(%s), deviceId(%s)", r0Var.f94091a, r0Var.f94092b);
            com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
            r0 r0Var2 = t0Var.f94122d;
            s1Var.g(new com.tencent.mm.plugin.exdevice.model.o2(r0Var2.f94091a, r0Var2.f94092b, t0Var.f94127i));
        }
    }

    public final void L6(int i16) {
        if (i16 == 0) {
            String string = getString(R.string.c2_);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(R.color.vo), 0, string.length(), 33);
            spannableString.setSpan(new l0(this), 0, string.length(), 33);
            this.f93656i.setMovementMethod(LinkMovementMethod.getInstance());
            this.f93656i.setText(spannableString);
        } else if (i16 == 1) {
            String string2 = getString(R.string.c2c);
            String string3 = getString(R.string.c2x);
            SpannableString spannableString2 = new SpannableString(string2 + string3);
            spannableString2.setSpan(new ForegroundColorSpan(R.color.vo), string2.length(), string2.length() + string3.length(), 33);
            spannableString2.setSpan(new c0(this), string2.length(), string2.length() + string3.length(), 33);
            this.f93656i.setMovementMethod(LinkMovementMethod.getInstance());
            this.f93656i.setText(spannableString2);
        } else if (i16 == 2) {
            String string4 = getString(R.string.c2b);
            String string5 = getString(R.string.c2a);
            SpannableString spannableString3 = new SpannableString(string4 + string5);
            spannableString3.setSpan(new ForegroundColorSpan(R.color.vo), string4.length(), string4.length() + string5.length(), 33);
            spannableString3.setSpan(new m0(this), string4.length(), string4.length() + string5.length(), 33);
            this.f93656i.setMovementMethod(LinkMovementMethod.getInstance());
            this.f93656i.setText(spannableString3);
        }
        if (i16 == 0 || i16 == 1 || i16 == 2 || i16 == 3) {
            this.f93657m.setImageResource(R.raw.bluetooth_logo);
            this.f93659o.setText(R.string.c2j);
            this.f93660p.setText(R.string.c28);
        } else if (i16 == 4) {
            this.f93657m.setImageResource(R.raw.bluetooth_logo);
            this.f93659o.setText(R.string.c2h);
            this.f93660p.setText("");
        } else if (i16 == 5) {
            this.f93657m.setImageResource(R.raw.wifi_logo);
            this.f93659o.setText(R.string.c2j);
            this.f93660p.setText(R.string.c2e);
        }
        if (i16 == 0 || i16 == 1 || i16 == 2) {
            View view = this.f93654g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceUI", "switchUiState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceUI", "switchUiState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f93652e.setVisibility(0);
            this.f93656i.setVisibility(0);
            this.f93657m.setVisibility(8);
            this.f93659o.setVisibility(8);
            this.f93660p.setVisibility(8);
            return;
        }
        if (i16 == 3 || i16 == 4 || i16 == 5) {
            this.f93658n.setVisibility(8);
            View view2 = this.f93654g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceUI", "switchUiState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceUI", "switchUiState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f93652e.setVisibility(8);
            this.f93656i.setVisibility(8);
            this.f93657m.setVisibility(0);
            this.f93659o.setVisibility(0);
            if (i16 == 4) {
                this.f93660p.setVisibility(8);
            } else {
                this.f93660p.setVisibility(0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void W0(String str, int i16, long j16) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9k;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f93652e = (ListView) findViewById(R.id.i3y);
        View viewInflate = View.inflate(this, R.layout.a9m, null);
        View viewInflate2 = View.inflate(this, R.layout.a_j, null);
        this.f93661q = viewInflate2;
        this.f93654g = viewInflate2.findViewById(R.id.mfu);
        this.f93655h = (TextView) this.f93661q.findViewById(R.id.o_y);
        this.f93656i = (TextView) findViewById(R.id.m__);
        this.f93657m = (ImageView) findViewById(R.id.ipj);
        this.f93659o = (TextView) findViewById(R.id.dh_);
        this.f93660p = (TextView) findViewById(R.id.dha);
        this.f93658n = (ScrollView) findViewById(R.id.cwq);
        this.f93652e.addHeaderView(viewInflate, null, false);
        this.f93652e.addFooterView(this.f93661q, null, false);
        o0 o0Var = new o0(this.f93664t, this.f93662r, this.f93663s);
        this.f93653f = o0Var;
        this.f93652e.setAdapter((ListAdapter) o0Var);
        this.f93652e.setOnItemClickListener(new h0(this));
        if (this.f93668x && !this.f93667w) {
            if (!ej1.a.d(getContext())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "now sdk version not support ble device : %d", Integer.valueOf(Build.VERSION.SDK_INT));
                L6(4);
                return;
            } else if (!ej1.a.e()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "Bluetooth is not open, Just leave", null);
                L6(3);
                return;
            }
        }
        if (!this.f93668x && this.f93667w && !com.tencent.mm.sdk.platformtools.w4.y(getContext())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "wifi is not open, Just leave", null);
            L6(5);
            return;
        }
        s0 s0Var = this.f93662r;
        if (s0Var == s0.SCAN_MY_DEVICE) {
            L6(0);
            return;
        }
        if (s0Var != s0.SCAN_CATALOG) {
            if (s0Var == s0.SCAN_ALL) {
                nh5.a.g(null, false);
                return;
            } else {
                nh5.a.g(null, false);
                return;
            }
        }
        boolean z16 = this.f93668x;
        if (z16 && this.f93667w) {
            nh5.a.g(null, false);
            L6(1);
        } else if (z16) {
            L6(2);
        } else if (this.f93667w) {
            L6(1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        o0 o0Var = this.f93653f;
        int i18 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) o0Var.f94050d;
            if (i18 >= arrayList.size()) {
                this.f93653f.notifyDataSetChanged();
                return;
            } else {
                t0 t0Var = (t0) arrayList.get(i18);
                t0Var.f94119a = o0Var.c(t0Var);
                i18++;
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        setBackBtn(new d0(this));
        Intent intent = getIntent();
        this.f93663s = intent.getStringExtra("device_category_id");
        this.f93664t = intent.getStringExtra("device_brand_name");
        String stringExtra = intent.getStringExtra("device_type");
        if (stringExtra != null) {
            stringExtra.length();
        }
        String stringExtra2 = intent.getStringExtra("device_scan_conn_proto");
        String stringExtra3 = intent.getStringExtra("device_scan_mode");
        String stringExtra4 = intent.getStringExtra("device_title");
        if (x8.K0(stringExtra4)) {
            stringExtra4 = getContext().getString(R.string.c3_);
        }
        boolean zContains = stringExtra3.contains("SCAN_MY_DEVICE");
        s0 s0Var = s0.SCAN_CATALOG;
        s0 s0Var2 = s0.SCAN_MY_DEVICE;
        if (zContains) {
            this.f93662r = s0Var2;
            string = getContext().getString(R.string.c23);
        } else if (stringExtra3.compareTo("SCAN_CATALOG") == 0) {
            this.f93662r = s0Var;
            string = getContext().getString(R.string.c21);
        } else {
            nh5.a.g(null, false);
            string = "";
        }
        setMMTitle(string);
        s0 s0Var3 = this.f93662r;
        if (s0Var3 == s0Var) {
            this.f93667w = stringExtra2.contains("wifi");
            this.f93668x = stringExtra2.contains("blue");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "mIsScanWifi(%b), mIsScanBlue(%b)", Boolean.valueOf(this.f93667w), Boolean.valueOf(this.f93668x));
        } else if (s0Var3 == s0Var2) {
            this.f93668x = true;
            this.f93667w = true;
        }
        this.f93665u = new f0(this);
        this.f93666v = new g0(this);
        initView();
        this.f93655h.setText(getContext().getString(R.string.c4q, stringExtra4));
        rg0.j1.n().f345592b.a(1264, this);
        rg0.j1.n().f345592b.a(1706, this);
        rg0.j1.n().f345592b.a(1270, this);
        rg0.j1.n().f345592b.a(1719, this);
        if (this.f93668x) {
            LinkedList linkedList = (LinkedList) com.tencent.mm.plugin.exdevice.model.l3.ga().f93467a;
            if (!linkedList.contains(this)) {
                linkedList.add(this);
            }
        }
        if (this.f93667w) {
            com.tencent.mm.plugin.exdevice.model.c2.a().c(10, this.f93665u);
            com.tencent.mm.plugin.exdevice.model.c2.a().c(11, this.f93666v);
            Java2CExDevice.initWCLanDeviceLibV2();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f93667w) {
            rg0.j1.e().j(new i0(this));
            com.tencent.mm.plugin.exdevice.model.c2.a().d(10, this.f93665u);
            com.tencent.mm.plugin.exdevice.model.c2.a().d(11, this.f93666v);
        }
        if (this.f93668x) {
            ((LinkedList) com.tencent.mm.plugin.exdevice.model.l3.ga().f93467a).remove(this);
            com.tencent.mm.plugin.exdevice.model.l3.ma().e();
        }
        rg0.j1.n().f345592b.s(1264, this);
        rg0.j1.n().f345592b.s(1706, this);
        rg0.j1.n().f345592b.s(1270, this);
        rg0.j1.n().f345592b.s(1719, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "onPause stop scan.", null);
        if (this.f93667w) {
            Java2CExDevice.stopScanWCLanDeviceV2();
        }
        if (this.f93668x) {
            com.tencent.mm.plugin.exdevice.model.l3.ma().e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d]", Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]));
        if (i16 == 144 && iArr[0] == 0) {
            ((rd5.t0) rd5.t0.f344539d).B(new ExdeviceBindDeviceUI$$a());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "onResume start scan.", null);
        if (this.f93668x) {
            if (this.f93669y || ej1.a.a() || Build.VERSION.SDK_INT < 31) {
                com.tencent.mm.plugin.exdevice.model.l3.ga().f();
            } else {
                this.f93669y = true;
                s3.h.d(this, new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"}, 144);
            }
        }
        int i16 = 0;
        if (this.f93667w) {
            Java2CExDevice.startScanWCLanDeviceV2(new byte[0], 1000);
        }
        o0 o0Var = this.f93653f;
        while (true) {
            ArrayList arrayList = (ArrayList) o0Var.f94050d;
            if (i16 >= arrayList.size()) {
                this.f93653f.notifyDataSetChanged();
                return;
            } else {
                t0 t0Var = (t0) arrayList.get(i16);
                t0Var.f94119a = o0Var.c(t0Var);
                i16++;
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceBindDeviceUI", "onSceneEnd, errType(%d) errCode(%d) errMsg(%s).", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceBindDeviceUI", "onSceneEnd, scene is null.", null);
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new k0(this, i16, i17, str, n1Var));
        }
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void s1(String str, byte[] bArr, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void y3(String str, String str2, boolean z16) {
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceBindDeviceUI", "onScanResult failed, broadcastName(%s), mac(%s), isCompleted(%b).", str, str2, Boolean.valueOf(z16));
            return;
        }
        t0 t0Var = new t0(this, null);
        t0Var.f94120b = p0.CONNECT_PROTO_TYPE_BLUE;
        q0 q0Var = new q0(this, null);
        t0Var.f94121c = q0Var;
        q0Var.f94080a = str;
        q0Var.f94081b = ew1.i.g(ew1.i.h(str2));
        com.tencent.mm.sdk.platformtools.x3.h(new j0(this, t0Var));
    }
}
