package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes.dex */
public class f0 implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ OpenFileChooserUI f174107a;

    public f0(OpenFileChooserUI openFileChooserUI) {
        this.f174107a = openFileChooserUI;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        yt4.h0 h0Var = yt4.h0.CAMERA;
        OpenFileChooserUI openFileChooserUI = this.f174107a;
        if (zBooleanValue) {
            openFileChooserUI.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            openFileChooserUI.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
