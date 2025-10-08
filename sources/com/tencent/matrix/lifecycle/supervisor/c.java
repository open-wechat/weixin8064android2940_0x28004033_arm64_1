package com.tencent.matrix.lifecycle.supervisor;

import android.content.Context;
import android.os.Process;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final ProcessToken[] a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Collection collectionValues = DispatcherStateOwner.dispatchOwners.values();
        kotlin.jvm.internal.o.f(collectionValues, "dispatchOwners.values");
        Collection<DispatcherStateOwner> collection = collectionValues;
        ArrayList arrayList = new ArrayList(ph5.d0.q(collection, 10));
        for (DispatcherStateOwner dispatcherStateOwner : collection) {
            String statefulName = dispatcherStateOwner.getName();
            boolean zActive = dispatcherStateOwner.getAttachedSource().active();
            kotlin.jvm.internal.o.g(statefulName, "statefulName");
            int iMyPid = Process.myPid();
            String strB = vi.m.b(context);
            kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(context)");
            arrayList.add(new ProcessToken(iMyPid, strB, statefulName, zActive));
        }
        Object[] array = arrayList.toArray(new ProcessToken[0]);
        if (array != null) {
            return (ProcessToken[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
