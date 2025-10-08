package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class p3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68556d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(LaunchAAUI launchAAUI) {
        super(false);
        this.f68556d = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Intent intent = new Intent();
        intent.putExtra("use_scene", 1);
        LaunchAAUI launchAAUI = this.f68556d;
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, launchAAUI.f68323l1);
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, launchAAUI.f68331q1);
        intent.putExtra("url", launchAAUI.f68329p1);
        intent.putExtra("view_info", s65.m6.b(launchAAUI.A, launchAAUI.getContext().getWindow().getDecorView()));
        oq4.l.n(launchAAUI, "aa", ".ui.AAImagPreviewUI", intent, 310);
    }
}
