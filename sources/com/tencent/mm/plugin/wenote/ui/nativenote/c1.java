package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177985d;

    public c1(NoteEditorUI noteEditorUI) {
        this.f177985d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f177985d.a7(2);
        m2.j("MicroMsg.Note.NoteEditorUI", "current thread = " + Thread.currentThread().getName() + ", call goBack upload note success", null);
    }
}
