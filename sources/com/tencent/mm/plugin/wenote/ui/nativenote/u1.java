package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178062d;

    public u1(NoteEditorUI noteEditorUI) {
        this.f178062d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewFindViewById = this.f178062d.findViewById(R.id.f39223fq);
        if (viewFindViewById != null) {
            viewFindViewById.setTag(R.id.nwn, "1");
        }
    }
}
