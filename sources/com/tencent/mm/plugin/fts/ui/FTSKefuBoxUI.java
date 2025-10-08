package com.tencent.mm.plugin.fts.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateFtsSearchDataEvent;
import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/fts/ui/FTSKefuBoxUI;", "Lcom/tencent/mm/plugin/fts/ui/FTSBaseUI;", "<init>", "()V", "ui-fts_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FTSKefuBoxUI extends FTSBaseUI {

    /* renamed from: q, reason: collision with root package name */
    public int f129663q;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f129665s;

    /* renamed from: t, reason: collision with root package name */
    public d2 f129666t;

    /* renamed from: p, reason: collision with root package name */
    public final String f129662p = "MicroMsg.FTS.FTSDetailUI";

    /* renamed from: r, reason: collision with root package name */
    public HashSet f129664r = new HashSet();

    public FTSKefuBoxUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f129665s = new IListener<UpdateFtsSearchDataEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.ui.FTSKefuBoxUI$mUpdateFtsSearchDataEvent$1
            {
                this.__eventId = -1317958916;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateFtsSearchDataEvent event = (UpdateFtsSearchDataEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FTSKefuBoxUI fTSKefuBoxUI = this.f129667d;
                fTSKefuBoxUI.U6();
                com.tencent.mm.sdk.platformtools.m2.j(fTSKefuBoxUI.f129662p, "UpdateFtsSearchDataEvent", null);
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129666t == null) {
            this.f129666t = new d2(t0Var, this.f129664r, this.f129663q);
        }
        return this.f129666t;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.plugin.fts.ui.t0
    public void O4(View view, js2.g gVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129663q = getIntent().getIntExtra("Search_Scene", 0);
        int intExtra = getIntent().getIntExtra("box_search_type", 0);
        if (intExtra == 1) {
            this.f129664r = ph5.p1.b(12291, 12292);
        } else {
            if (intExtra != 2) {
                return;
            }
            this.f129664r = ph5.p1.b(12289, 12290);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45169bc2;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        this.f129597n = "";
        this.f129595i.getFtsEditText().n("", null);
        this.f129595i.getFtsEditText().g();
        this.f129665s.alive();
        KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct = new KFContactSessionSearchLogStruct();
        kFContactSessionSearchLogStruct.q(ts2.j.f366824c);
        kFContactSessionSearchLogStruct.f55709d = 3L;
        kFContactSessionSearchLogStruct.f55710e = ts2.j.f366823b;
        kFContactSessionSearchLogStruct.p(ts2.j.f366825d);
        kFContactSessionSearchLogStruct.f55712g = ts2.j.f366826e;
        kFContactSessionSearchLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct.m(), null);
        this.f129595i.getFtsEditText().m();
        ah0.v.T(500L, new e2(this));
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d2 d2Var = this.f129666t;
        if (d2Var != null) {
            d2Var.g();
        }
        this.f129665s.dead();
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).h();
        super.onDestroy();
    }
}
