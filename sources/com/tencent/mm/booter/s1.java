package com.tencent.mm.booter;

import com.tencent.mars.comm.WakerLock;

/* loaded from: classes11.dex */
public final class s1 implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final s1 f60658a = new s1();

    @Override // com.tencent.mm.booter.y0
    public final void a(long j16, String str) {
        synchronized (NotifyReceiver.f60353e) {
            if (NotifyReceiver.f60349a == null) {
                NotifyReceiver.f60349a = new WakerLock(com.tencent.mm.sdk.platformtools.a3.f181960a, "MicroMsg.NotifyReceiver");
            }
        }
        NotifyReceiver.f60349a.lock(j16, str);
    }
}
