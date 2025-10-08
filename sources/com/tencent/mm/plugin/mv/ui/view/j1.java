package com.tencent.mm.plugin.mv.ui.view;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class j1 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentFooter f143063a;

    public j1(MusicMvCommentFooter musicMvCommentFooter) {
        this.f143063a = musicMvCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        MusicMvCommentFooter musicMvCommentFooter;
        MMEditText mMEditText;
        if (x8.K0(str) || (mMEditText = (musicMvCommentFooter = this.f143063a).f142835d) == null) {
            return;
        }
        mMEditText.append(z05.d.a(musicMvCommentFooter.getContext(), str));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        InputConnection inputConnection;
        MMEditText mMEditText = this.f143063a.f142835d;
        if (mMEditText == null || (inputConnection = mMEditText.getInputConnection()) == null) {
            return;
        }
        inputConnection.sendKeyEvent(new KeyEvent(0, 67));
        inputConnection.sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        MusicMvCommentFooter musicMvCommentFooter = this.f143063a;
        MMEditText mMEditText = musicMvCommentFooter.f142835d;
        Editable text = mMEditText != null ? mMEditText.getText() : null;
        if (text == null || text.length() == 0) {
            return;
        }
        a45.f fVarB = a45.f.b(musicMvCommentFooter.f142835d);
        fVarB.f1004f = 0;
        fVarB.f1003e = 80;
        fVarB.f999a = true;
        fVarB.d(new l1(musicMvCommentFooter));
    }
}
