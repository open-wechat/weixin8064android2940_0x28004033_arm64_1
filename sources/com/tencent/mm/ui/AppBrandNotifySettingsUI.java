package com.tencent.mm.ui;

import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandNotifyMessageStatusChangedEvent;
import com.tencent.mm.autogen.events.UpdateAppBrandNotifyMessageEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.oz;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.g27;
import wq4.hj3;
import wq4.ij3;
import wq4.pq5;

/* loaded from: classes7.dex */
public class AppBrandNotifySettingsUI extends MMActivity {

    /* renamed from: n */
    public static final /* synthetic */ int f184983n = 0;

    /* renamed from: e */
    public ListView f184984e;

    /* renamed from: f */
    public h1 f184985f;

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.r3 f184986g;

    /* renamed from: h */
    public DataSetObserver f184987h;

    /* renamed from: i */
    public String f184988i;

    /* renamed from: m */
    public final IListener f184989m = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);

    /* renamed from: com.tencent.mm.ui.AppBrandNotifySettingsUI$1 */
    public class AnonymousClass1 extends IListener<AppBrandNotifyMessageStatusChangedEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1390647424;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandNotifyMessageStatusChangedEvent appBrandNotifyMessageStatusChangedEvent = (AppBrandNotifyMessageStatusChangedEvent) iEvent;
            AppBrandNotifySettingsUI appBrandNotifySettingsUI = AppBrandNotifySettingsUI.this;
            if (appBrandNotifySettingsUI.f184985f == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNotifySettingsUI", "change notify preferent status by event", null);
            com.tencent.mm.plugin.appbrand.service.z4 z4Var = (com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class);
            for (int i16 = 0; i16 < appBrandNotifySettingsUI.f184985f.getCount(); i16++) {
                c1 c1Var = (c1) appBrandNotifySettingsUI.f184985f.f195617e.get(i16);
                if (c1Var != null) {
                    h21.b5 b5VarDa = ((h21.m3) z4Var).da(c1Var.f186446a);
                    if (b5VarDa == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandNotifySettingsUI", "can't find local record, username:%s", c1Var.f186446a);
                    } else {
                        String str = b5VarDa.field_appId;
                        if (str == null) {
                            str = "";
                        }
                        if (str.equals(appBrandNotifyMessageStatusChangedEvent.f51328g.f214307a)) {
                            c1Var.f186449d = appBrandNotifyMessageStatusChangedEvent.f51328g.f214308b;
                        }
                    }
                }
            }
            appBrandNotifySettingsUI.runOnUiThread(new u0(this));
            return true;
        }
    }

    public static void K6(AppBrandNotifySettingsUI appBrandNotifySettingsUI, LinkedList linkedList) {
        appBrandNotifySettingsUI.getClass();
        if (linkedList == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNotifySettingsUI", "saveNotifyMessageResult, configList is null or empty", null);
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            g27 g27Var = (g27) it.next();
            if (g27Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandNotifySettingsUI", "scene end, item is null", null);
            } else {
                UpdateAppBrandNotifyMessageEvent updateAppBrandNotifyMessageEvent = new UpdateAppBrandNotifyMessageEvent();
                String str = g27Var.f399580d;
                oz ozVar = updateAppBrandNotifyMessageEvent.f52251g;
                ozVar.f213797a = str;
                ozVar.f213798b = g27Var.f399581e == 0;
                updateAppBrandNotifyMessageEvent.e();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ic;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f184988i = intent.getStringExtra("report_session_id");
        String stringExtra = intent.getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (TextUtils.isEmpty(stringExtra)) {
            setMMTitle(R.string.b11);
        } else {
            setMMTitle(stringExtra);
        }
        setBackBtn(new v0(this));
        this.f184984e = (ListView) findViewById(R.id.i3y);
        h1 h1Var = new h1(getLayoutInflater());
        this.f184985f = h1Var;
        this.f184984e.setAdapter((ListAdapter) h1Var);
        this.f184986g = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new w0(this));
        x0 x0Var = new x0(this);
        this.f184987h = x0Var;
        this.f184985f.registerDataSetObserver(x0Var);
        rg0.j1.b().h();
        ((vt0.a) ((vt0.h0) bv4.n0.c(vt0.h0.class))).getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hj3();
        lVar.f66575b = new ij3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getwxamsgconfig";
        lVar.f66577d = 357;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.c3.e(lVar.a(), new a1(this), true, this);
        this.f184989m.alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.plugin.appbrand.service.z4 z4Var = (com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.f184985f.f195618f;
        if (linkedList2 != null && !linkedList2.isEmpty()) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                c1 c1Var = (c1) it.next();
                g27 g27Var = new g27();
                h21.b5 b5VarDa = ((h21.m3) z4Var).da(c1Var.f186446a);
                if (b5VarDa == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNotifySettingsUI", "get attribute fail, username: %s", c1Var.f186446a);
                } else {
                    String str = b5VarDa.field_appId;
                    boolean z16 = c1Var.f186449d;
                    g27Var.f399580d = str;
                    g27Var.f399581e = z16 ? 1 : 0;
                    linkedList.add(g27Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19724, 1, 5, 0, 0, 0, null, 0, 0, 0, str, null, null, null, 0, null, null, 0, null, null, this.f184988i);
                }
            }
        }
        if (!linkedList.isEmpty()) {
            pq5 pq5Var = new pq5();
            pq5Var.f407575d = linkedList;
            pq5Var.f407576e = 1;
            com.tencent.mm.modelbase.c3.d(((vt0.a) ((vt0.h0) bv4.n0.c(vt0.h0.class))).aa(pq5Var), new y0(this, linkedList), true);
        }
        this.f184985f.unregisterDataSetObserver(this.f184987h);
        this.f184989m.dead();
        super.onDestroy();
    }
}
