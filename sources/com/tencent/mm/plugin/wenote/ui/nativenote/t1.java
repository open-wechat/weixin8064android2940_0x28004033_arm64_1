package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class t1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178060d;

    public t1(NoteEditorUI noteEditorUI) {
        this.f178060d = noteEditorUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean z16;
        int i16 = NoteEditorUI.X1;
        NoteEditorUI noteEditorUI = this.f178060d;
        am4.t tVar = noteEditorUI.f177952r;
        if (tVar == null || !tVar.f4521d) {
            z16 = true;
        } else {
            noteEditorUI.k7();
            z16 = false;
        }
        if (!z16) {
            return true;
        }
        noteEditorUI.U6();
        com.tencent.mm.plugin.wenote.multitask.e eVar = noteEditorUI.f177971z1;
        if (eVar != null) {
            String title = noteEditorUI.C1.r(noteEditorUI.getString(R.string.l_l));
            boolean z17 = noteEditorUI.B1;
            kotlin.jvm.internal.o.g(title, "title");
            NoteEditorUI noteEditorUI2 = eVar.f177935x;
            if (noteEditorUI2 != null) {
                noteEditorUI2.hideVKB();
            }
            eVar.A = title;
            eVar.j();
            if (eVar.U(1, z17)) {
                return true;
            }
        }
        nl4.f fVar = noteEditorUI.f177969y1;
        if (fVar != null && fVar.p2(1)) {
            return true;
        }
        noteEditorUI.a7(1);
        noteEditorUI.finish();
        return true;
    }
}
