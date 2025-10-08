package com.tencent.mm.plugin.scanner.ui;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanQRCodeOprationEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayScanBankCardNumberStruct;
import com.tencent.mm.plugin.scanner.view.ScanCardRectView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.stubs.logger.Log;
import java.util.HashSet;

@tw4.a(3)
/* loaded from: classes10.dex */
public class ScanCardUI extends MMActivity implements wn3.i {

    /* renamed from: s */
    public static final /* synthetic */ int f149984s = 0;

    /* renamed from: e */
    public int f149985e;

    /* renamed from: f */
    public ScanCardRectView f149986f;

    /* renamed from: g */
    public boolean f149987g;

    /* renamed from: i */
    public gn3.b f149989i;

    /* renamed from: m */
    public long f149990m;

    /* renamed from: h */
    public boolean f149988h = true;

    /* renamed from: n */
    public Boolean f149991n = Boolean.FALSE;

    /* renamed from: o */
    public String f149992o = "";

    /* renamed from: p */
    public final WCPayScanBankCardNumberStruct f149993p = new WCPayScanBankCardNumberStruct();

    /* renamed from: q */
    public final com.tencent.mm.plugin.scanner.view.q f149994q = new b1(this);

    /* renamed from: r */
    public final com.tencent.mm.plugin.scanner.view.q f149995r = new c1(this);

    public final void K6() {
        ScanQRCodeOprationEvent scanQRCodeOprationEvent = new ScanQRCodeOprationEvent();
        scanQRCodeOprationEvent.f52080g.f214601a = 1;
        scanQRCodeOprationEvent.e();
        setResult(0);
        x();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.chq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        getWindow().getDecorView().setSystemUiVisibility(5892);
        setActionbarColor(getResources().getColor(R.color.a9e));
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.m7j);
        ScanCardRectView scanCardRectView = new ScanCardRectView(this);
        this.f149986f = scanCardRectView;
        frameLayout.addView(scanCardRectView, 0, new FrameLayout.LayoutParams(-1, -1));
        Button button = new Button(this);
        button.setWidth(is4.a.b(getContext(), 36));
        button.setHeight(is4.a.b(getContext(), 36));
        Drawable drawable = getResources().getDrawable(R.raw.icons_filled_close2);
        gk.f(drawable, -1);
        button.setBackgroundDrawable(drawable);
        button.setContentDescription(getContext().getString(R.string.b9a));
        button.setOnClickListener(new d1(this));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(getResources().getDimensionPixelSize(R.dimen.d1), getResources().getDimensionPixelSize(R.dimen.dn), 0, 0);
        frameLayout.addView(button, layoutParams);
        this.f149986f.setMode(this.f149985e);
        ScanCardRectView scanCardRectView2 = this.f149986f;
        scanCardRectView2.getClass();
        Log.i("ScanView", "onCreate");
        scanCardRectView2.d();
        int i16 = this.f149985e;
        com.tencent.mm.plugin.scanner.view.q qVar = this.f149995r;
        switch (i16) {
            case 7:
                setMMTitle(R.string.i98);
                WCPayScanBankCardNumberStruct wCPayScanBankCardNumberStruct = this.f149993p;
                wCPayScanBankCardNumberStruct.f59185d = 1L;
                wCPayScanBankCardNumberStruct.k();
                this.f149986f.setScanCallback(this.f149994q);
                this.f149992o = getIntent().getStringExtra("scan_bankcard_cert_pem");
                gn3.b bVar = new gn3.b(this.f149985e, this.f149986f, this, this.f149993p, this.f149991n, this.f149992o, getIntent().getStringExtra("scan_bankcard_baserequest"));
                this.f149989i = bVar;
                bVar.f254729i = this.f149987g;
                break;
            case 8:
            default:
                setMMTitle("");
                break;
            case 9:
                setMMTitle(R.string.i9b);
                this.f149986f.setScanCallback(qVar);
                break;
            case 10:
                setMMTitle(R.string.i9_);
                this.f149986f.setScanCallback(qVar);
                break;
            case 11:
                setMMTitle(R.string.i9c);
                this.f149986f.setScanCallback(qVar);
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Boolean boolValueOf = Boolean.valueOf(getIntent().getBooleanExtra("scan_bankcard_use_http", false));
        this.f149991n = boolValueOf;
        if (!boolValueOf.booleanValue() && !rg0.j1.a()) {
            K6();
            return;
        }
        hideTitleView();
        int intExtra = getIntent().getIntExtra("BaseScanUI_select_scan_mode", -1);
        this.f149985e = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCardUI", "scanMode %d", Integer.valueOf(intExtra));
        this.f149987g = getIntent().getBooleanExtra("scan_bankcard_with_confirm_ui", false);
        initView();
        this.f149990m = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ScanCardRectView scanCardRectView = this.f149986f;
        if (scanCardRectView != null) {
            scanCardRectView.m();
        }
        gn3.b bVar = this.f149989i;
        if (bVar != null) {
            bVar.destroy();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCardUI", "summerper onRequestPermissionsResult requestCode[%d],grantResults len[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr.length), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 16 && iArr.length > 0 && iArr[0] == -1) {
            this.f149988h = false;
            tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new g1(this), new h1(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0042  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            r10 = this;
            super.onResume()
            boolean r0 = r10.f149988h
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "should check camera %s"
            java.lang.String r2 = "MicroMsg.ScanCardUI"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            boolean r0 = r10.f149988h
            r1 = 1
            if (r0 == 0) goto L42
            java.lang.Class<h70.j> r0 = h70.j.class
            bv4.m r0 = bv4.n0.c(r0)
            h70.j r0 = (h70.j) r0
            g70.f r0 = (g70.f) r0
            r0.getClass()
            r0 = 16
            r3 = 0
            java.lang.String r4 = "android.permission.CAMERA"
            boolean r0 = pp4.u.a(r10, r4, r0, r3, r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "summerper checkPermission checkCamera[%b]"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r3)
            if (r0 != 0) goto L42
            r0 = 0
            goto L43
        L42:
            r0 = r1
        L43:
            if (r0 == 0) goto L7c
            boolean r0 = yn.e.d()
            if (r0 != 0) goto L77
            r0 = 2131773054(0x7f10467e, float:1.9177485E38)
            java.lang.String r3 = r10.getString(r0)
            r0 = 2131773094(0x7f1046a6, float:1.9177566E38)
            java.lang.String r4 = r10.getString(r0)
            r0 = 2131770147(0x7f103b23, float:1.9171589E38)
            java.lang.String r5 = r10.getString(r0)
            r0 = 2131756005(0x7f1003e5, float:1.9142905E38)
            java.lang.String r6 = r10.getString(r0)
            r7 = 0
            com.tencent.mm.plugin.scanner.ui.e1 r8 = new com.tencent.mm.plugin.scanner.ui.e1
            r8.<init>(r10)
            com.tencent.mm.plugin.scanner.ui.f1 r9 = new com.tencent.mm.plugin.scanner.ui.f1
            r9.<init>(r10)
            r2 = r10
            tw4.e1.B(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L7c
        L77:
            com.tencent.mm.plugin.scanner.view.ScanCardRectView r0 = r10.f149986f
            r0.f()
        L7c:
            android.content.Context r0 = r10.getApplicationContext()
            boolean r0 = gp.b.g(r0)
            if (r0 != 0) goto L9a
            android.content.Context r0 = r10.getApplicationContext()
            boolean r0 = gp.b.x(r0)
            if (r0 != 0) goto L9a
            android.content.Context r0 = r10.getApplicationContext()
            boolean r0 = gp.b.c(r0, r1)
            if (r0 == 0) goto L9d
        L9a:
            r10.K6()
        L9d:
            android.view.Window r0 = r10.getWindow()
            r1 = 128(0x80, float:1.8E-43)
            r0.addFlags(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ScanCardUI.onResume():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f149986f.n();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(i1.class);
    }

    @Override // wn3.i
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCardUI", "finishUI", null);
        if (this.f149985e == 7) {
            WCPayScanBankCardNumberStruct wCPayScanBankCardNumberStruct = this.f149993p;
            if (wCPayScanBankCardNumberStruct.f59185d == 1) {
                wCPayScanBankCardNumberStruct.f59185d = 4L;
            }
            wCPayScanBankCardNumberStruct.f59186e = System.currentTimeMillis() - this.f149990m;
            wCPayScanBankCardNumberStruct.k();
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
