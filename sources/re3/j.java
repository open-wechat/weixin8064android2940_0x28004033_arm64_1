package re3;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import rd5.m;
import rd5.q;
import wk5.n0;

/* loaded from: classes11.dex */
public final class j implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f344649a;

    public j(l lVar) {
        this.f344649a = lVar;
    }

    @Override // rd5.m
    public void a(String key, int i16, Throwable e16) {
        o.g(key, "key");
        o.g(e16, "e");
        m2.e("ThreadPool.Profiler", key + '@' + i16 + ' ' + e16, null);
    }

    @Override // rd5.m
    public void b(String key, int i16, String pool, boolean z16) {
        o.g(key, "key");
        o.g(pool, "pool");
        String str = "[rejected] " + key + ' ' + pool + " isShutdown=" + z16;
        m2.s("ThreadPool.Profiler", str, null);
        l lVar = this.f344649a;
        if (lVar.f344654g) {
            lVar.f344653f.remove(key + '@' + i16);
            String str2 = z.f51272c;
            ql3.f fVar = ql3.f.INSTANCE;
            e[] eVarArr = e.f344639d;
            fVar.c(18762, 3, str, key, 17, str2);
        }
    }

    @Override // rd5.m
    public void c(String key, int i16, int i17, long j16, String pool) {
        o.g(key, "key");
        o.g(pool, "pool");
        String str = "[wait] " + key + '@' + i16 + " runningCount=" + i17 + " waitFor=" + (j16 / 100000) + "ms " + pool;
        m2.s("ThreadPool.Profiler", str, null);
        String str2 = z.f51272c;
        ql3.f fVar = ql3.f.INSTANCE;
        e[] eVarArr = e.f344639d;
        fVar.c(18762, 2, str, key, 17, str2);
    }

    @Override // rd5.m
    public void d(String key, int i16, q state, long j16, long j17, String pool, boolean z16) {
        String string;
        o.g(key, "key");
        o.g(state, "state");
        o.g(pool, "pool");
        l lVar = this.f344649a;
        if (lVar.f344654g && state == q.COMPLETE) {
            String str = n0.H(key, '@', 0, false, 6, null) >= 0 ? key : null;
            if (str == null || (string = str.subSequence(0, n0.H(str, '@', 0, false, 6, null)).toString()) == null) {
                string = key;
            }
            ConcurrentHashMap concurrentHashMap = lVar.f344656i;
            b bVar = (b) concurrentHashMap.get(string);
            if (bVar == null) {
                bVar = new b(0L, 0, string);
                concurrentHashMap.put(string, bVar);
            }
            int i17 = bVar.f344632b + 1;
            bVar.f344632b = i17;
            if (i17 % 2 == 1) {
                bVar.f344631a++;
            }
            bVar.f344631a += j17;
        }
        if (z16) {
            String str2 = key + '@' + i16;
            int iOrdinal = state.ordinal();
            ConcurrentHashMap concurrentHashMap2 = lVar.f344653f;
            ConcurrentHashMap concurrentHashMap3 = lVar.f344655h;
            boolean z17 = lVar.f344654g;
            if (iOrdinal == 0) {
                if (z17) {
                    concurrentHashMap2.remove(str2);
                }
                f fVar = (f) concurrentHashMap3.remove(str2);
                a aVar = a.f344628a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                a.f344629b.append("\n*** " + Process.myTid() + ' ' + aVar.c(key, i16) + ' ' + aVar.b(fVar, jCurrentTimeMillis));
                aVar.a(jCurrentTimeMillis);
                return;
            }
            if (iOrdinal == 2) {
                if (z17) {
                    concurrentHashMap2.remove(str2);
                }
                f fVar2 = (f) concurrentHashMap3.remove(str2);
                a aVar2 = a.f344628a;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                a.f344629b.append("\n||| " + Process.myTid() + ' ' + aVar2.c(key, i16) + ' ' + aVar2.b(fVar2, jCurrentTimeMillis2));
                aVar2.a(jCurrentTimeMillis2);
                return;
            }
            if (iOrdinal == 3) {
                long j18 = j16 >= 0 ? j16 / 1000000 : 0L;
                if (z17) {
                    concurrentHashMap2.put(str2, new c(SystemClock.uptimeMillis() + j18, null, 0));
                }
                state.toString();
                concurrentHashMap3.put(str2, new f(System.currentTimeMillis(), j18, 0L, state, null));
                return;
            }
            if (iOrdinal == 5) {
                if (z17) {
                    c cVar = (c) concurrentHashMap2.get(str2);
                    if (cVar != null) {
                        cVar.f344635b = Thread.currentThread();
                    }
                    concurrentHashMap2.remove(str2);
                }
                state.toString();
                f fVar3 = (f) concurrentHashMap3.get(str2);
                if (fVar3 != null) {
                    fVar3.f344642c = System.currentTimeMillis();
                }
                if (fVar3 != null) {
                    fVar3.f344643d = state;
                }
                if (fVar3 == null) {
                    return;
                }
                fVar3.f344644e = pool;
                return;
            }
            if (iOrdinal != 6) {
                return;
            }
            f fVar4 = (f) concurrentHashMap3.remove(str2);
            StringBuilder sb6 = new StringBuilder("<<< ");
            sb6.append(str2);
            sb6.append(" state=");
            sb6.append(state);
            sb6.append(" cost=");
            sb6.append(j16);
            sb6.append("ms/");
            sb6.append(j17);
            sb6.append("ms ");
            sb6.append(pool);
            sb6.append(" start@=");
            sb6.append(fVar4 != null ? Long.valueOf(fVar4.f344640a) : null);
            sb6.append("ms delay=");
            sb6.append(fVar4 != null ? Long.valueOf(fVar4.f344641b) : null);
            sb6.append("ms run@=");
            sb6.append(fVar4 != null ? Long.valueOf(fVar4.f344642c) : null);
            String string2 = sb6.toString();
            a aVar3 = a.f344628a;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            a.f344629b.append("\n<<< " + Process.myTid() + ' ' + aVar3.c(key, i16) + ' ' + j16 + '/' + j17 + ' ' + (pool.length() == 0 ? '-' : pool.charAt(0)) + ' ' + aVar3.b(fVar4, jCurrentTimeMillis3));
            aVar3.a(jCurrentTimeMillis3);
            if (!z17 || j16 < 600000) {
                return;
            }
            String str3 = z.f51272c;
            ql3.f fVar5 = ql3.f.INSTANCE;
            e[] eVarArr = e.f344639d;
            fVar5.c(18762, 4, string2, key, 17, str3);
        }
    }

    @Override // rd5.m
    public void shutdown() {
        m2.s("ThreadPool.Profiler", "shutdown", null);
        this.f344649a.f344653f.clear();
    }
}
