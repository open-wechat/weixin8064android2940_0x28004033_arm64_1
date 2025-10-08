package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f178063d;

    public v(w wVar) {
        this.f178063d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f178063d;
        wVar.f178088g.dismiss();
        NoteEditorUI noteEditorUI = wVar.f178089h;
        com.tencent.mm.ui.widget.snackbar.j.b(noteEditorUI.getString(R.string.f_p), null, noteEditorUI, null, null);
    }
}
