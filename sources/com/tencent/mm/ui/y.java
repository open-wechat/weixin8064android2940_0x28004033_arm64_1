package com.tencent.mm.ui;

/* loaded from: classes10.dex */
public class y implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertActivity f199201a;

    public y(AlertActivity alertActivity) {
        this.f199201a = alertActivity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        AlertActivity alertActivity = this.f199201a;
        com.tencent.mm.ui.widget.dialog.m3 m3Var = alertActivity.f184973g;
        if (m3Var != null) {
            m3Var.dismiss();
        }
        alertActivity.finish();
    }
}
