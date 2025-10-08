package com.tencent.mm.plugin.websearch.ui;

import ah0.v;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import bo3.p;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsImageDownloadedEvent;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import dl.wv;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mh4.l2;
import oh5.g;
import oh5.h;
import oh5.n;
import oi4.a1;
import oi4.b1;
import oi4.c1;
import oi4.e1;
import oi4.h1;
import oi4.z0;
import rg0.j1;
import wq4.nh;
import wq4.q84;
import wq4.sv3;
import wq4.wh;
import xm3.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/websearch/ui/WebSearchSnsImageLoadingUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "ui-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class WebSearchSnsImageLoadingUI extends MMActivity {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f171656u = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f171658f;

    /* renamed from: g, reason: collision with root package name */
    public long f171659g;

    /* renamed from: i, reason: collision with root package name */
    public int f171661i;

    /* renamed from: m, reason: collision with root package name */
    public int f171662m;

    /* renamed from: p, reason: collision with root package name */
    public q84 f171665p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f171667r;

    /* renamed from: t, reason: collision with root package name */
    public long f171669t;

    /* renamed from: e, reason: collision with root package name */
    public final String f171657e = "MicroMsg.WebSearch.WebSearchSnsImageLoadingUI";

    /* renamed from: h, reason: collision with root package name */
    public String f171660h = "";

    /* renamed from: n, reason: collision with root package name */
    public boolean f171663n = true;

    /* renamed from: o, reason: collision with root package name */
    public String f171664o = "";

    /* renamed from: q, reason: collision with root package name */
    public String f171666q = "";

    /* renamed from: s, reason: collision with root package name */
    public final g f171668s = h.a(new e1(this));

    public final void K6(int i16, String str, String str2, int i17, long j16) {
        v.J(null, new c1(this, i16, str2, str, i17, j16));
    }

    public final void L6(String imagePath) {
        o.g(imagePath, "imagePath");
        xm3.o oVar = new xm3.o();
        oVar.f425346g = this.f171658f;
        oVar.f425344e = imagePath;
        oVar.f425347h = 4;
        wh whVar = new wh();
        oVar.f425348i = whVar;
        whVar.f413385d = o1.a(0);
        oVar.f425352m = this.f171663n;
        sv3 sv3VarI = l2.i();
        if (sv3VarI != null) {
            nh nhVar = new nh();
            oVar.f425349j = nhVar;
            nhVar.f405651e = sv3VarI.f410222d;
            nhVar.f405650d = sv3VarI.f410223e;
            nhVar.f405652f = sv3VarI.f410224f;
            oVar.f425340a = this.f171659g;
        }
        q84 q84Var = this.f171665p;
        if (q84Var != null) {
            try {
                oVar.f425355p.putByteArray("key_sns_media_data", q84Var.toByteArray());
            } catch (Exception e16) {
                m2.n(this.f171657e, e16, "startImageSearch mediaObj toByteArray exception", new Object[0]);
            }
        }
        K6(2, imagePath, this.f171660h, 0, System.currentTimeMillis());
        long jMa = ((p) ((j) n0.c(j.class))).ma(oVar, new h1(this, imagePath));
        this.f171669t = jMa;
        if (jMa != 0) {
            K6(4, imagePath, this.f171660h, 0, System.currentTimeMillis());
        }
    }

    public final void a() {
        ((MMAnimateView) findViewById(R.id.im6)).setVisibility(8);
        ((TextView) findViewById(R.id.iml)).setVisibility(8);
        ((TextView) findViewById(R.id.dhn)).setVisibility(8);
        ((Button) findViewById(R.id.dhe)).setVisibility(8);
        ((TextView) findViewById(R.id.dkg)).setVisibility(0);
        ((Button) findViewById(R.id.dkd)).setVisibility(0);
        ((Button) findViewById(R.id.dkd)).setOnClickListener(new b1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9m;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        K6(11, "", this.f171660h, 0, System.currentTimeMillis());
        this.f171667r = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f171659g = getIntent().getLongExtra("key_session_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_sns_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f171664o = stringExtra;
        getIntent().getStringExtra("key_sns_username");
        String stringExtra2 = getIntent().getStringExtra("key_sns_image_path");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f171666q = stringExtra2;
        this.f171658f = getIntent().getIntExtra("key_scan_goods_request_type", 0);
        this.f171661i = getIntent().getIntExtra("key_scene", 0);
        String strC = es2.p.c(this.f171659g);
        o.f(strC, "getUnsignedLong(...)");
        this.f171660h = strC;
        this.f171662m = getIntent().getIntExtra("key_source", 0);
        this.f171663n = getIntent().getBooleanExtra("key_upload_image_use_cdn_opt", true);
        int i16 = this.f171661i;
        if (i16 == 0) {
            i16 = 83;
        }
        this.f171661i = i16;
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_sns_media");
        if (byteArrayExtra != null) {
            q84 q84Var = new q84();
            try {
                q84Var.parseFrom(byteArrayExtra);
            } catch (Exception unused) {
            }
            this.f171665p = q84Var;
        }
        setBackBtn(new z0(this), R.raw.actionbar_icon_dark_back);
        setMMTitle("");
        if (!j1.a()) {
            m2.e(this.f171657e, "startImageSearch account not ready", null);
            a();
            return;
        }
        if (w6.k(this.f171666q)) {
            showLoading();
            L6(this.f171666q);
            ((Button) findViewById(R.id.dhe)).setOnClickListener(new a1(this));
            return;
        }
        q84 q84Var2 = this.f171665p;
        if (q84Var2 == null) {
            a();
            return;
        }
        ((WebSearchSnsImageLoadingUI$snsImageDownloadListener$2$1) ((n) this.f171668s).getValue()).alive();
        showLoading();
        SnsImageDownloadedEvent snsImageDownloadedEvent = new SnsImageDownloadedEvent();
        wv wvVar = snsImageDownloadedEvent.f52156g;
        wvVar.f214503b = q84Var2;
        wvVar.f214504c = q84Var2.f408099d;
        wvVar.f214502a = 4;
        snsImageDownloadedEvent.e();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((WebSearchSnsImageLoadingUI$snsImageDownloadListener$2$1) ((n) this.f171668s).getValue()).dead();
        if (this.f171669t != 0) {
            j jVar = (j) n0.c(j.class);
            ((p) jVar).da().a(this.f171669t);
        }
        super.onDestroy();
    }

    public final void showLoading() {
        if (oj.C()) {
            ((MMAnimateView) findViewById(R.id.im6)).setImageResource(R.raw.websearch_dark_loading);
        } else {
            ((MMAnimateView) findViewById(R.id.im6)).setImageResource(R.raw.websearch_light_loading);
        }
    }
}
