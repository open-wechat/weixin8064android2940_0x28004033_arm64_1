package com.tencent.mm.ipcinvoker;

import android.os.Parcelable;

/* loaded from: classes6.dex */
public abstract class f {
    public static final void a(String targetProcessName, Parcelable parcelable, j process, di5.l lVar) {
        kotlin.jvm.internal.o.g(targetProcessName, "targetProcessName");
        kotlin.jvm.internal.o.g(process, "process");
        d0.d(targetProcessName, parcelable, process.getClass(), lVar != null ? new e(lVar) : null);
    }

    public static final Parcelable b(String targetProcessName, Parcelable parcelable, k0 process) {
        kotlin.jvm.internal.o.g(targetProcessName, "targetProcessName");
        kotlin.jvm.internal.o.g(process, "process");
        return d0.f(targetProcessName, parcelable, process.getClass());
    }
}
