package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes.dex */
public class k0 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a */
    public final /* synthetic */ OpenFileChooserUI f175528a;

    public k0(OpenFileChooserUI openFileChooserUI) {
        this.f175528a = openFileChooserUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        OpenFileChooserUI openFileChooserUI = this.f175528a;
        openFileChooserUI.setResult(0);
        openFileChooserUI.finish();
    }
}
