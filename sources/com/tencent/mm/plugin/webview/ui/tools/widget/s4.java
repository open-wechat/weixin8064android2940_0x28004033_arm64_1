package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.KeyEvent;

/* loaded from: classes7.dex */
public class s4 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MPSmileyFooter f177360a;

    public s4(MPSmileyFooter mPSmileyFooter) {
        this.f177360a = mPSmileyFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        try {
            this.f177360a.f176878h.m(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsUploadSayFooter", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        MPSmileyFooter mPSmileyFooter = this.f177360a;
        mPSmileyFooter.f176878h.getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        mPSmileyFooter.f176878h.getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
