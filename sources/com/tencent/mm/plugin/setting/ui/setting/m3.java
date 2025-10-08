package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelfQRCodeUI f151800d;

    public m3(SelfQRCodeUI selfQRCodeUI) {
        this.f151800d = selfQRCodeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f151800d, R.string.i87, 1).show();
    }
}
