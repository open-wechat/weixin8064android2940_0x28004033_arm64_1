package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes.dex */
public class j0 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ OpenFileChooserUI f174801d;

    public j0(OpenFileChooserUI openFileChooserUI) {
        this.f174801d = openFileChooserUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        OpenFileChooserUI openFileChooserUI = this.f174801d;
        openFileChooserUI.setResult(0);
        openFileChooserUI.finish();
    }
}
