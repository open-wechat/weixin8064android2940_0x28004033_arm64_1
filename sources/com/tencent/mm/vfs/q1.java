package com.tencent.mm.vfs;

import com.tencent.stubs.logger.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class q1 implements v5 {

    /* renamed from: a, reason: collision with root package name */
    public static final q1 f199820a = new q1();

    @Override // com.tencent.mm.vfs.v5
    public void a(String id6, FileSystem fs5, int i16, Map p16) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(fs5, "fs");
        kotlin.jvm.internal.o.g(p16, "p");
        Object obj = p16.get("deleteFiles");
        Object obj2 = p16.get("deleteSize");
        e7 e7Var = e7.f199597a;
        ConcurrentHashMap concurrentHashMap = e7.f199602f;
        Log.i("VFS.Expire", "[" + id6 + "] deleted count: " + obj + ", size: " + obj2);
        if (!concurrentHashMap.containsKey(id6) || (arrayList = (ArrayList) concurrentHashMap.get(id6)) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n1 n1Var = (n1) it.next();
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
            n1Var.a(id6, iIntValue, ((Long) obj2).longValue());
        }
    }
}
