package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.HashSet;
import wq4.aa4;
import wq4.bl;
import wq4.cl;
import wq4.z86;

/* loaded from: classes7.dex */
public class NewBizConversationUI extends MMActivity {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f194451y = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f194452e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f194453f;

    /* renamed from: g, reason: collision with root package name */
    public t8 f194454g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.storage.p3 f194455h;

    /* renamed from: i, reason: collision with root package name */
    public o55.r f194456i;

    /* renamed from: m, reason: collision with root package name */
    public String f194457m;

    /* renamed from: n, reason: collision with root package name */
    public String f194458n;

    /* renamed from: t, reason: collision with root package name */
    public long f194464t;

    /* renamed from: o, reason: collision with root package name */
    public int f194459o = 1;

    /* renamed from: p, reason: collision with root package name */
    public String f194460p = "";

    /* renamed from: q, reason: collision with root package name */
    public long f194461q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f194462r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f194463s = 0;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.r4 f194465u = com.tencent.mm.sdk.platformtools.r4.M("brandService");

    /* renamed from: v, reason: collision with root package name */
    public boolean f194466v = false;

    /* renamed from: w, reason: collision with root package name */
    public final tw4.t4 f194467w = new j8(this);

    /* renamed from: x, reason: collision with root package name */
    public final IListener f194468x = new IListener<AppActiveEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.conversation.NewBizConversationUI.19
        {
            this.__eventId = 2123042947;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            dl.q qVar;
            AppActiveEvent appActiveEvent = (AppActiveEvent) iEvent;
            if (appActiveEvent == null || (qVar = appActiveEvent.f51323g) == null || qVar.f213887a) {
                return false;
            }
            NewBizConversationUI.this.f194461q = 0L;
            return false;
        }
    };

    public static aa4 K6(NewBizConversationUI newBizConversationUI) {
        byte[] bArrJ = newBizConversationUI.f194465u.j(newBizConversationUI.P6());
        if (bArrJ != null) {
            try {
                aa4 aa4Var = new aa4();
                aa4Var.parseFrom(bArrJ);
                return aa4Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "getMenuEntryListInfo ex %s", e16.getMessage());
            }
        }
        return null;
    }

    public static boolean L6(NewBizConversationUI newBizConversationUI) {
        newBizConversationUI.getClass();
        com.tencent.mm.pluginsdk.model.c cVar = com.tencent.mm.pluginsdk.model.c.f178957a;
        z86 z86VarC = cVar.c();
        if (z86VarC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewBizConversationUI", "isOpenTimeLineSetting settingInfo is null", null);
            return com.tencent.mm.plugin.webview.core.r1.f171936a.a();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewBizConversationUI", "isOpenTimeLineSetting timelineSettingControlBit=%d", Integer.valueOf(z86VarC.f415848d));
        if (com.tencent.mm.plugin.webview.core.r1.f171936a.a()) {
            return true;
        }
        return cVar.e(z86VarC.f415848d);
    }

    public static void M6(NewBizConversationUI newBizConversationUI, String str, boolean z16) {
        newBizConversationUI.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "gotoWebView url is null!", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("KRightBtn", z16);
        oq4.l.j(newBizConversationUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void N6() {
        removeAllOptionMenu();
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        if (!mh4.l2.l()) {
            addIconOptionMenu(1, R.string.jzr, R.raw.actionbar_icon_dark_search, new k8(this));
        }
        if (gk1.n.f247871a.b()) {
            return;
        }
        ((sj1.u) rg0.j1.s(sj1.u.class)).getClass();
        String strO6 = O6();
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f194465u;
        int iN = r4Var.n(strO6, 0);
        boolean z16 = iN == 1 && r4Var.i("NeedShowPayActionBarRedDot", true);
        addIconOptionMenu(0, R.string.w_, R.raw.actionbar_icon_dark_more, z16, new n8(this, z16, iN, true));
    }

    public final String O6() {
        return (rg0.j1.a() ? rg0.j1.b().j() : "") + ":PaySubscribeEntryOpen";
    }

    public final String P6() {
        return (rg0.j1.a() ? rg0.j1.b().j() : "") + ":MenuEntryListInfo";
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d1c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(this.f194458n);
        setBackBtn(new p8(this));
        setTitleBarDoubleClickListener(new q8(this));
        this.f194453f = (ListView) findViewById(R.id.odk);
        TextView textView = (TextView) findViewById(R.id.dfo);
        this.f194452e = textView;
        textView.setText(R.string.c0u);
        this.f194454g = new t8(this, this.f194457m, new s8(this));
        this.f194454g.getClass();
        this.f194453f.setAdapter((ListAdapter) this.f194454g);
        this.f194456i = new o55.r(this);
        this.f194453f.setOnItemClickListener(new d8(this));
        this.f194453f.setOnTouchListener(new e8(this));
        this.f194453f.setOnItemLongClickListener(new f8(this));
        this.f194454g.getClass();
        this.f194454g.getClass();
        this.f194454g.getClass();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        String str = this.f194460p;
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f194460p = "";
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "onCreate acc not ready!!!", null);
            finish();
            return;
        }
        this.f194464t = getIntent().getLongExtra("biz_time_line_line_session_id", 0L);
        this.f194459o = getIntent().getIntExtra("biz_enter_source", 1);
        this.f194457m = "officialaccounts";
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11404, 0, 0, 0, 0, 0, Long.valueOf(this.f194464t), Integer.valueOf((int) (System.currentTimeMillis() / 1000)), Integer.valueOf(this.f194459o), "", 0, 0, 0);
        String stringExtra = getIntent().getStringExtra("enterprise_biz_display_name");
        this.f194458n = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.f194458n = getString(R.string.ajg);
        }
        initView();
        N6();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bl();
        lVar.f66575b = new cl();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/bizstrategy";
        lVar.f66577d = 1806;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((bl) oVarA.f66620a.f66594a).f395659d = 321;
        com.tencent.mm.modelbase.c3.d(oVarA, new o8(this), false);
        ((ht4.y0) nt0.n8.b().s()).a(this.f194454g);
        this.f194461q = System.currentTimeMillis();
        this.f194468x.alive();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f194460p, true);
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewBizConversationUI", "onCreateContextMenu, contact is null, talker = " + this.f194460p, null);
            return;
        }
        String strL2 = d3VarN.l2();
        if (strL2.toLowerCase().endsWith("@chatroom") && com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.S0())) {
            strL2 = getString(R.string.b5v);
        }
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        contextMenu.setHeaderTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(this, strL2));
        if (d3VarN.u2()) {
            if (d3VarN.z2()) {
                contextMenu.add(adapterContextMenuInfo.position, 1, 0, R.string.aje);
            } else {
                contextMenu.add(adapterContextMenuInfo.position, 1, 0, R.string.ajd);
            }
            contextMenu.add(adapterContextMenuInfo.position, 2, 0, R.string.gqb);
        }
        contextMenu.add(adapterContextMenuInfo.position, 3, 0, R.string.gqi);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.e().j(new r8(this));
        this.f194468x.dead();
        if (rg0.j1.a()) {
            ((ht4.y0) nt0.n8.b().s()).e(this.f194454g);
        }
        t8 t8Var = this.f194454g;
        if (t8Var != null) {
            t8Var.E();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewBizConversationUI", "on pause", null);
        t8 t8Var = this.f194454g;
        if (t8Var != null) {
            t8Var.F();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        t8 t8Var = this.f194454g;
        if (t8Var != null) {
            t8Var.G();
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
