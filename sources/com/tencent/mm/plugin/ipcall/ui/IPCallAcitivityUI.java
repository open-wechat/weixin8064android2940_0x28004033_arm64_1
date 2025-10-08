package com.tencent.mm.plugin.ipcall.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import nt0.n8;

@tw4.a(3)
/* loaded from: classes7.dex */
public class IPCallAcitivityUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f134058e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f134059f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f134060g;

    /* renamed from: h, reason: collision with root package name */
    public Button f134061h;

    /* renamed from: i, reason: collision with root package name */
    public CdnImageView f134062i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f134063m = false;

    /* renamed from: n, reason: collision with root package name */
    public bz2.a f134064n;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34695d6);
        if (this.f134063m) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13779, 0, 1);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13779, 0, 0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f134058e = (FrameLayout) findViewById(R.id.hgi);
        this.f134059f = (TextView) findViewById(R.id.hgo);
        this.f134060g = (TextView) findViewById(R.id.hgk);
        this.f134061h = (Button) findViewById(R.id.hgl);
        this.f134062i = (CdnImageView) findViewById(R.id.hgm);
        String str = (String) n8.b().q().m(com.tencent.mm.storage.y2.USERFINO_IPCALL_ACTIVITY_STRING, "");
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAcitivityUI", "xml is empty", null);
            finish();
        } else {
            bz2.a aVarA = bz2.a.a(str);
            this.f134064n = aVarA;
            if (aVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallAcitivityUI", "mMsgInfo is null", null);
                finish();
            } else {
                this.f134059f.setText(aVarA.f18717a);
                this.f134060g.setText(this.f134064n.f18718b);
                this.f134061h.setText(this.f134064n.f18720d);
                this.f134062i.setUrl(this.f134064n.f18719c);
            }
        }
        this.f134058e.setOnClickListener(new p(this));
        this.f134061h.setOnClickListener(new q(this));
        setBackBtn(new r(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(131072);
        getWindow().setFlags(1024, 1024);
        hideTitleView();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
