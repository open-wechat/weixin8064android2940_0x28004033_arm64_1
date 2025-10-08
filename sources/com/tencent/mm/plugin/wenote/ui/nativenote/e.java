package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.ViewTreeObserver;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177990d;

    public e(NoteEditorUI noteEditorUI) {
        this.f177990d = noteEditorUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        NoteEditorUI noteEditorUI = this.f177990d;
        m2.j("MicroMsg.Note.NoteEditorUI", "startnoteeditorui, onGlobalLayout, current time is %d,from oncreate to dataloading, cost %d", lValueOf, Long.valueOf(jCurrentTimeMillis - noteEditorUI.f177949p1));
        rg0.j1.e().k(new d(this), noteEditorUI.f177968y0 == 1 ? 100L : 0L);
        noteEditorUI.f177946o.getViewTreeObserver().removeGlobalOnLayoutListener(noteEditorUI.I1);
    }
}
