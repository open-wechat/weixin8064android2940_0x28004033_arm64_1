package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f91203d;

    public q(r rVar) {
        this.f91203d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f91203d;
        EditorFileUI editorFileUI = rVar.f91206a;
        int i16 = EditorFileUI.B;
        editorFileUI.N6();
        tw4.e1.S(rVar.f91206a.getContext(), rVar.f91206a.getString(R.string.brf));
    }
}
