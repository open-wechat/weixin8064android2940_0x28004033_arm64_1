package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178017d;

    public j0(NoteEditorUI noteEditorUI) {
        this.f178017d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WXRTEditText wXRTEditTextB = this.f178017d.f177945n.b();
        if (wXRTEditTextB != null) {
            wXRTEditTextB.clearFocus();
        }
    }
}
