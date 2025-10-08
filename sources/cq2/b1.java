package cq2;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f205273d;

    /* renamed from: e */
    public final /* synthetic */ c1 f205274e;

    public b1(c1 c1Var, String str) {
        this.f205274e = c1Var;
        this.f205273d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.HwFingerprintOpenDelegate", "GenRsaKeySync.callback running", null);
        Message messageObtainMessage = this.f205274e.f205276a.f205289h.obtainMessage();
        messageObtainMessage.what = 1;
        Bundle bundle = new Bundle();
        bundle.putString("rsaKey", this.f205273d);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }
}
