package com.tencent.mm.plugin.fts.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateFtsSearchDataEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
public class FTSDetailUI extends FTSBaseUI {

    /* renamed from: p, reason: collision with root package name */
    public int f129657p;

    /* renamed from: q, reason: collision with root package name */
    public int f129658q;

    /* renamed from: r, reason: collision with root package name */
    public final IListener f129659r = new IListener<UpdateFtsSearchDataEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.fts.ui.FTSDetailUI.1
        {
            this.__eventId = -1317958916;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((UpdateFtsSearchDataEvent) iEvent) == null) {
                return false;
            }
            FTSDetailUI.this.U6();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSDetailUI", "UpdateFtsSearchDataEvent", null);
            return false;
        }
    };

    /* renamed from: s, reason: collision with root package name */
    public a2 f129660s;

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129660s == null) {
            this.f129660s = new a2(t0Var, this.f129658q, this.f129657p);
        }
        return this.f129660s;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public String N6() {
        String strE = e3.e(this.f129658q);
        return strE == null ? getString(R.string.f46521y8) : strE;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.plugin.fts.ui.t0
    public void O4(View view, js2.g gVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129658q = getIntent().getIntExtra("detail_type", 0);
        this.f129657p = getIntent().getIntExtra("Search_Scene", 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45169bc2;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        String stringExtra = getIntent().getStringExtra("detail_query");
        this.f129597n = stringExtra;
        this.f129595i.getFtsEditText().n(stringExtra, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSDetailUI", "onCreate query=%s, searchType=%d, kvScene=%d", this.f129597n, Integer.valueOf(this.f129658q), Integer.valueOf(this.f129657p));
        U6();
        this.f129595i.getFtsEditText().g();
        this.f129659r.alive();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f129660s.g();
        this.f129659r.dead();
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).h();
        super.onDestroy();
    }
}
