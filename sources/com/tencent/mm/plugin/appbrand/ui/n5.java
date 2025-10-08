package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes14.dex */
public final class n5 extends com.tencent.mm.ui.widget.dialog.h2 {
    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            super.dismiss();
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new m5(this));
        }
    }
}
