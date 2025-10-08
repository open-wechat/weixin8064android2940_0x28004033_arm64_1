package com.tencent.mm.plugin.component.editor;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes13.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EditorUI f91242d;

    public z0(EditorUI editorUI) {
        this.f91242d = editorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorUI editorUI = this.f91242d;
        try {
            int iX = ((LinearLayoutManager) editorUI.f91076e.getLayoutManager()).x();
            qp1.a aVarL = vp1.d.q().l(iX);
            if (aVarL == null || aVarL.b() != 4 || ((qp1.n) aVarL).f338714q) {
                return;
            }
            editorUI.f3(iX, 0L);
        } catch (NullPointerException unused) {
        }
    }
}
