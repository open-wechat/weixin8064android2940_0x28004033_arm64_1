package com.tencent.mm.plugin.lite.ui;

import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppTransparentLiteUI f135789d;

    public m2(WxaLiteAppTransparentLiteUI wxaLiteAppTransparentLiteUI) {
        this.f135789d = wxaLiteAppTransparentLiteUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        tw4.e1.m(this.f135789d, R.string.lfe, 0, new l2(this));
    }
}
