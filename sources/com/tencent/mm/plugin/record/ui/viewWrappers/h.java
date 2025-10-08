package com.tencent.mm.plugin.record.ui.viewWrappers;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes13.dex */
public class h implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f146293d;

    public h(i iVar) {
        this.f146293d = iVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        ((ScanCodeSheetItemLogic) this.f146293d.f146299i.f146323f).n();
    }
}
