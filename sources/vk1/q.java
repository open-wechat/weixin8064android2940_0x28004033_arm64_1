package vk1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import rd5.t0;

/* loaded from: classes4.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final q f383696d = new q();

    @Override // java.lang.Runnable
    public final void run() {
        m2.e("MicroMsg.TransferRequestTokenManager", "[transferRequest] h5Auth onGetTokenFailed", null);
        s.f383701d = false;
        s sVar = s.f383698a;
        m2.j("MicroMsg.TransferRequestTokenManager", "clearToken", null);
        ((t0) t0.f344539d).h(n.f383692d, "TransferRequestTokenManager");
        Iterator it = s.f383700c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(null, false);
        }
        s.f383700c.clear();
    }
}
