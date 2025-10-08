package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f178051d;

    public q1(m1 m1Var) {
        this.f178051d = m1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178051d.f178028d.f178020d;
        co.a.makeText(noteEditorUI, noteEditorUI.getString(R.string.j3u), 0).show();
    }
}
