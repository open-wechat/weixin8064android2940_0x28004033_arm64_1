package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;

/* loaded from: classes9.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.v1 f132584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f132585e;

    public a3(b3 b3Var, com.tencent.mm.plugin.game.model.v1 v1Var) {
        this.f132585e = b3Var;
        this.f132584d = v1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b3 b3Var = this.f132585e;
        try {
            b3Var.f132610f.Q6(this.f132584d, 2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameDownloadGuidanceUI", "GameDownloadGuidanceUI crash, %s", e16.getMessage());
            b3Var.f132610f.finish();
        }
        Dialog dialog = b3Var.f132610f.f132323s;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadGuidanceUI", "Server data parsing time: %d", Long.valueOf(System.currentTimeMillis() - b3Var.f132609e));
    }
}
