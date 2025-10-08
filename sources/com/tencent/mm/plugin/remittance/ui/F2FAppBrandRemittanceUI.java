package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BusiF2fPaySuccEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import wq4.gt;

@tw4.a(3)
/* loaded from: classes10.dex */
public class F2FAppBrandRemittanceUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: g, reason: collision with root package name */
    public ImageView f147771g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f147772h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f147773i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f147774m;

    /* renamed from: e, reason: collision with root package name */
    public String f147769e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f147770f = "";

    /* renamed from: n, reason: collision with root package name */
    public final IListener f147775n = new IListener<BusiF2fPaySuccEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.remittance.ui.F2FAppBrandRemittanceUI.1
        {
            this.__eventId = -1359897903;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
            /*
                r7 = this;
                com.tencent.mm.autogen.events.BusiF2fPaySuccEvent r8 = (com.tencent.mm.autogen.events.BusiF2fPaySuccEvent) r8
                r0 = 0
                if (r8 == 0) goto L9b
                dl.g1 r8 = r8.f51362g
                boolean r1 = r8.f212887c
                if (r1 == 0) goto L9b
                int r1 = r8.f212890f
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r8.f212891g
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                int r3 = r8.f212892h
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.String r4 = r8.f212893i
                java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4}
                java.lang.String r2 = "f2f appbrand callback data.pay_fail_reason :%s\uff0cevent.data.pay_success_action: %s\uff0cevent.data.pay_channel:%s ,event.data.app_id :%s "
                java.lang.String r3 = "MicroMsg.F2FAppBrandRemittanceUI"
                com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r1)
                int r1 = r8.f212892h
                r2 = 56
                r4 = 0
                r5 = 1
                if (r1 == r2) goto L39
                java.lang.String r8 = "is not from F2FAppBrandRemittance\uff0creutrn "
                com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r4)
            L37:
                r0 = r5
                goto L9b
            L39:
                com.tencent.mm.plugin.remittance.ui.F2FAppBrandRemittanceUI r1 = com.tencent.mm.plugin.remittance.ui.F2FAppBrandRemittanceUI.this
                java.lang.String r2 = r1.f147769e
                java.lang.String r6 = r8.f212893i
                boolean r2 = r2.equals(r6)
                if (r2 != 0) goto L4b
                java.lang.String r8 = "is not the same appid "
                com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r4)
                goto L37
            L4b:
                int r2 = r8.f212891g
                if (r2 != r5) goto L55
                java.lang.String r8 = "event.data.pay_success_action == 1\uff0creutrn "
                com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r4)
                goto L37
            L55:
                int r8 = r8.f212890f
                if (r8 == 0) goto L93
                if (r8 == r5) goto L37
                r2 = 2
                if (r8 == r2) goto L93
                r2 = 3
                java.lang.String r6 = ""
                if (r8 == r2) goto L76
                com.tencent.mm.ui.q2 r0 = com.tencent.mm.ui.q2.CANCEL
                r2 = 4
                if (r8 == r2) goto L72
                java.lang.String r8 = "unknown pay failreason"
                com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r4)
                r1.K6(r0, r6)
                goto L37
            L72:
                r1.K6(r0, r6)
                goto L37
            L76:
                com.tencent.mm.plugin.report.service.g0 r8 = com.tencent.mm.plugin.report.service.g0.INSTANCE
                r2 = 9
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.String r3 = r1.f147769e
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.Object[] r0 = new java.lang.Object[]{r2, r3, r0}
                r2 = 19821(0x4d6d, float:2.7775E-41)
                r8.c(r2, r0)
                com.tencent.mm.ui.q2 r8 = com.tencent.mm.ui.q2.SUCCESS
                r1.K6(r8, r6)
                goto L37
            L93:
                com.tencent.mm.ui.q2 r8 = com.tencent.mm.ui.q2.FAIL
                java.lang.String r0 = "pay fail"
                r1.K6(r8, r0)
                goto L37
            L9b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.F2FAppBrandRemittanceUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    };

    /* renamed from: o, reason: collision with root package name */
    public final s20.e f147776o = new g(this);

    public final void K6(Enum r46, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "setActivityResultData result :%s , errmsg : %s", r46, str);
        Intent intent = new Intent();
        intent.putExtra("key_result_pay_result", r46);
        intent.putExtra("key_result_error_msg", str);
        setResult(-1, intent);
        finish();
    }

    public final void L6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "showErrorDialog,errMsg:%s", str);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
        r1Var.t("");
        r1Var.g(str);
        r1Var.a(true);
        r1Var.m(R.string.l_e);
        r1Var.l(new f(this));
        r1Var.o();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = r1Var.f198589c;
        if (g0Var != null) {
            this.f147774m = g0Var;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        K6(com.tencent.mm.ui.q2.CANCEL, "");
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "onCreate\uff08\uff09", null);
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        getWindow().setFlags(1024, 1024);
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        this.f147769e = getIntent().getStringExtra("key_app_id");
        String stringExtra = getIntent().getStringExtra("key_confirm_id");
        this.f147770f = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            K6(com.tencent.mm.ui.q2.FAIL, "confirm_id is empty");
        }
        rg0.j1.d().a(2850, this);
        rg0.j1.d().g(new com.tencent.mm.plugin.remittance.model.u(this.f147770f, this.f147769e));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "onDestroy()", null);
        super.onDestroy();
        ImageView imageView = this.f147771g;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        Bitmap bitmap = this.f147772h;
        if (bitmap != null && !bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "bitmap recycle %s", bitmap);
            bitmap.recycle();
        }
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        s20.e eVar = this.f147776o;
        ((r20.e) fVar).getClass();
        yy0.w0.e(eVar);
        this.f147775n.dead();
        rg0.j1.d().s(2850, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "onPause()", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "onResume()", null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        View view;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "on Scene End\uff1aerrType %s , errCode\uff1a%s\uff0cerrMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof com.tencent.mm.plugin.remittance.model.u) {
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "NetSceneF2FMinniProgramConfirm on SceneEnd faile show error dialog ", null);
                L6(str);
                return;
            }
            gt gtVar = ((com.tencent.mm.plugin.remittance.model.u) n1Var).f147718f;
            if (gtVar == null) {
                gtVar = new gt();
            }
            gt gtVar2 = gtVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "NetSceneF2FMinniProgramConfirm on SceneEnd ok\uff0cretcode:%s, retMsg\uff1a%s", Integer.valueOf(gtVar2.f400261d), gtVar2.f400262e);
            if (gtVar2.f400261d != 0) {
                L6(gtVar2.f400262e);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "showHalfDialog", null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(gtVar2.f400264g)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "res == null || Util.isNullOrNil(res.qrcode)", null);
                K6(com.tencent.mm.ui.q2.FAIL, "get qrcode fail");
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19821, 1, this.f147769e, 0);
            this.f147773i = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 2, 3);
            View viewInflate = View.inflate(getContext(), R.layout.a_r, null);
            ((ImageView) viewInflate.findViewById(R.id.aa_)).setOnClickListener(new d(this));
            TextView textView = (TextView) viewInflate.findViewById(R.id.dlv);
            textView.setText(gtVar2.f400263f);
            textView.getPaint().setFakeBoldText(true);
            this.f147773i.r(viewInflate);
            View viewInflate2 = View.inflate(getContext(), R.layout.a_q, null);
            ImageView imageView = (ImageView) viewInflate2.findViewById(R.id.dls);
            this.f147771g = imageView;
            imageView.setImageBitmap(null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(gtVar2.f400265h)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "qrcode\uff1a res.head_img null", null);
                view = viewInflate2;
            } else {
                String str2 = gtVar2.f400264g;
                String str3 = gtVar2.f400265h;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "contentUrl\uff1a %s \uff0c headUrl\uff1a%s", str2, str3);
                view = viewInflate2;
                this.f147772h = ep1.r.a(this, str2, nt0.w1.s(), 1, str3, true, com.tencent.mm.sdk.platformtools.j.d(this, 197.0f), this.f147776o, false, 1, 2.0f, false);
            }
            Bitmap bitmap = this.f147772h;
            if (bitmap == null || bitmap.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "qrcode\uff1a bmp null ", null);
            } else {
                this.f147771g.setImageBitmap(this.f147772h);
            }
            View view2 = view;
            ((TextView) view2.findViewById(R.id.dlu)).setText(gtVar2.f400266i);
            TextView textView2 = (TextView) view2.findViewById(R.id.dlw);
            textView2.setText(gtVar2.f400267m);
            textView2.getPaint().setFakeBoldText(true);
            this.f147773i.j(view2);
            this.f147773i.w(gtVar2.f400268n);
            this.f147773i.v(0);
            com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f147773i;
            o3Var.F = new e(this, gtVar2);
            o3Var.A();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "onWindowFocusChanged", null);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f147773i;
        if (o3Var != null && !o3Var.h()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "onWindowFocusChanged\uff1amHalfBottomDialog isShowHalfDialog %s, finish Activity", Boolean.valueOf(this.f147773i.h()));
            this.f147773i = null;
            K6(com.tencent.mm.ui.q2.CANCEL, "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19821, 3, this.f147769e, 0);
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f147774m;
        if (g0Var != null && !g0Var.isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2FAppBrandRemittanceUI", "onWindowFocusChanged isShowing:%s,finish Activity", Boolean.valueOf(this.f147774m.isShowing()));
            this.f147774m = null;
            K6(com.tencent.mm.ui.q2.FAIL, "get qrcode fail");
        }
        super.onWindowFocusChanged(z16);
    }
}
