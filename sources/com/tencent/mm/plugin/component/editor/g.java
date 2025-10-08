package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f91137d;

    public g(h hVar) {
        this.f91137d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorFileUI editorFileUI = this.f91137d.f91143g;
        com.tencent.mm.ui.widget.snackbar.j.b(editorFileUI.getString(R.string.f46525yc), null, editorFileUI, null, null);
    }
}
