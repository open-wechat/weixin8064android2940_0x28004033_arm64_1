package com.tencent.mm.plugin.mv.ui.view;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class h1 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentFooter f143033d;

    public h1(MusicMvCommentFooter musicMvCommentFooter) {
        this.f143033d = musicMvCommentFooter;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return false;
        }
        MusicMvCommentFooter musicMvCommentFooter = this.f143033d;
        a45.f fVarB = a45.f.b(musicMvCommentFooter.f142835d);
        fVarB.f1004f = 0;
        fVarB.f1003e = 80;
        fVarB.f999a = true;
        fVarB.d(new l1(musicMvCommentFooter));
        return true;
    }
}
