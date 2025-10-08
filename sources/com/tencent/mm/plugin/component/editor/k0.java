package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes13.dex */
public class k0 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91161d;

    public k0(EditorImageUI editorImageUI) {
        this.f91161d = editorImageUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        EditorImageUI editorImageUI = this.f91161d;
        editorImageUI.f91064o = null;
        ((ScanCodeSheetItemLogic) editorImageUI.f91069t).n();
    }
}
