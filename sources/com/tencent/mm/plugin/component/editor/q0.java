package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91204d;

    public q0(EditorUI editorUI) {
        this.f91204d = editorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorUI editorUI = this.f91204d;
        tw4.e1.r(editorUI.getContext(), editorUI.getString(R.string.jug), null);
    }
}
