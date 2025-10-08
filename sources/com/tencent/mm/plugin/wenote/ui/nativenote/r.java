package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178052d;

    public r(NoteEditorUI noteEditorUI) {
        this.f178052d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178052d;
        try {
            noteEditorUI.f177947p.notifyDataSetChanged();
        } catch (Exception e16) {
            m2.n("MicroMsg.Note.NoteEditorUI", e16, "", new Object[0]);
            m2.j("MicroMsg.Note.NoteEditorUI", "onNotifyDataChanged error", null);
        }
        com.tencent.mm.plugin.wenote.multitask.e eVar = noteEditorUI.f177971z1;
        if (eVar != null) {
            int i16 = ((ol4.f) ol4.f.aa()).f320551d.f320567q;
            String jsonData = ((ol4.f) ol4.f.aa()).f320551d.f320566p;
            String title = noteEditorUI.C1.r(noteEditorUI.getString(R.string.l_l));
            eVar.getClass();
            kotlin.jvm.internal.o.g(jsonData, "jsonData");
            kotlin.jvm.internal.o.g(title, "title");
            eVar.f177936y = i16;
            eVar.f177937z = jsonData;
            eVar.A = title;
        }
    }
}
