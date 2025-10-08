package com.tencent.mm.plugin.traceroute.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NetworkDiagnoseResultEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.yk;
import java.util.ArrayList;
import nt0.n8;
import nt0.z9;
import tw4.e1;

/* loaded from: classes10.dex */
public class NetworkDiagnoseAllInOneUI extends MMActivity implements View.OnClickListener {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f165308z = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f165309e;

    /* renamed from: f, reason: collision with root package name */
    public Button f165310f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f165311g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f165312h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f165313i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f165314m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f165315n;

    /* renamed from: o, reason: collision with root package name */
    public r3 f165316o;

    /* renamed from: p, reason: collision with root package name */
    public int f165317p;

    /* renamed from: q, reason: collision with root package name */
    public String f165318q;

    /* renamed from: r, reason: collision with root package name */
    public IListener f165319r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f165320s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f165321t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f165322u;

    /* renamed from: v, reason: collision with root package name */
    public ru0.e f165323v;

    /* renamed from: w, reason: collision with root package name */
    public ru0.c f165324w;

    /* renamed from: x, reason: collision with root package name */
    public e4 f165325x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f165326y;

    /* renamed from: com.tencent.mm.plugin.traceroute.ui.NetworkDiagnoseAllInOneUI$1, reason: invalid class name */
    class AnonymousClass1 extends IListener<NetworkDiagnoseResultEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 829538561;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16;
            yk ykVar = ((NetworkDiagnoseResultEvent) iEvent).f51873g;
            int i17 = ykVar.f214654b;
            int i18 = ykVar.f214653a;
            int i19 = 2;
            NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI = NetworkDiagnoseAllInOneUI.this;
            if (i17 == 0) {
                networkDiagnoseAllInOneUI.f165317p = 33;
                networkDiagnoseAllInOneUI.f165320s = i18 == 0;
            } else if (i17 == 1) {
                networkDiagnoseAllInOneUI.f165317p = 66;
                networkDiagnoseAllInOneUI.f165321t = i18 == 0;
            } else if (i17 == 2) {
                networkDiagnoseAllInOneUI.f165322u = i18 == 0;
            }
            int i26 = networkDiagnoseAllInOneUI.f165309e;
            if (ykVar.f214655c) {
                networkDiagnoseAllInOneUI.f165317p = 100;
                x3.h(new a(this));
                networkDiagnoseAllInOneUI.f165318q = ykVar.f214656d;
                i16 = 1000;
                if (!networkDiagnoseAllInOneUI.f165320s) {
                    i19 = networkDiagnoseAllInOneUI.f165321t ? 4 : networkDiagnoseAllInOneUI.f165322u ? 5 : 3;
                }
            } else {
                i19 = i26;
                i16 = 0;
            }
            x3.i(new b(this, i19), i16);
            return false;
        }
    }

    public final void K6() {
        m2.j("MicroMsg.NetworkDiagnoseAllInOneUI", "refreshUI, state:%d", Integer.valueOf(this.f165309e));
        switch (this.f165309e) {
            case 0:
            case 1:
                this.f165313i.setImageResource(R.raw.network_diagnose_work);
                this.f165314m.setText(getString(R.string.bpi, Integer.valueOf(this.f165317p)));
                this.f165315n.setText(R.string.bpa);
                this.f165310f.setVisibility(4);
                this.f165312h.setVisibility(4);
                break;
            case 2:
                this.f165313i.setImageResource(R.raw.network_diagnose_work);
                this.f165314m.setText(R.string.bpm);
                this.f165315n.setText(R.string.bpd);
                this.f165310f.setVisibility(0);
                this.f165312h.setVisibility(4);
                break;
            case 3:
                Intent intent = new Intent();
                intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, R.string.f46471wu);
                intent.putExtra("rawUrl", getString(R.string.h7h));
                intent.putExtra("showShare", false);
                oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent, null);
                L6(false);
                finish();
                break;
            case 4:
                this.f165313i.setImageResource(R.raw.network_diagnose_fail);
                this.f165314m.setText(R.string.bpl);
                this.f165315n.setText(R.string.bpb);
                this.f165310f.setVisibility(0);
                this.f165310f.setText(R.string.bp8);
                this.f165312h.setVisibility(0);
                break;
            case 5:
                this.f165313i.setImageResource(R.raw.network_diagnose_fail);
                this.f165314m.setText(R.string.bpj);
                this.f165315n.setText(R.string.bpb);
                this.f165310f.setVisibility(0);
                this.f165310f.setText(R.string.bp8);
                this.f165312h.setVisibility(0);
                break;
            case 6:
                this.f165313i.setImageResource(R.raw.network_diagnose_feedback);
                this.f165314m.setText(R.string.bpk);
                this.f165315n.setText(R.string.bpc);
                this.f165310f.setVisibility(0);
                this.f165310f.setText(R.string.bp7);
                this.f165312h.setVisibility(4);
                break;
        }
    }

    public final void L6(boolean z16) {
        if (x8.K0(this.f165318q)) {
            return;
        }
        m2.j("MicroMsg.NetworkDiagnoseAllInOneUI", "submit action, bSendLoaction:%b", Boolean.valueOf(z16));
        if (!z16) {
            g0.INSTANCE.kvStat(14533, "," + this.f165318q);
            return;
        }
        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
        if (pp4.u.a(this, "android.permission.ACCESS_FINE_LOCATION", 71, "", "")) {
            this.f165316o = e1.P(this, getString(R.string.f46545yv), getString(R.string.bpo), true, true, null);
            this.f165310f.setEnabled(false);
            if (this.f165323v == null) {
                ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
                this.f165323v = ru0.p.d();
            }
            ((ru0.p) this.f165323v).j(this.f165324w, true, false, false);
            c1.e(22, 10);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c7i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseAllInOneUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f165309e;
        if ((i16 == 5 || i16 == 4) && view == this.f165310f) {
            L6(true);
        } else {
            L6(false);
            finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseAllInOneUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        setMMTitle("");
        getSupportActionBar().o();
        Intent intent = getIntent();
        this.f165309e = intent.getIntExtra("diagnose_state", 0);
        this.f165317p = intent.getIntExtra("diagnose_percent", 1);
        this.f165318q = intent.getStringExtra("diagnose_kvInfo");
        m2.j("MicroMsg.NetworkDiagnoseAllInOneUI", "get state: %d percent: %d, kv: %s", Integer.valueOf(this.f165309e), Integer.valueOf(this.f165317p), this.f165318q);
        if (this.f165309e == 0) {
            this.f165309e = 1;
            m2.j("MicroMsg.NetworkDiagnoseAllInOneUI", "start diagnose", null);
            n8.e().g(new z9(new g(this), null));
        }
        this.f165310f = (Button) findViewById(R.id.cy7);
        this.f165311g = (TextView) findViewById(R.id.cy5);
        this.f165312h = (TextView) findViewById(R.id.f40698cy4);
        this.f165313i = (ImageView) findViewById(R.id.cy9);
        this.f165314m = (TextView) findViewById(R.id.cy_);
        this.f165315n = (TextView) findViewById(R.id.cy6);
        this.f165311g.setOnClickListener(this);
        this.f165310f.setOnClickListener(this);
        this.f165312h.setOnClickListener(this);
        K6();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);
        this.f165319r = anonymousClass1;
        anonymousClass1.alive();
        this.f165324w = new e(this);
        e4 e4Var = new e4(new f(this), true);
        this.f165325x = e4Var;
        int i16 = this.f165309e;
        if (i16 == 0 || i16 == 1) {
            e4Var.c(1000L, 1000L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f165319r.dead();
        ru0.e eVar = this.f165323v;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f165324w);
            this.f165323v = null;
        }
        e4 e4Var = this.f165325x;
        if (e4Var != null) {
            e4Var.d();
            this.f165325x = null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        m2.j("MicroMsg.NetworkDiagnoseAllInOneUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 71) {
            return;
        }
        if (iArr[0] == 0) {
            L6(true);
        } else {
            e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.hh9), false, new h(this), new i(this));
        }
    }
}
