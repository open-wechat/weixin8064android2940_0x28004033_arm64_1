package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.finder.live.widget.nr;
import com.tencent.mm.plugin.finder.live.widget.or;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import wq4.aj1;
import wq4.oz5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderLivePostHelperUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLivePostHelperUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.vd f120938s;

    /* renamed from: t, reason: collision with root package name */
    public or f120939t;

    /* renamed from: u, reason: collision with root package name */
    public ProgressBar f120940u;

    /* renamed from: v, reason: collision with root package name */
    public int f120941v;

    /* renamed from: w, reason: collision with root package name */
    public final IListener f120942w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f120943x;

    public FinderLivePostHelperUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f120942w = new IListener<WalletRealNameResultNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.FinderLivePostHelperUI$realnameNotifyListener$1
            {
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletRealNameResultNotifyEvent event = (WalletRealNameResultNotifyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dead();
                int i16 = event.f52314g.f214693a;
                FinderLivePostHelperUI finderLivePostHelperUI = this.f120944d;
                if (i16 == -1) {
                    finderLivePostHelperUI.X6(finderLivePostHelperUI.f120941v);
                    finderLivePostHelperUI.f120941v = 0;
                } else {
                    or orVar = finderLivePostHelperUI.f120939t;
                    if (orVar == null) {
                        kotlin.jvm.internal.o.o("precheck");
                        throw null;
                    }
                    orVar.g(false, finderLivePostHelperUI.f120941v);
                    finderLivePostHelperUI.f120941v = 0;
                }
                return false;
            }
        };
        this.f120943x = oh5.h.a(new i8(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object U6(com.tencent.mm.plugin.finder.ui.FinderLivePostHelperUI r24, kotlin.coroutines.Continuation r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderLivePostHelperUI.U6(com.tencent.mm.plugin.finder.ui.FinderLivePostHelperUI, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void V6(FinderLivePostHelperUI finderLivePostHelperUI, String str, int i16) {
        ProgressBar progressBar = finderLivePostHelperUI.f120940u;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("progressBar");
            throw null;
        }
        progressBar.setVisibility(0);
        Intent intent = new Intent();
        intent.putExtra("open_custom_style_url", true);
        intent.putExtra("forceHideShare", true);
        intent.putExtra("show_native_web_view", true);
        intent.putExtra("rawUrl", str);
        intent.putExtra("screen_orientation", 1);
        oq4.l.n(finderLivePostHelperUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, i16);
    }

    public final Object W6(Continuation continuation) throws Resources.NotFoundException {
        ((com.tencent.mm.plugin.finder.assist.i9) ((oh5.n) this.f120943x).getValue()).b();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        String string = getContext().getResources().getString(R.string.e6a);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
        r1Var.g(string);
        r1Var.m(R.string.f46425vi);
        r1Var.a(true);
        r1Var.e(new e8(rVar));
        r1Var.o();
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final void X6(int i16) {
        if (i16 == 1) {
            or orVar = this.f120939t;
            if (orVar == null) {
                kotlin.jvm.internal.o.o("precheck");
                throw null;
            }
            if (!orVar.f112752y) {
                LifecycleScope uICScope = getUICScope();
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.l.d(uICScope, kotlinx.coroutines.internal.b0.f293133a, null, new m8(this, i16, null), 2, null);
                return;
            }
        }
        or orVar2 = this.f120939t;
        if (orVar2 != null) {
            orVar2.g(true, i16);
        } else {
            kotlin.jvm.internal.o.o("precheck");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ax5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", "onActivityResult requestCode:10000, resultCode:" + i17, null);
        if (i16 == 10000) {
            Intent intent2 = new Intent();
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            if (i17 == -1 && bundleExtra != null) {
                String string = bundleExtra.getString("go_next", "");
                String string2 = bundleExtra.getString("result_json");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                    int i18 = new lf0.g(string2).getInt("code");
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", "onActivityResult nextStep:" + string + ", code:" + i18, null);
                    if (kotlin.jvm.internal.o.b(string, "roomlive_verify") && i18 == 0) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VERIFY_BOOLEAN_SYNC, Boolean.TRUE);
                        intent2.putExtra("FACE_VERIFY_RESULT", 1);
                    }
                }
            }
            setResult(-1, intent2);
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        if (i16 != 10001) {
            if (i16 != 40001) {
                or orVar = this.f120939t;
                if (orVar == null) {
                    kotlin.jvm.internal.o.o("precheck");
                    throw null;
                }
                if (i16 == 10123 && i17 == -1) {
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PRECHECK_BOOLEAN_SYNC;
                    Boolean bool = Boolean.TRUE;
                    r2VarD.x(y2Var, bool);
                    orVar.f112750w = true;
                    if (orVar.f112751x || orVar.f112753z || orVar.A) {
                        orVar.d();
                        return;
                    }
                    di5.l lVar = orVar.f112740m;
                    if (lVar != null) {
                        lVar.invoke(bool);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundleExtra2 = intent != null ? intent.getBundleExtra("result_data") : null;
        if (i17 == -1 && bundleExtra2 != null) {
            String string3 = bundleExtra2.getString("go_next", "");
            String string4 = bundleExtra2.getString("result_json");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
                int i19 = new lf0.g(string4).getInt("code");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", "onActivityResult precheckTypeCache:" + this.f120941v + " nextStep:" + string3 + ", code:" + i19, null);
                if (kotlin.jvm.internal.o.b(string3, "roomlive_verify") && i19 == 0) {
                    X6(this.f120941v);
                    this.f120941v = 0;
                    return;
                }
            }
        }
        or orVar2 = this.f120939t;
        if (orVar2 == null) {
            kotlin.jvm.internal.o.o("precheck");
            throw null;
        }
        orVar2.g(false, this.f120941v);
        this.f120941v = 0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        aj1 aj1Var;
        oz5 oz5Var;
        super.onCreate(bundle);
        hideTitleView();
        View viewFindViewById = findViewById(R.id.fg7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120938s = new com.tencent.mm.plugin.finder.live.widget.vd(viewFindViewById, null, null, null, 14, null);
        View viewFindViewById2 = findViewById(R.id.fgp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        or orVar = new or((ViewGroup) viewFindViewById2);
        this.f120939t = orVar;
        orVar.f112739i = new k8(this);
        orVar.f112740m = new l8(this);
        View viewFindViewById3 = findViewById(R.id.f4o);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f120940u = (ProgressBar) viewFindViewById3;
        int intExtra = getIntent().getIntExtra("LIVE_HELP_TYPE", 0);
        try {
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("LIVE_ERROR_PAGE");
            com.tencent.mm.protobuf.f from = byteArrayExtra != null ? new aj1().parseFrom(byteArrayExtra) : null;
            aj1Var = from instanceof aj1 ? (aj1) from : null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLivePostHelperUI", "#initIntent " + e16, null);
            aj1Var = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", "type:" + intExtra, null);
        if (intExtra == 1) {
            String stringExtra = getIntent().getStringExtra("FACE_VERIFY_URL");
            kotlin.jvm.internal.o.d(stringExtra);
            com.tencent.mm.plugin.finder.live.widget.vd vdVar = this.f120938s;
            if (vdVar != null) {
                com.tencent.mm.plugin.finder.live.widget.vd.d(vdVar, 2, null, 0, new g8(this, stringExtra), 6, null);
                return;
            } else {
                kotlin.jvm.internal.o.o("exception");
                throw null;
            }
        }
        if (intExtra == 2 || intExtra == 3) {
            com.tencent.mm.plugin.finder.live.widget.vd vdVar2 = this.f120938s;
            if (vdVar2 != null) {
                com.tencent.mm.plugin.finder.live.widget.vd.d(vdVar2, 1, aj1Var, 0, new h8(this), 4, null);
                return;
            } else {
                kotlin.jvm.internal.o.o("exception");
                throw null;
            }
        }
        if (intExtra != 11) {
            return;
        }
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("PRECHECK_SPAMRISK");
        if (byteArrayExtra2 != null) {
            oz5Var = new oz5();
            oz5Var.parseFrom(byteArrayExtra2);
        } else {
            oz5Var = null;
        }
        if (oz5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLivePostHelperUI", "LIVE_PRECHECK error, spamRisk is empty!", null);
            finish();
            return;
        }
        int intExtra2 = getIntent().getIntExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", 0);
        long longExtra = getIntent().getLongExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", 0L);
        or orVar2 = this.f120939t;
        if (orVar2 == null) {
            kotlin.jvm.internal.o.o("precheck");
            throw null;
        }
        int intExtra3 = getIntent().getIntExtra("PRECHECK_USERFLAG", 0);
        orVar2.B = intExtra2;
        orVar2.C = longExtra;
        ah0.v.V(new nr(orVar2, intExtra3, oz5Var));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ProgressBar progressBar = this.f120940u;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("progressBar");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ProgressBar progressBar = this.f120940u;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("progressBar");
            throw null;
        }
    }
}
