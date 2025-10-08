package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f178035d;

    public n1(m1 m1Var) {
        this.f178035d = m1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178035d.f178028d.f178020d;
        co.a.makeText(noteEditorUI, noteEditorUI.getString(R.string.j3u), 0).show();
    }
}
