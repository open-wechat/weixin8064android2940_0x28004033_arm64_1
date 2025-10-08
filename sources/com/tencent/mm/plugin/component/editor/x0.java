package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91238d;

    public x0(EditorUI editorUI) {
        this.f91238d = editorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WXRTEditText wXRTEditTextB = this.f91238d.f91082n.b();
        if (wXRTEditTextB != null) {
            wXRTEditTextB.clearFocus();
        }
    }
}
