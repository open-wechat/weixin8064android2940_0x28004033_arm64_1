package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class t implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a */
    public final /* synthetic */ AppChooserUI f181428a;

    public t(AppChooserUI appChooserUI) {
        this.f181428a = appChooserUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public void onDismiss() {
        AppChooserUI appChooserUI = this.f181428a;
        if (appChooserUI.f180910s) {
            appChooserUI.f180909r = appChooserUI.f180908q;
        }
    }
}
