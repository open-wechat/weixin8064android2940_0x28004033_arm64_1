package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f177975d;

    /* renamed from: e */
    public final /* synthetic */ NoteEditorUI f177976e;

    public a1(NoteEditorUI noteEditorUI, Bitmap bitmap) {
        this.f177976e = noteEditorUI;
        this.f177975d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        ((m70.g) b0Var).ma(this.f177976e, new y0(this), new z0(this));
    }
}
