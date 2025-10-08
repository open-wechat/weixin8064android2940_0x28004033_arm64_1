package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.ui.widget.MMEditText;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class e7 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f126204a;

    public e7(FinderBulletUIC finderBulletUIC) {
        this.f126204a = finderBulletUIC;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        MMEditText mMEditText = (MMEditText) ((oh5.n) this.f126204a.f125470p).getValue();
        if (mMEditText != null) {
            mMEditText.m(str);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        InputConnection inputConnection;
        InputConnection inputConnection2;
        FinderBulletUIC finderBulletUIC = this.f126204a;
        MMEditText mMEditText = (MMEditText) ((oh5.n) finderBulletUIC.f125470p).getValue();
        if (mMEditText != null && (inputConnection2 = mMEditText.getInputConnection()) != null) {
            inputConnection2.sendKeyEvent(new KeyEvent(0, 67));
        }
        MMEditText mMEditText2 = (MMEditText) ((oh5.n) finderBulletUIC.f125470p).getValue();
        if (mMEditText2 == null || (inputConnection = mMEditText2.getInputConnection()) == null) {
            return;
        }
        inputConnection.sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() throws JSONException {
        di5.a aVar = this.f126204a.f125462e;
        if (aVar != null) {
            ((v6) aVar).invoke();
        }
    }
}
