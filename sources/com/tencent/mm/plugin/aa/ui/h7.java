package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.view.ViewAnimHelper$ViewInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes10.dex */
public class h7 implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i7 f68482a;

    public h7(i7 i7Var) {
        this.f68482a = i7Var;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "onLoadImageEnd() url:%s path:%s", str, str2);
        i7 i7Var = this.f68482a;
        Dialog dialog = i7Var.f68494d.f68503c.f68358o;
        if (dialog != null && dialog.isShowing()) {
            i7Var.f68494d.f68503c.f68358o.dismiss();
        }
        if (bitmap == null) {
            co.a.makeText(i7Var.f68494d.f68503c, R.string.f45705a5, 1).show();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("use_scene", 2);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        intent.putExtra("url", i7Var.f68494d.f68501a.E);
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        j7 j7Var = i7Var.f68494d;
        ViewAnimHelper$ViewInfo viewAnimHelper$ViewInfoB = s65.m6.b(j7Var.f68502b, j7Var.f68503c.getContext().getWindow().getDecorView());
        Rect rect = viewAnimHelper$ViewInfoB.f200172d;
        rect.right = rect.left + is4.a.b(i7Var.f68494d.f68503c.getContext(), 30);
        rect.set(rect);
        intent.putExtra("view_info", viewAnimHelper$ViewInfoB);
        intent.putExtra("aa_type", i7Var.f68494d.f68503c.R);
        oq4.l.n(i7Var.f68494d.f68503c, "aa", ".ui.AAImagPreviewUI", intent, 100);
    }
}
