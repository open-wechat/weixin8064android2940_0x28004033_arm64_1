package com.tencent.mm.plugin.component.editor;

/* loaded from: classes7.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f91195d;

    public o(r rVar) {
        this.f91195d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f91195d;
        rVar.f91206a.enableOptionMenu(true);
        EditorFileUI editorFileUI = rVar.f91206a;
        int i16 = EditorFileUI.B;
        editorFileUI.L6();
    }
}
