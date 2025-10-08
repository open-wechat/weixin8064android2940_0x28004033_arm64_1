package com.tencent.mm.feature.performance.scheduler;

import android.os.Bundle;
import android.os.CancellationSignal;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/feature/performance/scheduler/f0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "com/tencent/mm/feature/performance/scheduler/e0", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class f0 implements k0 {

    /* renamed from: a */
    public static final e0 f63739a = new e0(null);

    /* renamed from: b */
    public static final ConcurrentHashMap f63740b = new ConcurrentHashMap();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        CancellationSignal cancellationSignal;
        oh5.f0 f0Var;
        Bundle bundle = (Bundle) obj;
        kotlin.jvm.internal.o.d(bundle);
        boolean zOnTaskExecute = false;
        try {
            boolean z16 = bundle.getBoolean("key_is_cancel", false);
            String string = bundle.getString("key_task_name");
            m2.j("MicroMsg.BgScheduler", "isCancel " + z16 + " task " + string, null);
            ConcurrentHashMap concurrentHashMap = f63740b;
            kotlin.jvm.internal.o.d(string);
            Object obj2 = concurrentHashMap.get(string);
            if (obj2 == null) {
                m2.j("MicroMsg.BgScheduler", "create " + string + " instance", null);
                obj2 = (jo3.a) Class.forName(string).newInstance();
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(string, obj2);
                if (objPutIfAbsent != null) {
                    obj2 = objPutIfAbsent;
                }
            }
            jo3.a aVar = (jo3.a) obj2;
            if (z16) {
                kotlin.jvm.internal.o.d(aVar);
                synchronized (aVar) {
                    cancellationSignal = aVar.cancellationSignal;
                }
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.e("MicroMsg.BgScheduler", string.concat(".cancellationSignal is null !!!"), null);
                }
                aVar.onTaskCanceled();
            } else {
                kotlin.jvm.internal.o.d(aVar);
                synchronized (aVar) {
                    aVar.cancellationSignal = new CancellationSignal();
                }
                zOnTaskExecute = aVar.onTaskExecute(aVar.cancellationSignal);
            }
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.BgScheduler", th6, "", new Object[0]);
        }
        return new IPCBoolean(zOnTaskExecute);
    }
}
