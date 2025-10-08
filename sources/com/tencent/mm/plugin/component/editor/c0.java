package com.tencent.mm.plugin.component.editor;

/* loaded from: classes13.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91124d;

    public c0(EditorImageUI editorImageUI) {
        this.f91124d = editorImageUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f91124d.f91060h.notifyDataSetChanged();
    }
}
