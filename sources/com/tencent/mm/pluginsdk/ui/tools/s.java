package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class s implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a */
    public final /* synthetic */ AppChooserUI f181411a;

    public s(AppChooserUI appChooserUI) {
        this.f181411a = appChooserUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public void onDismiss() {
        this.f181411a.finish();
    }
}
