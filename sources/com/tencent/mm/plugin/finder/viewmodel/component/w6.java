package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.KeyEvent;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes2.dex */
public final class w6 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMEditText f128158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f128159b;

    public w6(MMEditText mMEditText, di5.a aVar) {
        this.f128158a = mMEditText;
        this.f128159b = aVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f128158a.m(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        MMEditText mMEditText = this.f128158a;
        mMEditText.getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        mMEditText.getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        this.f128159b.invoke();
    }
}
