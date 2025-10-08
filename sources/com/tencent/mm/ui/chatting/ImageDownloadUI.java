package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;

/* loaded from: classes3.dex */
public class ImageDownloadUI extends MMActivity implements com.tencent.mm.modelbase.u0, com.tencent.mm.modelbase.v0 {

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f186655e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f186656f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f186657g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f186658h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f186659i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.modelimage.e0 f186660m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.modelimage.c1 f186661n;

    /* renamed from: o, reason: collision with root package name */
    public int f186662o;

    /* renamed from: p, reason: collision with root package name */
    public String f186663p;

    /* renamed from: q, reason: collision with root package name */
    public long f186664q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f186665r = 0;

    public final void K6(int i16) {
        this.f186655e.setProgress(i16);
        this.f186656f.setText(getString(R.string.fcy, Integer.valueOf(i16)));
        if (i16 < this.f186655e.getMax()) {
            return;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarI2 = com.tencent.mm.modelimage.c2.ya().i2(Long.valueOf(this.f186661n.f66829h));
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(this.f186663p, e0VarI2.f66891p);
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, v55.t.f378974a.d(e0VarI2.l()), e0VarI2.f66880e, null, null);
        if (this.f186662o == 1) {
            ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
            String strB = com.tencent.mm.modelimage.f0.b(e0VarI2);
            strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarCh, v55.w.f378982g, strB, null, null);
        }
        if (strBa == null || strBa.equals("") || !com.tencent.mm.vfs.w6.k(strBa)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ImageDownloadUI", "[ImageGalleryUI] showImg", null);
        Intent intent = new Intent(this, (Class<?>) ImageGalleryUI.class);
        intent.putExtra("key_message_id", this.f186664q);
        intent.putExtra("key_message_talker", this.f186663p);
        intent.putExtra("key_image_path", strBa);
        intent.putExtra("key_compress_type", this.f186662o);
        intent.putExtra("key_favorite", true);
        intent.putExtra("img_gallery_msg_id", this.f186664q);
        intent.putExtra("img_gallery_talker", this.f186663p);
        finish();
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() == 109) {
            K6(Math.max(0, j17 != 0 ? (int) (((j16 * 100) / j17) - 1) : 0));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d3b;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f186656f = (TextView) findViewById(R.id.h97);
        this.f186657g = (TextView) findViewById(R.id.oyo);
        this.f186658h = (TextView) findViewById(R.id.oyp);
        this.f186659i = (TextView) findViewById(R.id.oym);
        ((ImageView) findViewById(R.id.d2o)).setImageResource(R.raw.download_image_icon);
        this.f186656f.setVisibility(0);
        this.f186657g.setVisibility(8);
        this.f186658h.setVisibility(8);
        this.f186659i.setVisibility(8);
        setBackBtn(new ma(this));
        this.f186655e = (ProgressBar) findViewById(R.id.oyn);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f186664q = getIntent().getLongExtra("img_msg_id", 0L);
        this.f186665r = getIntent().getLongExtra("img_server_id", 0L);
        this.f186662o = getIntent().getIntExtra("img_download_compress_type", 0);
        this.f186663p = getIntent().getStringExtra("img_download_username");
        initView();
        if (this.f186664q > 0) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            this.f186660m = com.tencent.mm.modelimage.c2.ya().D2(this.f186663p, this.f186664q);
        }
        com.tencent.mm.modelimage.e0 e0Var = this.f186660m;
        if ((e0Var == null || e0Var.f66876a <= 0) && this.f186665r > 0) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            this.f186660m = com.tencent.mm.modelimage.c2.ya().N2(this.f186663p, this.f186665r);
        }
        com.tencent.mm.modelimage.e0 e0Var2 = this.f186660m;
        if (e0Var2 == null || e0Var2.f66876a <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("ImageDownloadUI", "onCreate : on such imginfo, with msgLocalId = " + this.f186664q + ", or msgSvrId = " + this.f186665r, null);
            return;
        }
        if (this.f186664q <= 0 && this.f186665r > 0) {
            this.f186664q = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).H2(this.f186663p, this.f186665r).getMsgId();
        }
        this.f186661n = new com.tencent.mm.modelimage.c1(this.f186660m.f66876a, this.f186664q, this.f186663p, this.f186662o, this);
        nt0.n8.e().g(this.f186661n);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        nt0.n8.e().s(109, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        nt0.n8.e().a(109, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() != 109) {
            return;
        }
        if (i16 == 0 && i17 == 0) {
            K6(this.f186655e.getMax());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("ImageDownloadUI", "onSceneEnd : fail, errType = " + i16 + ", errCode = " + i17, null);
        co.a.makeText(this, R.string.g09, 1).show();
    }
}
