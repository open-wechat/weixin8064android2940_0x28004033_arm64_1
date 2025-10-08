package com.tencent.mm.ui.brandservice;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.conversation.b8;
import dl.q;
import ht4.y0;
import java.util.HashSet;
import nt0.n8;
import o55.r;
import rg0.j1;
import tw4.t4;
import x90.x;

/* loaded from: classes7.dex */
public class BrandServiceNotifyUI extends MMActivity {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f186405y = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f186406e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f186407f;

    /* renamed from: g, reason: collision with root package name */
    public l f186408g;

    /* renamed from: h, reason: collision with root package name */
    public p3 f186409h;

    /* renamed from: i, reason: collision with root package name */
    public r f186410i;

    /* renamed from: m, reason: collision with root package name */
    public String f186411m;

    /* renamed from: n, reason: collision with root package name */
    public String f186412n;

    /* renamed from: t, reason: collision with root package name */
    public long f186418t;

    /* renamed from: o, reason: collision with root package name */
    public int f186413o = 1;

    /* renamed from: p, reason: collision with root package name */
    public String f186414p = "";

    /* renamed from: q, reason: collision with root package name */
    public long f186415q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f186416r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f186417s = 0;

    /* renamed from: u, reason: collision with root package name */
    public final r4 f186419u = r4.M("brandService_accounts");

    /* renamed from: v, reason: collision with root package name */
    public boolean f186420v = false;

    /* renamed from: w, reason: collision with root package name */
    public final t4 f186421w = new g(this);

    /* renamed from: x, reason: collision with root package name */
    public final IListener f186422x = new IListener<AppActiveEvent>(b0.f50648d) { // from class: com.tencent.mm.ui.brandservice.BrandServiceNotifyUI.20
        {
            this.__eventId = 2123042947;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            q qVar;
            AppActiveEvent appActiveEvent = (AppActiveEvent) iEvent;
            if (appActiveEvent == null || (qVar = appActiveEvent.f51323g) == null || qVar.f213887a) {
                return false;
            }
            BrandServiceNotifyUI.this.f186415q = 0L;
            return false;
        }
    };

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d1c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(this.f186412n);
        setBackBtn(new h(this));
        setTitleBarDoubleClickListener(new i(this));
        this.f186407f = (ListView) findViewById(R.id.odk);
        TextView textView = (TextView) findViewById(R.id.dfo);
        this.f186406e = textView;
        textView.setText(R.string.mfw);
        this.f186408g = new l(this, this.f186411m, new k(this));
        this.f186408g.getClass();
        this.f186407f.setAdapter((ListAdapter) this.f186408g);
        this.f186410i = new r(this);
        this.f186407f.setOnItemClickListener(new a(this));
        this.f186407f.setOnTouchListener(new b(this));
        this.f186407f.setOnItemLongClickListener(new c(this));
        this.f186408g.getClass();
        this.f186408g.getClass();
        this.f186408g.getClass();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        String str = this.f186414p;
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f186414p = "";
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!j1.a()) {
            m2.e("MicroMsg.BrandServiceConversationUI", "onCreate acc not ready!!!", null);
            finish();
            return;
        }
        this.f186418t = getIntent().getLongExtra("biz_time_line_line_session_id", 0L);
        this.f186413o = getIntent().getIntExtra("biz_enter_source", 1);
        this.f186411m = "service_officialaccounts";
        String stringExtra = getIntent().getStringExtra("enterprise_biz_display_name");
        this.f186412n = stringExtra;
        if (x8.K0(stringExtra)) {
            this.f186412n = getString(R.string.m7b);
        }
        initView();
        ((y0) n8.b().s()).a(this.f186408g);
        this.f186415q = System.currentTimeMillis();
        this.f186422x.alive();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        d3 d3VarN = ((o3) n8.b().r()).n(this.f186414p, true);
        if (d3VarN == null) {
            m2.e("MicroMsg.BrandServiceConversationUI", "onCreateContextMenu, contact is null, talker = " + this.f186414p, null);
            return;
        }
        String strL2 = d3VarN.l2();
        if (strL2.toLowerCase().endsWith("@chatroom") && x8.K0(d3VarN.S0())) {
            strL2 = getString(R.string.b5v);
        }
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        ((w90.e) ((x) n0.c(x.class))).getClass();
        contextMenu.setHeaderTitle(a0.i(this, strL2));
        if (d3VarN.u2()) {
            contextMenu.add(adapterContextMenuInfo.position, 2, 0, R.string.gqb);
        }
        contextMenu.add(adapterContextMenuInfo.position, 3, 0, R.string.gqi);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.e().j(new j(this));
        this.f186422x.dead();
        if (j1.a()) {
            ((y0) n8.b().s()).e(this.f186408g);
        }
        l lVar = this.f186408g;
        if (lVar != null) {
            lVar.E();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.BrandServiceConversationUI", "on pause", null);
        l lVar = this.f186408g;
        if (lVar != null) {
            lVar.F();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        l lVar = this.f186408g;
        if (lVar != null) {
            lVar.G();
        }
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.addAll(super.importUIComponents());
        hashSet.add(b8.class);
    }
}
