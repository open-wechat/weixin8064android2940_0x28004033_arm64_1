package com.tencent.mm.plugin.component.editor;

/* loaded from: classes10.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91198d;

    public o1(EditorUI editorUI) {
        this.f91198d = editorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f91198d.f91077f.notifyDataSetChanged();
    }
}
