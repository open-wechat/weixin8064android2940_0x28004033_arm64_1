package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.vfs.w6;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class s implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f91209d;

    public s(u uVar) {
        this.f91209d = uVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        u uVar = this.f91209d;
        g4Var.f(0, uVar.f91213d.getString(R.string.ccw));
        EditorFileUI editorFileUI = uVar.f91213d;
        String strO = w6.o(pp1.b.c(editorFileUI.f91049t));
        if (((mx2.i) bv4.n0.c(mx2.i.class)).of() && editorFileUI.f91050u != null && AbsHandOffFile.Companion.a(strO)) {
            g4Var.f(1, editorFileUI.getString(R.string.cff));
        }
    }
}
