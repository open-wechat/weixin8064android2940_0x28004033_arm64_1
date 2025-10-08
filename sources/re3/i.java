package re3;

import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import rd5.t;

/* loaded from: classes11.dex */
public final class i implements t {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f344646a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f344647b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f344648c;

    public i(l lVar) {
        this.f344648c = lVar;
        boolean zL = qy1.d.g().l("clicfg_threadpool_hook_looper_enable", true, true, true);
        m2.s("ThreadPool.Profiler", "[isHookResetLooper] " + zL, null);
        this.f344646a = zL;
        this.f344647b = new ConcurrentHashMap();
    }

    @Override // rd5.t
    public void a(Thread thread, String task) {
        o.g(thread, "thread");
        o.g(task, "task");
        if (this.f344648c.f344654g) {
            Pattern patternCompile = Pattern.compile("[0-9]\\d*");
            o.f(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(task).replaceAll("?");
            o.f(strReplaceAll, "replaceAll(...)");
            ConcurrentHashMap concurrentHashMap = this.f344647b;
            if (concurrentHashMap.contains(strReplaceAll)) {
                return;
            }
            String str = "task=" + strReplaceAll + ' ' + thread;
            m2.s("ThreadPool.Profiler", "[onLooperPreparedAtTask] " + str, null);
            ql3.f fVar = ql3.f.INSTANCE;
            e[] eVarArr = e.f344639d;
            fVar.c(18762, 16, str, task, 17, z.f51272c);
            concurrentHashMap.put(strReplaceAll, String.valueOf(thread));
        }
    }

    @Override // rd5.t
    public boolean b() {
        return this.f344646a;
    }

    @Override // rd5.t
    public boolean c() {
        return false;
    }

    @Override // rd5.t
    public boolean d() {
        return true;
    }
}
