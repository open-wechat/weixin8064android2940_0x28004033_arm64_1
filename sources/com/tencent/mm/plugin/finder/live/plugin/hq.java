package com.tencent.mm.plugin.finder.live.plugin;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class hq implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f106907a;

    public hq(nr nrVar) {
        this.f106907a = nrVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        nr nrVar = this.f106907a;
        MMEditText mMEditText = nrVar.f107632y;
        if (mMEditText != null) {
            if (com.tencent.mm.ui.tools.q3.e(((Object) mMEditText.getText()) + str, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2) <= nrVar.f107621t) {
                mMEditText.m(str);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        InputConnection inputConnection;
        InputConnection inputConnection2;
        nr nrVar = this.f106907a;
        MMEditText mMEditText = nrVar.f107632y;
        if (mMEditText != null && (inputConnection2 = mMEditText.getInputConnection()) != null) {
            inputConnection2.sendKeyEvent(new KeyEvent(0, 67));
        }
        MMEditText mMEditText2 = nrVar.f107632y;
        if (mMEditText2 == null || (inputConnection = mMEditText2.getInputConnection()) == null) {
            return;
        }
        inputConnection.sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
