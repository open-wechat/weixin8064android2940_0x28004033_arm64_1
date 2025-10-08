package com.tencent.mm.plugin.websearch.ui;

import ah0.v;
import android.os.Bundle;
import android.widget.Button;
import bo3.p;
import bv4.n0;
import c30.i;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import d30.c0;
import g73.a;
import kotlin.Metadata;
import mh4.l2;
import oi4.o0;
import oi4.p0;
import oi4.r0;
import oi4.s0;
import oi4.w0;
import oi4.y0;
import rd5.t0;
import sn0.g0;
import un4.b;
import un4.q;
import wq4.nh;
import wq4.sv3;
import wq4.wh;
import xm3.j;
import xm3.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/websearch/ui/WebSearchImageLoadingUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "ui-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class WebSearchImageLoadingUI extends MMActivity {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f171643t = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f171645f;

    /* renamed from: h, reason: collision with root package name */
    public long f171647h;

    /* renamed from: m, reason: collision with root package name */
    public int f171649m;

    /* renamed from: n, reason: collision with root package name */
    public long f171650n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f171651o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f171652p;

    /* renamed from: s, reason: collision with root package name */
    public long f171655s;

    /* renamed from: e, reason: collision with root package name */
    public final String f171644e = "MicroMsg.WebSearch.WebSearchImageLoadingUI";

    /* renamed from: g, reason: collision with root package name */
    public String f171646g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f171648i = "";

    /* renamed from: q, reason: collision with root package name */
    public boolean f171653q = true;

    /* renamed from: r, reason: collision with root package name */
    public final o0 f171654r = new o0(this);

    public final void K6() {
        m2.j(this.f171644e, "cancelDownloadImage isDownloading: %b, imgLocalId: %d, msgId: %d, talker: %s", Boolean.valueOf(this.f171651o), Long.valueOf(this.f171650n), Long.valueOf(this.f171645f), this.f171646g);
        if (this.f171651o || this.f171650n != 0) {
            ((i) ((c0) n0.c(c0.class))).getClass();
            c2.ga().g(this.f171650n, new a(this.f171645f, this.f171646g), 0, this.f171654r);
        }
    }

    public final void L6(int i16, String str, String str2, int i17, long j16) {
        v.J(null, new s0(str, this, i16, str2, i17, j16));
    }

    public final void M6(String str, long j16, int i16, String str2) {
        i8 i8VarN = g0.U0.n(str, j16);
        b bVar = new b();
        String str3 = i8VarN != null ? i8VarN.G : null;
        if (str3 == null) {
            str3 = "";
        }
        bVar.fromXml(str3);
        q qVarU = bVar.u();
        String strD = qVarU != null ? qVarU.D() : null;
        String str4 = strD != null ? strD : "";
        o oVar = new o();
        oVar.f425342c = j16;
        oVar.f425343d = str;
        oVar.f425340a = this.f171647h;
        oVar.f425346g = i16;
        oVar.f425347h = 4;
        wh whVar = new wh();
        oVar.f425348i = whVar;
        whVar.f413385d = o1.a(0);
        oVar.f425352m = this.f171653q;
        oVar.f425345f = str4;
        sv3 sv3VarI = l2.i();
        if (sv3VarI != null) {
            nh nhVar = new nh();
            oVar.f425349j = nhVar;
            nhVar.f405651e = sv3VarI.f410222d;
            nhVar.f405650d = sv3VarI.f410223e;
            nhVar.f405652f = sv3VarI.f410224f;
        }
        L6(2, str2, this.f171648i, 0, System.currentTimeMillis());
        long jMa = ((p) ((j) n0.c(j.class))).ma(oVar, new w0(this, str2));
        this.f171655s = jMa;
        if (jMa != 0) {
            L6(4, str2, this.f171648i, 0, System.currentTimeMillis());
        }
    }

    public final void N6(boolean z16) {
        if (this.f171645f == 0) {
            ((t0) t0.f344539d).B(new r0(this));
            return;
        }
        String strGa = ((p) ((j) n0.c(j.class))).ga(this.f171645f, this.f171646g, false);
        if (w6.k(strGa)) {
            showLoading();
            String str = this.f171646g;
            long j16 = this.f171645f;
            int i16 = this.f171649m;
            kotlin.jvm.internal.o.d(strGa);
            M6(str, j16, i16, strGa);
            ((Button) findViewById(R.id.dhe)).setOnClickListener(new oi4.t0(this, strGa));
            return;
        }
        if (!z16) {
            ((t0) t0.f344539d).B(new r0(this));
        } else {
            String str2 = this.f171646g;
            long j17 = this.f171645f;
            ((t0) t0.f344539d).a(new y0(str2, j17, this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9m;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        K6();
        L6(11, "", this.f171648i, 0, System.currentTimeMillis());
        this.f171652p = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new p0(this), R.raw.actionbar_icon_dark_back);
        setMMTitle("");
        this.f171645f = getIntent().getLongExtra("key_msg_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_msg_talker");
        this.f171646g = stringExtra != null ? stringExtra : "";
        this.f171647h = getIntent().getLongExtra("key_session_id", 0L);
        this.f171649m = getIntent().getIntExtra("key_scan_goods_request_type", 0);
        this.f171653q = getIntent().getBooleanExtra("key_upload_image_use_cdn_opt", true);
        String strC = es2.p.c(this.f171647h);
        kotlin.jvm.internal.o.f(strC, "getUnsignedLong(...)");
        this.f171648i = strC;
        N6(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f171655s != 0) {
            j jVar = (j) n0.c(j.class);
            ((p) jVar).da().a(this.f171655s);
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
