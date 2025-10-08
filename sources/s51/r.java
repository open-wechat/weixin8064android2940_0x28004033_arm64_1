package s51;

import com.tencent.mm.plugin.appbrand.utils.p0;
import com.tencent.mm.plugin.appbrand.utils.q4;
import com.tencent.mm.plugin.appbrand.utils.r2;
import com.tencent.mm.plugin.appbrand.utils.r4;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes8.dex */
public class r extends q {
    public static final int CTRL_INDEX = 1183;
    public static final String NAME = "createLoadSubPackageTaskForWaiter";

    @Override // u51.b
    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        r2 r2VarA = p0.a(lVar);
        String tag = "AwaitTagLoadSubPackage_" + str;
        kotlin.jvm.internal.o.g(tag, "tag");
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        ConcurrentHashMap concurrentHashMap = ((r4) r2VarA).f85291d;
        kotlin.jvm.internal.o.d(conditionNewCondition);
        concurrentHashMap.put(tag, new q4(reentrantLock, conditionNewCondition));
    }

    @Override // s51.q
    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, da1.f fVar, String str2, String str3) {
        super.D(lVar, str, fVar, str2, str3);
        String tag = "AwaitTagLoadSubPackage_" + str;
        r4 r4Var = (r4) p0.a(lVar);
        kotlin.jvm.internal.o.g(tag, "tag");
        q4 q4Var = (q4) r4Var.f85291d.remove(tag);
        if (q4Var != null) {
            r4Var.f85292e.put(tag, fVar);
            ReentrantLock reentrantLock = q4Var.f85281a;
            reentrantLock.lock();
            q4Var.f85282b.signalAll();
            reentrantLock.unlock();
        }
    }
}
