package fk;

import android.os.Process;
import com.eclipsesource.mmv8.V8Locker;
import com.eclipsesource.mmv8.V8ScriptException;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class e extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f229964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f229965e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, String str, CountDownLatch countDownLatch) {
        super(str);
        this.f229965e = aVar;
        this.f229964d = countDownLatch;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        this.f229965e.f229930o = Process.myTid();
        a.f229914y.run();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "expansions file is ready", null);
        a aVar = this.f229965e;
        int i16 = aVar.f229937v.f51301l;
        if (Integer.MIN_VALUE != i16) {
            aVar.i(i16);
        }
        a aVar2 = this.f229965e;
        aVar2.f229917b = aVar2.d();
        this.f229965e.f229917b.c(new f(this));
        this.f229964d.countDown();
        this.f229965e.f229918c.countDown();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "prepareV8WhenThreadStart, tid[%d] JsRuntime[%d] JsLooper[%d]", Integer.valueOf(this.f229965e.f229930o), Integer.valueOf(this.f229965e.hashCode()), Integer.valueOf(this.f229965e.f229917b.hashCode()));
        a aVar3 = this.f229965e;
        aVar3.f229916a = aVar3.e();
        this.f229965e.f229916a.getV8().setDelaySaveCodeCache(this.f229965e.f229928m);
        a aVar4 = this.f229965e;
        aVar4.f229916a.setMinimalCodeLength(aVar4.f229933r);
        a aVar5 = this.f229965e;
        a aVar6 = this.f229965e;
        aVar5.f229920e = new w3(aVar6.f229916a);
        aVar6.f229920e.getClass();
        a aVar7 = this.f229965e;
        aVar7.f229919d = aVar7.f229916a.createMemoryManager();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "v8 init cost:%d ms", Long.valueOf(jCurrentTimeMillis2));
        r3.c(5, jCurrentTimeMillis2, -1, null, -1, -1, -1);
        V8Locker v8Locker = this.f229965e.f229916a.getV8Locker();
        if (v8Locker.hasLock()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "has lock release", null);
            v8Locker.release();
        }
        v8Locker.acquire();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "#loop before", null);
        this.f229965e.f229917b.b(new Runnable() { // from class: fk.e$$a
            @Override // java.lang.Runnable
            public final void run() {
                while (true) {
                    a aVar8 = this.f229966d.f229965e;
                    Runnable runnable = (Runnable) aVar8.f229936u.poll();
                    if (runnable == null) {
                        return;
                    }
                    try {
                        runnable.run();
                    } catch (V8ScriptException e16) {
                        aVar8.f(e16);
                    } catch (UndeclaredThrowableException e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AbstractJSRuntime", "doPostedBeforeLooperEndJob UndeclaredThrowableException: %s %s", e17, e17.getCause());
                    }
                }
            }
        });
        this.f229965e.f229917b.h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "#loop after", null);
        a aVar8 = this.f229965e;
        while (true) {
            Runnable runnable = (Runnable) aVar8.f229935t.poll();
            if (runnable == null) {
                break;
            }
            try {
                runnable.run();
            } catch (V8ScriptException e16) {
                aVar8.f(e16);
            } catch (UndeclaredThrowableException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AbstractJSRuntime", "doPostedCleanUpJob UndeclaredThrowableException: %s %s", e17, e17.getCause());
            }
        }
        this.f229965e.f229919d.release();
        this.f229965e.f229920e.getClass();
        try {
            this.f229965e.f229934s.clear();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbstractJSRuntime", "whenThreadEnd, mJSExceptionHandlerMap.clear() succeed, JsRuntime[%d]", Integer.valueOf(this.f229965e.hashCode()));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AbstractJSRuntime", "whenThreadEnd, mJSExceptionHandlerMap.clear(), JsRuntime[%d] get exception[%s]", Integer.valueOf(this.f229965e.hashCode()), th6);
        }
        this.f229965e.a();
    }
}
