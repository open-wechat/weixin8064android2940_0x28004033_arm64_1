package com.tencent.mm.plugin.webwx.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MsgSynchronizeStartEvent;
import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dl.yj;
import java.util.HashSet;
import nt0.n8;
import rg0.j1;
import tw4.e1;
import wq4.xi0;

@tw4.a(3)
/* loaded from: classes3.dex */
public class ExtDeviceWXLoginUI extends MMSecDataActivity implements u0 {

    /* renamed from: J */
    public static final /* synthetic */ int f177769J = 0;
    public RelativeLayout A;
    public CheckBox B;
    public RelativeLayout C;
    public CheckBox D;

    /* renamed from: i */
    public long f177774i;

    /* renamed from: m */
    public int f177775m;

    /* renamed from: p */
    public Button f177778p;

    /* renamed from: r */
    public TextView f177780r;

    /* renamed from: w */
    public String f177785w;

    /* renamed from: x */
    public TextView f177786x;

    /* renamed from: y */
    public TextView f177787y;

    /* renamed from: z */
    public TextView f177788z;

    /* renamed from: e */
    public int f177770e = 0;

    /* renamed from: f */
    public String f177771f = null;

    /* renamed from: g */
    public String f177772g = null;

    /* renamed from: h */
    public String f177773h = null;

    /* renamed from: n */
    public ProgressDialog f177776n = null;

    /* renamed from: o */
    public boolean f177777o = false;

    /* renamed from: q */
    public boolean f177779q = true;

    /* renamed from: s */
    public boolean f177781s = false;

    /* renamed from: t */
    public boolean f177782t = false;

    /* renamed from: u */
    public String f177783u = "";

    /* renamed from: v */
    public int f177784v = 0;
    public boolean E = false;
    public boolean F = false;
    public int G = 0;
    public String H = "";
    public final IListener I = new IListener<WebViewExWindowCloseEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.webwx.ui.ExtDeviceWXLoginUI.11
        public AnonymousClass11(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1684674094;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WebViewExWindowCloseEvent webViewExWindowCloseEvent = (WebViewExWindowCloseEvent) iEvent;
            if (webViewExWindowCloseEvent.f52330g.f213809a.equals("continue_login")) {
                m2.j("MicroMsg.ExtDeviceWXLoginUI", "continue login, only set isStartVerify false", null);
                ExtDeviceWXLoginUI.this.E = false;
            } else if (webViewExWindowCloseEvent.f52330g.f213809a.equals("cancel_login")) {
                m2.j("MicroMsg.ExtDeviceWXLoginUI", "cancel login, but do nothing", null);
            }
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.webwx.ui.ExtDeviceWXLoginUI$11 */
    public class AnonymousClass11 extends IListener<WebViewExWindowCloseEvent> {
        public AnonymousClass11(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1684674094;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WebViewExWindowCloseEvent webViewExWindowCloseEvent = (WebViewExWindowCloseEvent) iEvent;
            if (webViewExWindowCloseEvent.f52330g.f213809a.equals("continue_login")) {
                m2.j("MicroMsg.ExtDeviceWXLoginUI", "continue login, only set isStartVerify false", null);
                ExtDeviceWXLoginUI.this.E = false;
            } else if (webViewExWindowCloseEvent.f52330g.f213809a.equals("cancel_login")) {
                m2.j("MicroMsg.ExtDeviceWXLoginUI", "cancel login, but do nothing", null);
            }
            return false;
        }
    }

    public final boolean L6() {
        n8.e().g(new wk4.l0(this.f177771f));
        this.E = false;
        return true;
    }

    public final boolean M6(boolean z16, boolean z17) {
        m2.j("MicroMsg.ExtDeviceWXLoginUI", "doDeviceWXLogin synchronize:%s, autoLogin:%s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        wk4.n0 n0Var = new wk4.n0(this.f177771f, this.f177773h, z16, z17);
        n8.e().g(n0Var);
        this.f177776n = e1.P(getContext(), null, getString(R.string.ggc), true, true, new a(this, n0Var));
        return true;
    }

    public final void N6() {
        int i16 = this.f177770e;
        if (i16 != 0) {
            if (i16 == -2) {
                Intent intent = new Intent();
                intent.putExtra("BaseScanUI_select_scan_mode", 1);
                intent.putExtra("BaseScanUI_only_scan_qrcode_with_zbar", true);
                intent.putExtra("GetFriendQRCodeUI.INTENT_FROM_ACTIVITY", 2);
                intent.putExtra("from_album", false);
                intent.putExtra("show_intro", false);
                intent.setFlags(65536);
                oq4.l.j(this, "scanner", ".ui.BaseScanUI", intent, null);
                finish();
                return;
            }
            return;
        }
        boolean zIsChecked = this.B.isChecked();
        if (!this.f177781s) {
            M6(false, zIsChecked);
            return;
        }
        boolean zIsChecked2 = this.D.isChecked();
        this.f177782t = false;
        if (zIsChecked2) {
            n8.b().q().x(y2.USERINFO_MSG_SYNCHRONIZE_BOOLEAN, Boolean.TRUE);
        } else {
            r2 r2VarQ = n8.b().q();
            y2 y2Var = y2.USERINFO_MSG_SYNCHRONIZE_BOOLEAN;
            if (((Boolean) r2VarQ.m(y2Var, Boolean.TRUE)).booleanValue()) {
                this.f177782t = true;
            }
            n8.b().q().x(y2Var, Boolean.FALSE);
        }
        M6(this.f177781s && zIsChecked2, zIsChecked);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean O6(int r5, int r6, java.lang.String r7) {
        /*
            r4 = this;
            int r0 = is4.a.b(r4, r6)
            int r5 = r5 / r0
            android.widget.TextView r0 = r4.f177787y
            int r0 = r0.getMeasuredWidth()
            android.widget.TextView r1 = r4.f177788z
            int r1 = r1.getVisibility()
            r2 = 0
            if (r1 != 0) goto L2a
            android.widget.TextView r1 = r4.f177788z
            android.text.TextPaint r1 = r1.getPaint()
            float r1 = r1.measureText(r7)
            int r1 = (int) r1
            if (r0 <= 0) goto L2a
            int r3 = r1 / r0
            int r3 = r3 + r2
            int r1 = r1 % r0
            if (r1 <= 0) goto L2b
            int r3 = r3 + 1
            goto L2b
        L2a:
            r3 = r2
        L2b:
            android.widget.TextView r1 = r4.f177787y
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L49
            android.widget.TextView r1 = r4.f177787y
            android.text.TextPaint r1 = r1.getPaint()
            float r7 = r1.measureText(r7)
            int r7 = (int) r7
            if (r0 <= 0) goto L49
            int r1 = r7 / r0
            int r1 = r1 + r2
            int r7 = r7 % r0
            if (r7 <= 0) goto L4a
            int r1 = r1 + 1
            goto L4a
        L49:
            r1 = r2
        L4a:
            int r3 = r3 + r1
            if (r3 <= r5) goto L4e
            return r2
        L4e:
            int r5 = is4.a.b(r4, r6)
            android.widget.TextView r6 = r4.f177788z
            float r5 = (float) r5
            r6.setTextSize(r2, r5)
            android.widget.TextView r6 = r4.f177787y
            r6.setTextSize(r2, r5)
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webwx.ui.ExtDeviceWXLoginUI.O6(int, int, java.lang.String):boolean");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a43;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x01e4 A[PHI: r19
  0x01e4: PHI (r19v4 java.lang.Integer) = 
  (r19v3 java.lang.Integer)
  (r19v3 java.lang.Integer)
  (r19v3 java.lang.Integer)
  (r19v3 java.lang.Integer)
  (r19v3 java.lang.Integer)
  (r19v5 java.lang.Integer)
 binds: [B:161:0x01f3, B:162:0x01f5, B:163:0x01f7, B:165:0x01fb, B:159:0x01ef, B:153:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 1175
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webwx.ui.ExtDeviceWXLoginUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 60001) {
            if (intent != null) {
                Bundle bundleExtra = intent.getBundleExtra("result_data");
                if (i17 == -1 && bundleExtra != null) {
                    String string = bundleExtra.getString("go_next", "");
                    if (string.equals("continue_login")) {
                        m2.j("MicroMsg.ExtDeviceWXLoginUI", "continue login", null);
                        this.E = false;
                        N6();
                    } else if (string.equals("cancel_login")) {
                        m2.j("MicroMsg.ExtDeviceWXLoginUI", "cancel login", null);
                        L6();
                    }
                }
            }
            if (this.E) {
                m2.j("MicroMsg.ExtDeviceWXLoginUI", "do cancel for other scenes", null);
                L6();
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aao));
        initView();
        overridePendingTransition(R.anim.df, R.anim.p);
        this.I.alive();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.I.dead();
        super.onDestroy();
        n8.e().s(972, this);
        n8.e().s(973, this);
        if (this.f177779q) {
            j1.d().g(new wk4.l0(this.f177771f));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String str2;
        com.tencent.mm.protobuf.g gVar;
        ProgressDialog progressDialog = this.f177776n;
        String str3 = null;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f177776n = null;
        }
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.ExtDeviceWXLoginUI", "onSceneEnd type[%d], [%d, %d]", Integer.valueOf(n1Var.getType()), Integer.valueOf(i17), Integer.valueOf(i16));
            n8.e().s(972, this);
            if (n1Var.getType() == 972) {
                wk4.n0 n0Var = (wk4.n0) n1Var;
                boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_device_to_device_msg_sync, 1) == 1;
                if ((n0Var.f393234f || this.f177782t) && z16) {
                    com.tencent.mm.modelbase.o oVar = n0Var.f393233e;
                    xi0 xi0Var = (xi0) oVar.f66621b.f66604a;
                    byte[] bArrG = (xi0Var == null || (gVar = xi0Var.f414339d) == null) ? null : gVar.g();
                    MsgSynchronizeStartEvent msgSynchronizeStartEvent = new MsgSynchronizeStartEvent();
                    yj yjVar = msgSynchronizeStartEvent.f51847g;
                    yjVar.f214649a = bArrG;
                    yjVar.f214650b = this.G;
                    yjVar.f214651c = this.f177782t;
                    xi0 xi0Var2 = (xi0) oVar.f66621b.f66604a;
                    if (xi0Var2 != null && (str2 = xi0Var2.f414340e) != null) {
                        str3 = str2;
                    }
                    yjVar.f214652d = str3;
                    msgSynchronizeStartEvent.e();
                }
            } else {
                n1Var.getType();
            }
            this.f177770e = 0;
            this.f177779q = false;
            finish();
            return;
        }
        if (i17 == -1) {
            this.f177770e = -1;
        } else if (i17 == -2) {
            this.f177770e = -2;
        }
        if (!x8.K0(str)) {
            ((TextView) findViewById(R.id.nhp)).setVisibility(0);
            ((TextView) findViewById(R.id.nhp)).setText(str);
        }
        int i18 = this.f177770e;
        if (i18 == -1) {
            Button button = this.f177778p;
            if (button != null) {
                button.setEnabled(false);
            }
            TextView textView = this.f177787y;
            if (textView != null) {
                textView.setVisibility(0);
                this.f177787y.setText(R.string.maa);
            }
        } else if (i18 == -2) {
            Button button2 = this.f177778p;
            if (button2 != null) {
                button2.setEnabled(true);
                this.f177778p.setText(R.string.l7v);
            }
            TextView textView2 = this.f177787y;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.f177787y.setText(R.string.mab);
            }
            TextView textView3 = this.f177780r;
            if (textView3 != null) {
                textView3.setVisibility(4);
            }
        }
        m2.j("MicroMsg.ExtDeviceWXLoginUI", "[oneliang][onSceneEnd]errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(zk4.c.class);
    }
}
