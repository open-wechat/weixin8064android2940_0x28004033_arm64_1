package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f178055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178056e;

    public s(NoteEditorUI noteEditorUI, boolean z16) {
        this.f178056e = noteEditorUI;
        this.f178055d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f178056e.S) {
            this.f178056e.h7();
            this.f178056e.f177962w = true;
            m2.j("MicroMsg.Note.NoteEditorUI", "postToMainThread,isInitDataList = true,canDismissLoadingDialog :%B,mHasFreshedDataByHtml:%B", Boolean.valueOf(this.f178055d), Boolean.valueOf(this.f178056e.R));
            r3 r3Var = this.f178056e.O1;
            if (r3Var != null && this.f178055d) {
                r3Var.dismiss();
            }
        }
    }
}
