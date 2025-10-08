package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateCountryCodeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import nt0.n8;
import wq4.k25;

@tw4.a(3)
/* loaded from: classes10.dex */
public class IPCallDialUI extends MMActivity implements n, com.tencent.mm.modelbase.u0 {
    public yy2.c A;

    /* renamed from: e */
    public DialPad f134119e;

    /* renamed from: f */
    public TextView f134120f;

    /* renamed from: g */
    public View f134121g;

    /* renamed from: h */
    public EditText f134122h;

    /* renamed from: i */
    public View f134123i;

    /* renamed from: m */
    public TextView f134124m;

    /* renamed from: n */
    public ImageButton f134125n;

    /* renamed from: o */
    public TextView f134126o;

    /* renamed from: p */
    public o f134127p;

    /* renamed from: q */
    public String f134128q;

    /* renamed from: r */
    public String f134129r;

    /* renamed from: s */
    public String f134130s;

    /* renamed from: t */
    public String f134131t;

    /* renamed from: u */
    public String f134132u;

    /* renamed from: y */
    public LinkedList f134136y;

    /* renamed from: z */
    public yy2.b f134137z;

    /* renamed from: v */
    public int f134133v = 0;

    /* renamed from: w */
    public int f134134w = 0;

    /* renamed from: x */
    public int f134135x = -1;
    public final IListener B = new IListener<UpdateCountryCodeEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.ipcall.ui.IPCallDialUI.2
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -53647664;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            UpdateCountryCodeEvent updateCountryCodeEvent = (UpdateCountryCodeEvent) iEvent;
            if (!(updateCountryCodeEvent instanceof UpdateCountryCodeEvent)) {
                return false;
            }
            updateCountryCodeEvent.f52253g.getClass();
            IPCallDialUI iPCallDialUI = IPCallDialUI.this;
            if (iPCallDialUI.f134127p == null || x8.K0(null)) {
                return false;
            }
            iPCallDialUI.f134127p.c(null);
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.ipcall.ui.IPCallDialUI$2 */
    public class AnonymousClass2 extends IListener<UpdateCountryCodeEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -53647664;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            UpdateCountryCodeEvent updateCountryCodeEvent = (UpdateCountryCodeEvent) iEvent;
            if (!(updateCountryCodeEvent instanceof UpdateCountryCodeEvent)) {
                return false;
            }
            updateCountryCodeEvent.f52253g.getClass();
            IPCallDialUI iPCallDialUI = IPCallDialUI.this;
            if (iPCallDialUI.f134127p == null || x8.K0(null)) {
                return false;
            }
            iPCallDialUI.f134127p.c(null);
            return false;
        }
    }

    public final void K6() {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.RECORD_AUDIO", 80, null, null);
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "summerper checkPermission checkMicrophone[%b],stack[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4());
        if (zA) {
            setMMTitle(R.string.g3l);
            setVolumeControlStream(1);
            this.f134119e = (DialPad) findViewById(R.id.cyt);
            this.f134120f = (TextView) findViewById(R.id.ck0);
            this.f134121g = findViewById(R.id.cjy);
            this.f134122h = (EditText) findViewById(R.id.kuz);
            this.f134123i = findViewById(R.id.kuy);
            this.f134124m = (TextView) findViewById(R.id.cyx);
            this.f134125n = (ImageButton) findViewById(R.id.cyd);
            this.f134126o = (TextView) findViewById(R.id.ck2);
            o oVar = new o(this, this.f134122h, this.f134120f, this.f134123i, this.f134119e, this.f134125n, this.f134124m, this.f134121g, this.f134126o, (TextView) findViewById(R.id.cyg));
            this.f134127p = oVar;
            oVar.f134474a = this;
            if (!x8.K0(this.f134129r)) {
                this.f134127p.e(this.f134129r, -1);
            }
            if (!x8.K0(this.f134131t)) {
                this.f134127p.c(this.f134131t);
            }
            if (!x8.K0(this.f134129r) && !x8.K0(this.f134131t)) {
                this.f134127p.b();
            }
            this.f134127p.d(this.f134136y);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blr;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        o oVar = this.f134127p;
        oVar.getClass();
        if (i16 != 100 || i17 != 100) {
            if (i16 == 1001 && i17 == -1) {
                intent.getBooleanExtra("IPCallTalkUI_TalkIsOverdue", false);
                MMActivity mMActivity = oVar.f134482i;
                mMActivity.setResult(-1, intent);
                mMActivity.finish();
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("country_name");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("couttry_code");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (x8.K0(stringExtra2) || x8.K0(stringExtra)) {
            return;
        }
        oVar.f134484k = stringExtra;
        String strConcat = "+".concat(stringExtra2);
        oVar.f134485l = strConcat;
        oVar.f134475b.setText(strConcat);
        String strA = oVar.a(stringExtra2.replace("+", ""), oVar.f134486m);
        oVar.f134486m = strA;
        oVar.e(strA, -1);
        oVar.f134491r = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        this.B.alive();
        n8.e().a(807, this);
        n8.e().a(746, this);
        getWindow().addFlags(131072);
        setBackBtn(new q1(this), R.raw.actionbar_quit_webview_icon);
        this.f134128q = getIntent().getStringExtra("IPCallTalkUI_nickname");
        this.f134129r = getIntent().getStringExtra("IPCallTalkUI_phoneNumber");
        this.f134130s = getIntent().getStringExtra("IPCallTalkUI_contactId");
        this.f134131t = getIntent().getStringExtra("IPCallTalkUI_countryCode");
        this.f134132u = getIntent().getStringExtra("IPCallTalkUI_toWechatUsername");
        int intExtra = getIntent().getIntExtra("IPCallTalkUI_dialScene", 0);
        this.f134133v = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "onCreate nickName:%s, phoneNumber:%s, contactId:%s, countryCode:%s, toUserName:%s, dialScene:%d", this.f134128q, this.f134129r, this.f134130s, this.f134131t, this.f134132u, Integer.valueOf(intExtra));
        if (!x8.K0(this.f134129r)) {
            this.f134129r = cz2.f.i(this.f134129r);
        }
        if (x8.K0(this.f134131t)) {
            if (!cz2.c.m(this.f134129r)) {
                this.f134131t = cz2.f.f();
            } else {
                if (!x8.K0(cz2.c.a(this.f134129r))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "country code exist, directly go to talk ui.", null);
                    this.f134134w = 4;
                    Intent intent = new Intent(this, (Class<?>) IPCallTalkUI.class);
                    intent.putExtra("IPCallTalkUI_contactId", this.f134130s);
                    intent.putExtra("IPCallTalkUI_countryCode", this.f134131t);
                    intent.putExtra("IPCallTalkUI_nickname", this.f134128q);
                    intent.putExtra("IPCallTalkUI_phoneNumber", this.f134129r);
                    intent.putExtra("IPCallTalkUI_dialScene", this.f134133v);
                    intent.putExtra("IPCallTalkUI_countryType", this.f134134w);
                    startActivityForResult(intent, 1001);
                    finish();
                    return;
                }
                this.f134129r = cz2.c.o(this.f134129r);
                this.f134131t = cz2.f.f();
            }
        }
        if (this.f134133v != 1) {
            this.f134135x = 0;
            this.f134134w = 3;
            this.f134137z = new yy2.b(this.f134129r, this.f134131t, "", x8.c0(this), this.f134133v);
            n8.e().g(this.f134137z);
        } else {
            this.f134135x = -1;
            this.f134134w = 4;
        }
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o oVar = this.f134127p;
        if (oVar != null) {
            oVar.f134474a = null;
        }
        this.B.dead();
        n8.e().s(807, this);
        n8.e().s(746, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 80) {
            return;
        }
        if (iArr[0] == 0) {
            K6();
        } else {
            tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new r1(this), new s1(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        yy2.b bVar;
        int i18;
        if (!(n1Var instanceof yy2.b)) {
            if (n1Var instanceof yy2.c) {
                if (i16 == 0 && i17 == 0) {
                    this.f134136y = ((yy2.c) n1Var).f440534e.f411630e;
                } else {
                    this.f134136y = null;
                }
                o oVar = this.f134127p;
                if (oVar != null) {
                    oVar.d(this.f134136y);
                    return;
                }
                return;
            }
            return;
        }
        if (i16 == 0 && i17 == 0 && n1Var == (bVar = this.f134137z)) {
            k25 k25Var = bVar.f440531e;
            if (k25Var != null) {
                Integer numValueOf = Integer.valueOf(k25Var.f402837f);
                k25 k25Var2 = this.f134137z.f440531e;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "Response Result:%d,PureNumber:%s,CountryCode:%s", numValueOf, k25Var2.f402835d, k25Var2.f402836e);
            }
            if (this.f134135x == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "NetSceneIPCallCheckNumber onSceneEnd, mCheckNumberStatus = userModify, ignore", null);
                return;
            }
            boolean z16 = true;
            this.f134135x = 1;
            this.f134134w = 1;
            k25 k25Var3 = this.f134137z.f440531e;
            if (k25Var3 != null && k25Var3.f402837f == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "check error show error dialog", null);
                return;
            }
            if (k25Var3 == null || ((i18 = k25Var3.f402837f) != 1 && i18 != 0)) {
                z16 = false;
            }
            if (z16) {
                if (k25Var3 == null || x8.K0(k25Var3.f402836e)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "response country code is empty, ignore", null);
                } else if (this.f134127p != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "response country code:%s, old country code:%s", this.f134137z.f440531e.f402836e, this.f134131t);
                    String str2 = this.f134137z.f440531e.f402836e;
                    this.f134131t = str2;
                    this.f134127p.c(str2);
                }
            }
            k25 k25Var4 = this.f134137z.f440531e;
            if (k25Var4 == null || x8.K0(k25Var4.f402835d) || this.f134127p == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "response number:%s, old number:%s", this.f134137z.f440531e.f402835d, this.f134129r);
            String str3 = this.f134137z.f440531e.f402835d;
            this.f134129r = str3;
            this.f134127p.e(str3, -1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.A = new yy2.c();
        n8.e().g(this.A);
    }
}
