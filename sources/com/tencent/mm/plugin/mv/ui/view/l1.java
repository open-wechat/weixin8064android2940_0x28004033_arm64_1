package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class l1 implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentFooter f143071d;

    public l1(MusicMvCommentFooter musicMvCommentFooter) {
        this.f143071d = musicMvCommentFooter;
    }

    @Override // a45.e
    public void K5(String text) {
        kotlin.jvm.internal.o.g(text, "text");
    }

    @Override // a45.e
    public void f1(String text) {
        f1 f1Var;
        kotlin.jvm.internal.o.g(text, "text");
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "InputTextBoundaryCheck ok, ready to send, text:".concat(text), null);
        boolean zK0 = x8.K0(text);
        MusicMvCommentFooter musicMvCommentFooter = this.f143071d;
        if (!zK0 && (f1Var = musicMvCommentFooter.f142842n) != null) {
            ((com.tencent.mm.plugin.mv.ui.uic.g0) f1Var).a(text, "");
        }
        MMEditText mMEditText = musicMvCommentFooter.f142835d;
        kotlin.jvm.internal.o.d(mMEditText);
        mMEditText.setText("");
    }

    @Override // a45.e
    public void z0(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        tw4.e1.i(this.f143071d.getContext(), R.string.f49023jh1, R.string.f49025jh3);
    }
}
