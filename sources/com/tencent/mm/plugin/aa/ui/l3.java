package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class l3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(LaunchAAUI launchAAUI) {
        super(false);
        this.f68519d = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        LaunchAAUI launchAAUI = this.f68519d;
        if (launchAAUI.f68341v1 == null) {
            launchAAUI.f68341v1 = tw4.e1.N(launchAAUI, null, 3, R.style.f49779i6, launchAAUI.getString(R.string.ggc), true, true, new j3(this));
        }
        LaunchAAUI launchAAUI2 = this.f68519d;
        if (!x8.K0(launchAAUI2.f68329p1)) {
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(launchAAUI2.f68329p1, new k3(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "imageUrl == null", null);
        Dialog dialog = launchAAUI2.f68341v1;
        if (dialog != null && dialog.isShowing()) {
            launchAAUI2.f68341v1.dismiss();
        }
        Intent intent = new Intent();
        intent.putExtra("use_scene", 1);
        launchAAUI2.f68323l1 = 2;
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, launchAAUI2.f68331q1);
        intent.putExtra("view_info", s65.m6.b(launchAAUI2.A, launchAAUI2.getContext().getWindow().getDecorView()));
        oq4.l.n(launchAAUI2, "aa", ".ui.AAImagPreviewUI", intent, 310);
        launchAAUI2.W6(14);
    }
}
