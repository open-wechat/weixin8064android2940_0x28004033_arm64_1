package com.tencent.mm.plugin.component.editor;

import w80.e2;

/* loaded from: classes13.dex */
public class h0 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91144a;

    public h0(EditorImageUI editorImageUI) {
        this.f91144a = editorImageUI;
    }

    @Override // w80.e2
    public void a() {
        EditorImageUI editorImageUI = this.f91144a;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = editorImageUI.f91064o;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        editorImageUI.L6(false);
    }
}
