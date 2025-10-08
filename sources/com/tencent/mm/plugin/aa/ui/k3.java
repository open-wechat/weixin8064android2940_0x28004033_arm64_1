package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class k3 implements d30.l0 {

    /* renamed from: a */
    public final /* synthetic */ l3 f68510a;

    public k3(l3 l3Var) {
        this.f68510a = l3Var;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "onLoadImageEnd() url:%s path:%s", str, str2);
        l3 l3Var = this.f68510a;
        Dialog dialog = l3Var.f68519d.f68341v1;
        if (dialog != null && dialog.isShowing()) {
            l3Var.f68519d.f68341v1.dismiss();
        }
        if (bitmap == null) {
            co.a.makeText(l3Var.f68519d, R.string.a5, 1).show();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("use_scene", 1);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, l3Var.f68519d.f68323l1);
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, l3Var.f68519d.f68331q1);
        intent.putExtra("url", l3Var.f68519d.f68329p1);
        LaunchAAUI launchAAUI = l3Var.f68519d;
        intent.putExtra("view_info", s65.m6.b(launchAAUI.A, launchAAUI.getContext().getWindow().getDecorView()));
        oq4.l.n(l3Var.f68519d, "aa", ".ui.AAImagPreviewUI", intent, 310);
        l3Var.f68519d.W6(14);
    }
}
