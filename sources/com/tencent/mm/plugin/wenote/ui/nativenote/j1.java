package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class j1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178018d;

    public j1(NoteEditorUI noteEditorUI) {
        this.f178018d = noteEditorUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        NoteEditorUI noteEditorUI = this.f178018d;
        o55.r rVar = new o55.r(noteEditorUI.getContext(), menuItem.getActionView());
        rVar.F = true;
        rVar.f316732J = noteEditorUI.getString(R.string.k28);
        rVar.f316751y = new w0(this);
        rVar.f316750x = new x0(this);
        rVar.m();
        return true;
    }
}
