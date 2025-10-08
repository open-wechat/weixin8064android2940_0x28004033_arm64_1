package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchTipActionStruct;
import com.tencent.mm.plugin.appbrand.shortlink.cgi.WxaShortLinkInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import wq4.mz;
import wq4.nz;

@tw4.a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/AppBrandCheckWxaShortLinkUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class AppBrandCheckWxaShortLinkUI extends MMActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f84106h = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f84107e;

    /* renamed from: f, reason: collision with root package name */
    public Runnable f84108f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f84109g = new AtomicBoolean(false);

    public void K6(int i16, WxaShortLinkInfo shortLinkInfo) {
        kotlin.jvm.internal.o.g(shortLinkInfo, "shortLinkInfo");
        WCTopicSearchTipActionStruct wCTopicSearchTipActionStruct = new WCTopicSearchTipActionStruct();
        wCTopicSearchTipActionStruct.f59249g = i16;
        wCTopicSearchTipActionStruct.f59251i = wCTopicSearchTipActionStruct.b("appid", shortLinkInfo.f83679d, true);
        wCTopicSearchTipActionStruct.f59248f = wCTopicSearchTipActionStruct.b(StateEvent.Name.MESSAGE, getIntent().getStringExtra(StateEvent.Name.MESSAGE), true);
        wCTopicSearchTipActionStruct.f59246d = wCTopicSearchTipActionStruct.b("requestid", getIntent().getStringExtra("requestId"), true);
        try {
            wCTopicSearchTipActionStruct.f59247e = Integer.parseInt(getIntent().getStringExtra("scene_for_report"));
        } catch (Exception unused) {
        }
        wCTopicSearchTipActionStruct.f59250h = 1;
        wCTopicSearchTipActionStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "reportForDialogWxaTag toShowString = " + wCTopicSearchTipActionStruct.n(), null);
    }

    public final bc1.a L6(com.tencent.mm.pluginsdk.ui.span.j1 j1Var) {
        kotlin.jvm.internal.o.g(j1Var, "<this>");
        switch (j1Var.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return bc1.a.f14151e;
            case 4:
                return bc1.a.f14152f;
            default:
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                return bc1.a.f14150d;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44021bp;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        Intent intent = getIntent();
        String link = intent != null ? intent.getStringExtra("url") : null;
        Intent intent2 = getIntent();
        String stringExtra = intent2 != null ? intent2.getStringExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : null;
        Intent intent3 = getIntent();
        Boolean boolValueOf = intent3 != null ? Boolean.valueOf(intent3.getBooleanExtra("need_check", true)) : null;
        Intent intent4 = getIntent();
        int intExtra = intent4 != null ? intent4.getIntExtra("chatType", -1) : -1;
        Intent intent5 = getIntent();
        String stringExtra2 = intent5 != null ? intent5.getStringExtra("senderUsername") : null;
        Intent intent6 = getIntent();
        boolean booleanExtra = intent6 != null ? intent6.getBooleanExtra("show_launchwxatipdialog", true) : true;
        if (!(link == null || wk5.n0.K(link))) {
            if (!(stringExtra == null || stringExtra.length() == 0)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "start check short link", null);
                WeakReference weakReference = new WeakReference(this);
                com.tencent.mm.pluginsdk.ui.span.j1 j1VarValueOf = com.tencent.mm.pluginsdk.ui.span.j1.valueOf(stringExtra);
                Boolean bool = Boolean.TRUE;
                if (!kotlin.jvm.internal.o.b(boolValueOf, bool)) {
                    f1 f1Var = new f1((WxaShortLinkInfo) getIntent().getParcelableExtra("shortLinkInfo"), link, this, stringExtra2, intExtra, j1VarValueOf);
                    g1 g1Var = new g1(weakReference);
                    kotlin.jvm.internal.o.g(link, "link");
                    ac1.l lVar = new ac1.l(this, g1Var, f1Var, link, booleanExtra);
                    ac1.w wVar = ac1.w.f2353a;
                    WxaShortLinkInfo wxaShortLinkInfo = (WxaShortLinkInfo) ac1.w.f2354b.get(link);
                    if (wxaShortLinkInfo != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbsWxaShortLinkLauncher", "use cache for link:".concat(link), null);
                        lVar.invoke(bool, wxaShortLinkInfo);
                        return;
                    }
                    return;
                }
                h1 h1Var = new h1(this, weakReference);
                this.f84108f = h1Var;
                String str = stringExtra2;
                com.tencent.mm.sdk.platformtools.x3.i(h1Var, 10000L);
                com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f84107e;
                if (r3Var != null) {
                    r3Var.dismiss();
                }
                com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(getContext(), getString(R.string.f46576zq), true, 3, null);
                this.f84107e = r3VarG;
                r3VarG.setCancelable(false);
                d1 d1Var = new d1(j1VarValueOf, intExtra, str, this, weakReference);
                e1 e1Var = new e1(weakReference);
                kotlin.jvm.internal.o.g(link, "link");
                ac1.g gVar = new ac1.g(this, e1Var, d1Var, link, true);
                ac1.w wVar2 = ac1.w.f2353a;
                WxaShortLinkInfo wxaShortLinkInfo2 = (WxaShortLinkInfo) ac1.w.f2354b.get(link);
                if (wxaShortLinkInfo2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbsWxaShortLinkLauncher", "use cache for link:".concat(link), null);
                    gVar.invoke(bool, wxaShortLinkInfo2);
                    return;
                } else {
                    if (!ac1.m.f2342a.matcher(link).matches()) {
                        e1Var.invoke(ac1.f0.f2296e);
                        return;
                    }
                    bc1.a aVarF = d1Var.f();
                    mz mzVar = new mz();
                    mzVar.f405264e = aVarF.ordinal();
                    mzVar.f405263d = link;
                    uc.b bVarA = uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class);
                    kotlin.jvm.internal.o.d(bVarA);
                    ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) bVarA).z0("/cgi-bin/mmbiz-bin/wxaapp/wxaapp_checkshortlink", "", mzVar, nz.class).u(new bc1.b(gVar))).p(new bc1.c(gVar));
                    return;
                }
            }
        }
        setResult(-1, new Intent());
        finish();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "url empty or invalid scene, finish", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "onDestroy", null);
        Runnable runnable = this.f84108f;
        if (runnable != null) {
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f84107e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.ui.n9.e(getWindow());
        com.tencent.mm.ui.n9.c(getWindow(), false);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        tw4.f.c(this, null);
    }
}
