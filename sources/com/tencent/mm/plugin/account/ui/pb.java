package com.tencent.mm.plugin.account.ui;

import android.graphics.Bitmap;
import android.os.Message;

/* loaded from: classes13.dex */
public class pb extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileLoginOrForceReg f69762a;

    public pb(MobileLoginOrForceReg mobileLoginOrForceReg) {
        this.f69762a = mobileLoginOrForceReg;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Object obj = message.obj;
        if (obj != null) {
            this.f69762a.f69202g.setImageBitmap((Bitmap) obj);
        }
    }
}
