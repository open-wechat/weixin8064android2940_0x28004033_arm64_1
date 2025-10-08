package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes6.dex */
public class hd implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f76509d;

    public hd(wc wcVar) {
        this.f76509d = wcVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        wc wcVar = this.f76509d;
        w80.g2 g2Var = wcVar.f78798g;
        if (g2Var != null) {
            ((ScanCodeSheetItemLogic) g2Var).n();
            ((ScanCodeSheetItemLogic) wcVar.f78798g).f149309d = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        wcVar.f78798g = null;
    }
}
