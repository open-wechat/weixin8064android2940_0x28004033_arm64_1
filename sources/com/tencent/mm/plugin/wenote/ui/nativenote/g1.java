package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178001d;

    public g1(NoteEditorUI noteEditorUI) {
        this.f178001d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewFindViewById = this.f178001d.H1.findViewById(R.id.f43746p71);
        viewFindViewById.setFocusable(true);
        viewFindViewById.setFocusableInTouchMode(true);
        viewFindViewById.sendAccessibilityEvent(128);
    }
}
