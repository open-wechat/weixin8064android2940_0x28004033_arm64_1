package com.tencent.mm.plugin.wenote.ui.nativenote;

import wq4.tl0;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f178002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f178003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f178004f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f178005g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ tl0 f178006h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178007i;

    public h(NoteEditorUI noteEditorUI, String str, int i16, String str2, long j16, tl0 tl0Var) {
        this.f178007i = noteEditorUI;
        this.f178002d = str;
        this.f178003e = i16;
        this.f178004f = str2;
        this.f178005g = j16;
        this.f178006h = tl0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        this.f178007i.o7(this.f178002d, true, false, this.f178003e, this.f178004f, this.f178005g, this.f178006h);
    }
}
