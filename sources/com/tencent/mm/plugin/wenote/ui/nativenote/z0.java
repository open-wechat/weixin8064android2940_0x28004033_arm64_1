package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f178099d;

    public z0(a1 a1Var) {
        this.f178099d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.Note.NoteEditorUI", "save image fail, no sdcard privilege.", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14811, 0, 0, 0, 1, Integer.valueOf(this.f178099d.f177976e.f177951q1 ? 1 : 0));
    }
}
