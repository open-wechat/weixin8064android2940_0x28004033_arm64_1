package com.tencent.mm.plugin.component.editor;

/* loaded from: classes12.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f91218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91219e;

    public v0(EditorUI editorUI, boolean z16) {
        this.f91219e = editorUI;
        this.f91218d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorUI editorUI = this.f91219e;
        boolean z16 = this.f91218d;
        if (z16 && !editorUI.f91088t) {
            editorUI.showVKB();
        } else if (z16 || !editorUI.f91088t) {
            return;
        } else {
            editorUI.hideVKB();
        }
        editorUI.f91086r.postDelayed(new u0(this), 100L);
    }
}
