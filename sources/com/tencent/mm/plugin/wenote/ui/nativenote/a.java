package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f177973d;

    public a(c cVar) {
        this.f177973d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f177973d;
        NoteEditorUI noteEditorUI = cVar.f177983d;
        int i16 = NoteEditorUI.X1;
        noteEditorUI.X6();
        m2.s("MicroMsg.Note.NoteEditorUI", "containC2CVoiceMsg: %d", Long.valueOf(cVar.f177983d.B));
        tw4.e1.S(cVar.f177983d.getContext(), cVar.f177983d.getString(R.string.om));
    }
}
