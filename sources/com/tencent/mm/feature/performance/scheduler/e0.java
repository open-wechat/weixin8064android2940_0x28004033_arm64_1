package com.tencent.mm.feature.performance.scheduler;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class e0 {
    public e0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(Class task, boolean z16) {
        kotlin.jvm.internal.o.g(task, "task");
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_cancel", z16);
        bundle.putString("key_task_name", task.getName());
        m2.j("MicroMsg.BgScheduler", "isCancel " + z16 + " task " + task.getName(), null);
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, f0.class);
        if (iPCBoolean != null) {
            return iPCBoolean.f64400d;
        }
        return false;
    }
}
