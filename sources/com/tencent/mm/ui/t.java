package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.c4 f196646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertActivity f196647e;

    public t(AlertActivity alertActivity, com.tencent.mm.ui.widget.dialog.c4 c4Var) {
        this.f196647e = alertActivity;
        this.f196646d = c4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ui.widget.dialog.c4 c4Var;
        AlertActivity alertActivity = this.f196647e;
        if (alertActivity.getWindow() == null || alertActivity.isDestroyed() || (c4Var = this.f196646d) == null || !c4Var.isShowing()) {
            return;
        }
        c4Var.dismiss();
    }
}
