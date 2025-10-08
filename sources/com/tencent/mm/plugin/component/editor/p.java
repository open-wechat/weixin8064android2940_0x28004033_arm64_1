package com.tencent.mm.plugin.component.editor;

/* loaded from: classes7.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f91199d;

    public p(r rVar) {
        this.f91199d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorFileUI editorFileUI = this.f91199d.f91206a;
        int i16 = EditorFileUI.B;
        editorFileUI.M6();
    }
}
