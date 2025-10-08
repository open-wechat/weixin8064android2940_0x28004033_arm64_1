package b13;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f10983d;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f10984e;

    public c0(String str, q3 q3Var) {
        this.f10983d = str;
        this.f10984e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        byte[] bArrT0 = x8.t0(this.f10983d);
        Message messageObtain = Message.obtain();
        messageObtain.obj = bArrT0;
        this.f10984e.sendMessage(messageObtain);
    }
}
