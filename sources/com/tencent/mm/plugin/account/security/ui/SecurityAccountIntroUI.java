package com.tencent.mm.plugin.account.security.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import g01.d0;
import g01.e0;
import g01.f0;
import java.util.Map;
import l01.a;
import rg0.j1;
import rg0.m;

/* loaded from: classes7.dex */
public class SecurityAccountIntroUI extends MMWizardActivity implements u0 {

    /* renamed from: q, reason: collision with root package name */
    public static final String f68980q = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?lang=%s&t=w_unprotect&step=1&f=Android";

    /* renamed from: f, reason: collision with root package name */
    public String f68981f;

    /* renamed from: g, reason: collision with root package name */
    public String f68982g;

    /* renamed from: h, reason: collision with root package name */
    public String f68983h;

    /* renamed from: i, reason: collision with root package name */
    public String f68984i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f68985m = false;

    /* renamed from: n, reason: collision with root package name */
    public ProgressDialog f68986n = null;

    /* renamed from: o, reason: collision with root package name */
    public Button f68987o;

    /* renamed from: p, reason: collision with root package name */
    public String f68988p;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45448cj4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i86);
        findViewById(R.id.kju).setOnClickListener(new d0(this));
        if (!this.f68985m) {
            this.f68987o = (Button) findViewById(R.id.byy);
            if (!x8.K0(this.f68983h)) {
                this.f68987o.setText(this.f68983h);
            }
            this.f68987o.setVisibility(0);
            this.f68987o.setOnClickListener(new e0(this));
        }
        setBackBtn(new f0(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Map mapC;
        super.onCreate(bundle);
        this.f68981f = getIntent().getStringExtra("auth_ticket");
        this.f68982g = getIntent().getStringExtra("binded_mobile");
        this.f68985m = getIntent().getBooleanExtra("re_open_verify", false);
        String stringExtra = getIntent().getStringExtra("close_safe_device_style");
        m2.j("MicroMsg.SecurityAccountIntroUI", "summerphone authTicket[%s], showStyle[%s]", x8.G1(this.f68981f), stringExtra);
        if (!x8.K0(stringExtra) && (mapC = da.c(stringExtra, "wording", null)) != null) {
            this.f68983h = (String) mapC.get(".wording.title");
            String str = (String) mapC.get(".wording.url");
            this.f68984i = str;
            m2.j("MicroMsg.SecurityAccountIntroUI", "summerphone closeBtnText[%s], jumpUrl[%s]", this.f68983h, str);
        }
        this.f68988p = a.a();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        a.e(this.f68988p);
        K6();
        N6(1);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        j1.d().s(145, this);
        j1.d().s(132, this);
        if (this.f68985m) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        j1.b();
        sb6.append(m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L600_100,");
        j1.b();
        sb6.append(m.f("L600_100"));
        sb6.append(",2");
        a.c(10645, false, sb6.toString());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j1.d().a(145, this);
        j1.d().a(132, this);
        if (this.f68985m) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        j1.b();
        sb6.append(m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L600_100,");
        j1.b();
        sb6.append(m.f("L600_100"));
        sb6.append(",1");
        a.c(10645, true, sb6.toString());
        a.d("L600_100");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r5, int r6, java.lang.String r7, com.tencent.mm.modelbase.n1 r8) {
        /*
            r4 = this;
            android.app.ProgressDialog r0 = r4.f68986n
            r1 = 0
            if (r0 == 0) goto L12
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L12
            android.app.ProgressDialog r0 = r4.f68986n
            r0.dismiss()
            r4.f68986n = r1
        L12:
            r0 = 1
            if (r5 != 0) goto L6e
            if (r6 != 0) goto L6e
            boolean r5 = r4.f68985m
            if (r5 != 0) goto L28
            qu0.g r8 = (qu0.g) r8
            com.tencent.mm.network.v0 r5 = r8.f340166d
            qu0.f r5 = (qu0.f) r5
            tq4.ug r5 = r5.f340164b
            wq4.wg r5 = r5.f366672a
            java.lang.String r5 = r5.f413345o
            goto L34
        L28:
            rz0.d1 r8 = (rz0.d1) r8
            com.tencent.mm.modelbase.o r5 = r8.f350912d
            com.tencent.mm.modelbase.n r5 = r5.f66621b
            com.tencent.mm.protobuf.f r5 = r5.f66604a
            wq4.wg r5 = (wq4.wg) r5
            java.lang.String r5 = r5.f413345o
        L34:
            android.content.Intent r6 = new android.content.Intent
            java.lang.Class<com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI> r7 = com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI.class
            r6.<init>(r4, r7)
            java.lang.String r7 = "auth_ticket"
            r6.putExtra(r7, r5)
            java.lang.String r5 = "binded_mobile"
            java.lang.String r7 = r4.f68982g
            r6.putExtra(r5, r7)
            java.lang.String r5 = "re_open_verify"
            boolean r7 = r4.f68985m
            r6.putExtra(r5, r7)
            android.content.Intent r5 = r4.getIntent()
            java.lang.String r7 = "from_source"
            int r5 = r5.getIntExtra(r7, r0)
            r6.putExtra(r7, r5)
            com.tencent.mm.ui.MMWizardActivity.O6(r4, r6)
            android.content.Intent r5 = r4.getIntent()
            int r5 = r5.getIntExtra(r7, r0)
            r6 = 3
            if (r5 != r6) goto Le5
            r4.finish()
            goto Le5
        L6e:
            r8 = -74
            r2 = 0
            if (r6 == r8) goto La5
            r8 = -57
            if (r6 == r8) goto L9a
            r8 = -41
            if (r6 == r8) goto L8f
            r8 = -34
            if (r6 == r8) goto L84
            r8 = -1
            if (r6 == r8) goto L9a
            r0 = r2
            goto Lae
        L84:
            r8 = 2131757203(0x7f100893, float:1.9145335E38)
            android.widget.Toast r8 = co.a.makeText(r4, r8, r2)
            r8.show()
            goto Lae
        L8f:
            r8 = 2131757202(0x7f100892, float:1.9145333E38)
            android.widget.Toast r8 = co.a.makeText(r4, r8, r2)
            r8.show()
            goto Lae
        L9a:
            r8 = 2131756062(0x7f10041e, float:1.914302E38)
            android.widget.Toast r8 = co.a.makeText(r4, r8, r2)
            r8.show()
            goto Lae
        La5:
            r8 = 2131756318(0x7f10051e, float:1.914354E38)
            r3 = 2131757199(0x7f10088f, float:1.9145327E38)
            tw4.e1.m(r4, r3, r8, r1)
        Lae:
            if (r0 != 0) goto Le5
            java.lang.Class<vr.v1> r8 = vr.v1.class
            bv4.m r8 = bv4.n0.c(r8)
            vr.v1 r8 = (vr.v1) r8
            ur.d r8 = (ur.d) r8
            qo4.q1 r8 = r8.aa()
            com.tencent.mm.app.f7 r8 = (com.tencent.mm.app.f7) r8
            r8.getClass()
            r8 = 4
            boolean r7 = com.tencent.mm.ui.ic.a(r4, r5, r6, r7, r8)
            if (r7 == 0) goto Lcb
            goto Le5
        Lcb:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            r6 = 2131774778(0x7f104d3a, float:1.9180981E38)
            java.lang.String r5 = r4.getString(r6, r5)
            android.widget.Toast r5 = co.a.makeText(r4, r5, r2)
            r5.show()
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.security.ui.SecurityAccountIntroUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
