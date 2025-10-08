package com.tencent.mm.plugin.wenote.ui.nativenote;

import wq4.tl0;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f178010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f178011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f178012f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f178013g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ tl0 f178014h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178015i;

    public i(NoteEditorUI noteEditorUI, String str, int i16, String str2, long j16, tl0 tl0Var) {
        this.f178015i = noteEditorUI;
        this.f178010d = str;
        this.f178011e = i16;
        this.f178012f = str2;
        this.f178013g = j16;
        this.f178014h = tl0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        this.f178015i.o7(this.f178010d, false, false, this.f178011e, this.f178012f, this.f178013g, this.f178014h);
    }
}
