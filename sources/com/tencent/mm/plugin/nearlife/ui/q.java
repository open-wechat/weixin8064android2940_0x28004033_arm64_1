package com.tencent.mm.plugin.nearlife.ui;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f143518d;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f143519e;

    public q(String str, q3 q3Var) {
        this.f143518d = str;
        this.f143519e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        byte[] bArrT0 = x8.t0(this.f143518d);
        Message messageObtain = Message.obtain();
        messageObtain.obj = bArrT0;
        this.f143519e.sendMessage(messageObtain);
    }
}
