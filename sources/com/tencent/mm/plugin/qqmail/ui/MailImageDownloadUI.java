package com.tencent.mm.plugin.qqmail.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bh3.t2;
import bv4.n0;
import c30.i;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.modelimage.c1;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import d30.c0;
import d30.g0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import p53.t0;
import p55.d;
import r53.i3;
import rg0.j1;
import v55.t;
import y40.b;

@d(0)
/* loaded from: classes3.dex */
public class MailImageDownloadUI extends MMActivity implements u0, v0 {

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f145680e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f145681f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f145682g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f145683h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f145684i;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f145685m;

    /* renamed from: n, reason: collision with root package name */
    public e0 f145686n;

    /* renamed from: o, reason: collision with root package name */
    public g0 f145687o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f145688p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f145689q;

    /* renamed from: r, reason: collision with root package name */
    public int f145690r;

    /* renamed from: s, reason: collision with root package name */
    public String f145691s;

    /* renamed from: t, reason: collision with root package name */
    public long f145692t;

    /* renamed from: u, reason: collision with root package name */
    public long f145693u;

    public MailImageDownloadUI() {
        new q3(Looper.getMainLooper());
        this.f145692t = 0L;
        this.f145693u = 0L;
    }

    public final void K6(int i16) {
        this.f145681f.setText(getString(R.string.fcy, Integer.valueOf(i16)));
        if (i16 < this.f145680e.getMax()) {
            return;
        }
        finish();
        Intent intent = getIntent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/MailImageDownloadUI", "updateProgress", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        a.f(this, "com/tencent/mm/plugin/qqmail/ui/MailImageDownloadUI", "updateProgress", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        if (n1Var.getType() == 109) {
            K6(Math.max(0, j17 != 0 ? (int) (((j16 * 100) / j17) - 1) : 0));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bvm;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f145681f = (TextView) findViewById(R.id.h97);
        this.f145682g = (TextView) findViewById(R.id.h97);
        this.f145683h = (TextView) findViewById(R.id.h98);
        this.f145684i = (TextView) findViewById(R.id.f41770h95);
        this.f145688p = (ImageView) findViewById(R.id.j89);
        this.f145681f.setVisibility(0);
        this.f145689q = (LinearLayout) findViewById(R.id.h8p);
        this.f145685m = (RelativeLayout) findViewById(R.id.j8_);
        setBackGroundColorResource(R.color.f35550f3);
        this.f145682g.setVisibility(8);
        this.f145683h.setVisibility(8);
        this.f145684i.setVisibility(8);
        setTitleVisibility(8);
        setBackBtn(new t2(this));
        this.f145680e = (ProgressBar) findViewById(R.id.h96);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f145692t = getIntent().getLongExtra("img_msg_id", 0L);
        this.f145693u = getIntent().getLongExtra("img_server_id", 0L);
        this.f145690r = getIntent().getIntExtra("img_download_compress_type", 0);
        this.f145691s = getIntent().getStringExtra("img_download_username");
        initView();
        if (this.f145692t > 0) {
            ((i) ((c0) n0.c(c0.class))).getClass();
            this.f145686n = c2.ya().D2(this.f145691s, this.f145692t);
        }
        e0 e0Var = this.f145686n;
        if ((e0Var == null || e0Var.f66876a <= 0) && this.f145693u > 0) {
            ((i) ((c0) n0.c(c0.class))).getClass();
            this.f145686n = c2.ya().N2(this.f145691s, this.f145693u);
        }
        e0 e0Var2 = this.f145686n;
        i8 i8VarS1 = null;
        if (e0Var2 == null || e0Var2.f66876a <= 0) {
            m2.e("MicroMsg.MailImageDownloadUI", "onCreate : on such imginfo, with msgLocalId = " + this.f145692t + ", or msgSvrId = " + this.f145693u, null);
            return;
        }
        if (this.f145692t <= 0 && this.f145693u > 0) {
            i8VarS1 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(this.f145691s, this.f145693u);
            this.f145692t = i8VarS1.getMsgId();
        }
        long j16 = this.f145692t;
        if (j16 > 0 && i8VarS1 == null) {
            i8VarS1 = sn0.g0.S1(this.f145691s, j16);
        }
        String str = this.f145686n.f66880e;
        String strBa = ((b) ((t0) n0.c(t0.class))).Ba(i8VarS1, t.f378974a.d(this.f145686n.l()), str, null, null);
        if (x8.K0(str) || !w6.k(strBa)) {
            long j17 = this.f145686n.f66876a;
            long j18 = this.f145692t;
            String str2 = this.f145691s;
            int i16 = this.f145690r;
            ((i) ((c0) n0.c(c0.class))).getClass();
            this.f145687o = new c1(j17, j18, str2, i16, this);
            j1.n().f345592b.g((n1) this.f145687o);
            return;
        }
        m2.j("MicroMsg.MailImageDownloadUI", "has big image, bigImgPath = %s, hasHDImg = %b, fullPath = %s", str, Boolean.valueOf(this.f145686n.j()), strBa);
        this.f145686n.getClass();
        if (strBa == null || strBa.equals("") || !w6.k(strBa)) {
            return;
        }
        this.f145689q.setVisibility(8);
        this.f145680e.setVisibility(8);
        this.f145688p.setVisibility(0);
        this.f145688p.setImageBitmap(x.d0(strBa));
        this.f145685m.invalidate();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        j1.n().f345592b.s(109, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j1.n().f345592b.a(109, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() != 109) {
            return;
        }
        if (i16 == 0 && i17 == 0) {
            K6(this.f145680e.getMax());
            return;
        }
        m2.e("MicroMsg.MailImageDownloadUI", "onSceneEnd : fail, errType = " + i16 + ", errCode = " + i17, null);
        co.a.makeText(this, R.string.g09, 1).show();
    }
}
