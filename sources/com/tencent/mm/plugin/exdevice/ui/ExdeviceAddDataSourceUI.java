package com.tencent.mm.plugin.exdevice.ui;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTConnectDeviceEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.lj5;
import wq4.oh5;
import wq4.qg;
import wq4.tl3;

/* loaded from: classes10.dex */
public class ExdeviceAddDataSourceUI extends MMActivity implements com.tencent.mm.plugin.exdevice.model.m0, com.tencent.mm.modelbase.u0 {

    /* renamed from: t */
    public static final /* synthetic */ int f93619t = 0;

    /* renamed from: e */
    public ListView f93620e;

    /* renamed from: f */
    public t f93621f;

    /* renamed from: g */
    public List f93622g;

    /* renamed from: h */
    public TextView f93623h;

    /* renamed from: i */
    public TextView f93624i;

    /* renamed from: m */
    public TextView f93625m;

    /* renamed from: n */
    public View f93626n;

    /* renamed from: o */
    public RelativeLayout f93627o;

    /* renamed from: q */
    public com.tencent.mm.ui.widget.dialog.r3 f93629q;

    /* renamed from: r */
    public com.tencent.mm.plugin.exdevice.model.e2 f93630r;

    /* renamed from: p */
    public boolean f93628p = false;

    /* renamed from: s */
    public final BroadcastReceiver f93631s = new i(this);

    public final void K6(int i16) {
        if (i16 == 1) {
            this.f93627o.setVisibility(8);
            this.f93624i.setText(R.string.c2j);
            this.f93625m.setText(R.string.c28);
            return;
        }
        if (i16 == 2) {
            this.f93627o.setVisibility(8);
            this.f93624i.setText(R.string.c2h);
            this.f93625m.setText("");
            return;
        }
        if (i16 != 3) {
            if (i16 != 4) {
                return;
            }
            this.f93627o.setVisibility(8);
            this.f93624i.setText(R.string.c2j);
            this.f93625m.setText(R.string.c3j);
            return;
        }
        this.f93627o.setVisibility(0);
        View view = this.f93626n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI", "switchUiState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI", "switchUiState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean L6(String str, boolean z16) {
        ExDeviceSimpleBTConnectDeviceEvent exDeviceSimpleBTConnectDeviceEvent = new ExDeviceSimpleBTConnectDeviceEvent();
        dl.h7 h7Var = exDeviceSimpleBTConnectDeviceEvent.f51519g;
        h7Var.f212999a = str;
        h7Var.f213000b = z16;
        if (exDeviceSimpleBTConnectDeviceEvent.e()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "connect failed, mac(%s).", str);
        return false;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void W0(String str, int i16, long j16) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceAddDataSourceUI", "onConnectStateChanged, mac is null or nil.", null);
            return;
        }
        u uVarA = this.f93621f.a(str);
        if (uVarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExdeviceAddDataSourceUI", "onConnectStateChanged, info is null.(%s)", str);
            return;
        }
        v vVar = uVarA.f94140e;
        v vVar2 = v.ADDING;
        v vVar3 = v.NORMAL;
        if (vVar == vVar2 && i16 == 4) {
            uVarA.f94140e = vVar3;
            runOnUiThread(new a(this));
            runOnUiThread(new q(this, uVarA));
        } else if (i16 == 2) {
            if (vVar == vVar2) {
                uVarA.f94140e = v.ADDED;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Bind Hard device, mac(%s), name(%s)", uVarA.f94137b, uVarA.f94136a);
                String str2 = uVarA.f94138c;
                if (str2 != null) {
                    this.f93630r = new com.tencent.mm.plugin.exdevice.model.e2(str2, 0);
                    rg0.j1.n().f345592b.g(this.f93630r);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "try to disconnect, mac : %s.", str);
                L6(str, false);
            }
        } else if (i16 == 1 || i16 == 2) {
            return;
        } else {
            uVarA.f94140e = vVar3;
        }
        runOnUiThread(new r(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f93620e = (ListView) findViewById(R.id.i3y);
        View viewInflate = View.inflate(this, R.layout.a9g, null);
        this.f93627o = (RelativeLayout) findViewById(R.id.md9);
        this.f93626n = View.inflate(this, R.layout.a9f, null);
        this.f93623h = (TextView) findViewById(R.id.m__);
        this.f93624i = (TextView) findViewById(R.id.dh_);
        this.f93625m = (TextView) findViewById(R.id.dha);
        String string = getString(R.string.c4p);
        String string2 = getString(R.string.c2r);
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(new ForegroundColorSpan(R.color.vo), string.length(), string.length() + string2.length(), 33);
        spannableString.setSpan(new j(this), string.length(), string.length() + string2.length(), 33);
        this.f93623h.setMovementMethod(LinkMovementMethod.getInstance());
        this.f93623h.setText(spannableString);
        this.f93620e.addHeaderView(viewInflate, null, false);
        this.f93620e.addFooterView(this.f93626n, null, false);
        t tVar = new t();
        this.f93621f = tVar;
        this.f93620e.setAdapter((ListAdapter) tVar);
        this.f93620e.setOnItemClickListener(new k(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new d(this));
        setMMTitle(R.string.c22);
        if (eo.h.c(23)) {
            String str = Build.VERSION.RELEASE;
            if (!str.equalsIgnoreCase("6.0") && !str.equalsIgnoreCase("6.0.0")) {
                this.f93628p = true;
            }
        }
        this.f93622g = new LinkedList();
        initView();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.MODE_CHANGED");
        getContext().registerReceiver(this.f93631s, intentFilter);
        rg0.j1.n().f345592b.a(536, this);
        rg0.j1.n().f345592b.a(1706, this);
        LinkedList linkedList = (LinkedList) com.tencent.mm.plugin.exdevice.model.l3.ga().f93467a;
        if (!linkedList.contains(this)) {
            linkedList.add(this);
        }
        if (!ej1.a.d(getContext())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "now sdk version not support ble device : %d", Integer.valueOf(Build.VERSION.SDK_INT));
            K6(2);
            return;
        }
        if (!ej1.a.e()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Bluetooth is not open, Just leave", null);
            K6(1);
            return;
        }
        if (this.f93628p && !com.tencent.mm.sdk.platformtools.l2.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Android 6.0.1, gps not open", null);
            K6(4);
        } else if (!ej1.a.a() && Build.VERSION.SDK_INT >= 31) {
            s3.h.d(this, new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"}, 144);
        } else {
            try {
                com.tencent.mm.plugin.exdevice.model.l3.ga().f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.e().j(new l(this));
        rg0.j1.n().f345592b.s(536, this);
        rg0.j1.n().f345592b.s(1706, this);
        getContext().unregisterReceiver(this.f93631s);
        ((LinkedList) com.tencent.mm.plugin.exdevice.model.l3.ga().f93467a).remove(this);
        com.tencent.mm.plugin.exdevice.model.l3.ma().e();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d]", Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]));
        if (i16 == 144 && iArr[0] == 0) {
            ((rd5.t0) rd5.t0.f344539d).B(new ExdeviceAddDataSourceUI$$a());
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "errType(%d), errCode(%d), errMsg(%s).", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceAddDataSourceUI", "netscene is null.", null);
            return;
        }
        if (n1Var.getType() == 536) {
            runOnUiThread(new a(this));
            this.f93630r = null;
            com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.plugin.exdevice.model.e2) n1Var).f93338e;
            qg qgVar = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (qg) fVar;
            if (i16 == 0 && i17 == 0) {
                Intent intent = new Intent();
                intent.putExtra("device_mac", ew1.i.h(ew1.i.k(qgVar.f408250e.f411717f)));
                L6(ew1.i.k(qgVar.f408250e.f411717f), false);
                setResult(-1, intent);
                finish();
                return;
            }
            u uVarA = this.f93621f.a(ew1.i.k(qgVar.f408250e.f411717f));
            if (uVarA != null) {
                uVarA.f94140e = v.NORMAL;
                L6(uVarA.f94137b, false);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceAddDataSourceUI", "doScene failed.", null);
            return;
        }
        if (n1Var.getType() == 1706) {
            lj5 lj5Var = (lj5) ((com.tencent.mm.plugin.exdevice.model.m2) n1Var).f93449e.f66621b.f66604a;
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceAddDataSourceUI", "NetSceneSearchBLEHardDevice onSceneEnd, errType(%d) errCode(%d) errMsg(%s).", Integer.valueOf(i16), Integer.valueOf(i17), str);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "HardDeviceAttr_bleSimpleProtol(%d)", Long.valueOf(lj5Var.f404108e.f411732x));
            if (0 != (lj5Var.f404108e.f411732x & 1)) {
                zv1.c cVarYa = com.tencent.mm.plugin.exdevice.model.l3.ya();
                tl3 tl3Var = lj5Var.f404107d;
                if (cVarYa.S0(tl3Var.f410857e, tl3Var.f410856d) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "(%s)has been bound.", lj5Var.f404108e.f411717f);
                    return;
                }
                u uVar = new u(null);
                oh5 oh5Var = lj5Var.f404110g.f411508e;
                uVar.f94136a = oh5Var == null ? "" : yy0.j1.g(oh5Var);
                uVar.f94137b = ew1.i.k(lj5Var.f404108e.f411717f);
                uVar.f94138c = lj5Var.f404109f;
                uVar.f94139d = lj5Var.f404108e.f411725q;
                ((LinkedList) this.f93622g).add(uVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Add device, mac(%s), name(%s)", uVar.f94137b, uVar.f94136a);
                runOnUiThread(new m(this));
            }
        }
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void s1(String str, byte[] bArr, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void y3(String str, String str2, boolean z16) {
        if (z16) {
            runOnUiThread(new n(this));
        }
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceAddDataSourceUI", "onScanResult failed, broadcastName(%s), mac(%s), isCompleted(%b).", str, str2, Boolean.valueOf(z16));
            return;
        }
        int i16 = 0;
        while (i16 < this.f93622g.size()) {
            u uVar = (u) this.f93622g.get(i16);
            if (uVar == null || x8.K0(uVar.f94137b)) {
                this.f93622g.remove(i16);
                i16--;
            } else if (uVar.f94137b.equalsIgnoreCase(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "the device(%s) has added into the list before.", str2);
                return;
            }
            i16++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "SearchBLEHardDevice doScene result(%s), mac(%s)", Boolean.valueOf(rg0.j1.n().f345592b.h(new com.tencent.mm.plugin.exdevice.model.m2(str2.replaceAll(":", ""), null, null), 0)), str2);
    }
}
