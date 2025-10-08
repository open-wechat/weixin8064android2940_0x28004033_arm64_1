package rd5;

import android.content.Context;
import android.os.AsyncTask;
import com.tencent.mm.booter.h3;
import com.tencent.mm.booter.i3;
import com.tencent.mm.booter.j3;
import com.tencent.mm.booter.n3;
import com.tencent.mm.booter.o3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.threadpool.coroutines.hook.CoroutineDispatchersHookInitializer;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public abstract class u {

    /* renamed from: a */
    public static Executor f344544a;

    public static void a(Context context, s sVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objA;
        o3 o3Var = (o3) sVar;
        o3Var.getClass();
        o.f344523c = new h3(o3Var);
        o.f344522b = new i3(o3Var);
        o.f344521a = new j3(o3Var);
        b bVar = new b();
        c cVarA = a3.q() ? n3.f60544e.a(bVar) : a3.v() ? n3.f60545f.a(bVar) : n3.f60546g.a(bVar);
        wd5.g.f391266a = new vd5.d(context, cVarA);
        int iMax = Math.max(1, cVarA.f344478a / 2);
        int iMax2 = Math.max(1, iMax / 3);
        int iOrdinal = cVarA.f344482e.ordinal();
        ae5.j.f2765a = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? new ae5.d() : new ae5.a(iMax2, iMax2) : new ae5.k(iMax) : new ae5.c(1000L, iMax, iMax2) : new ae5.f(1000L, 500.0f, iMax, iMax2) : new ae5.e(iMax, iMax2);
        synchronized (t0.class) {
            t0 t0Var = new t0(cVarA);
            t0.f344539d = t0Var;
            t0.f344540e = t0Var;
        }
        if (cVarA.f344483f) {
            try {
                ge5.a aVar = new ge5.a(AsyncTask.class, "THREAD_POOL_EXECUTOR");
                synchronized (aVar) {
                    objA = aVar.a(false);
                }
                f344544a = (Executor) objA;
                r rVar = new r();
                ge5.a aVar2 = new ge5.a(AsyncTask.class, "THREAD_POOL_EXECUTOR");
                synchronized (aVar2) {
                    aVar2.c(null, rVar, false);
                }
            } catch (Exception e16) {
                o.f344523c.e("ThreadModuleBoot", e16.toString(), new Object[0]);
            }
        }
        if (cVarA.f344484g) {
            try {
                CoroutineDispatchersHookInitializer coroutineDispatchersHookInitializer = CoroutineDispatchersHookInitializer.INSTANCE;
                CoroutineDispatchersHookInitializer.class.getDeclaredMethod("setup", new Class[0]).invoke(null, new Object[0]);
            } catch (ClassNotFoundException unused) {
                throw new IllegalArgumentException("Cannot enable hook coroutines dispatchers without depending threadpool-coroutines.");
            } catch (NoSuchMethodException unused2) {
                throw new IllegalStateException("ThreadPool internal error. Cannot find method setup in coroutines dispatchers hook initializer.");
            } catch (Exception unused3) {
                throw new IllegalStateException("ThreadPool internal error. Cannot call method setup in coroutines dispatchers hook initializer.");
            }
        }
        m2.j("MicroMsg.ThreadBootDelegate", "onBootDone: setup stub", null);
        fe5.g gVar = fe5.g.INSTANCE;
        fe5.a aVar3 = fe5.b.f228424a;
        fe5.b.f228424a = gVar;
    }
}
