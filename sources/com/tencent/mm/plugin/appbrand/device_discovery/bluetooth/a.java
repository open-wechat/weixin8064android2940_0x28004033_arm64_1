package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.SystemClock;
import android.util.ArraySet;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import k21.g$$a;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a */
    public final k0 f73436a;

    /* renamed from: b */
    public final Set f73437b = new ArraySet();

    /* renamed from: c */
    public final Set f73438c = new ArraySet();

    /* renamed from: d */
    public final List f73439d = new ArrayList();

    public a(k0 k0Var) {
        this.f73436a = k0Var;
    }

    public static boolean a() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, IPCVoid.f64407d, c.class, new com.tencent.mm.ipcinvoker.r() { // from class: com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.a$$b
            @Override // com.tencent.mm.ipcinvoker.r
            public final void a(Object obj) {
                atomicBoolean.set(((IPCBoolean) obj).f64400d);
                countDownLatch.countDown();
            }
        });
        return atomicBoolean.get();
    }

    public final boolean b() {
        synchronized (this) {
            Iterator it = ((ArrayList) this.f73439d).iterator();
            while (it.hasNext()) {
                if (SystemClock.elapsedRealtime() - ((Long) it.next()).longValue() >= 3600000) {
                    it.remove();
                }
            }
            if (((ArrayList) this.f73439d).size() < 5) {
                return true;
            }
            m2.j("MicroMsg.AppBrandBleKeepAlive", "start app limited by frequency", null);
            return false;
        }
    }

    public void c(String str, int i16, String str2) {
        com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCString(str + i16 + str2), d.class, new g$$a());
    }

    public void d(String str, int i16, String str2) {
        com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCString(str + i16 + str2), e.class, new g$$a());
    }
}
