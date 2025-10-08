package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tl4.s f177998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pl4.k f177999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178000f;

    public g0(NoteEditorUI noteEditorUI, tl4.s sVar, pl4.k kVar) {
        this.f178000f = noteEditorUI;
        this.f177998d = sVar;
        this.f177999e = kVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        tl4.s sVar = this.f177998d;
        sVar.f365715p = true;
        sVar.interrupt();
        this.f177999e.f328372v = true;
        NoteEditorUI noteEditorUI = this.f178000f;
        noteEditorUI.n7(true, 100L);
        noteEditorUI.m7(1, 0L);
    }
}
