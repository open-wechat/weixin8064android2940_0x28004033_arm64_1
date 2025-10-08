package com.tencent.mm.vfs;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes10.dex */
public final class m3 implements x5 {

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f199757b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f199758c = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final f1 f199759a;

    public m3(String idEnvStr) {
        kotlin.jvm.internal.o.g(idEnvStr, "idEnvStr");
        this.f199759a = new f1(idEnvStr);
    }

    @Override // com.tencent.mm.vfs.x5
    public w5 b(Map env) {
        kotlin.jvm.internal.o.g(env, "env");
        String strA = this.f199759a.a(env);
        if (strA == null) {
            return null;
        }
        k3 k3Var = new k3(strA);
        HashMap map = f199757b;
        synchronized (map) {
            ArrayList arrayList = (ArrayList) map.get(strA);
            if (arrayList != null) {
                ph5.h0.A(arrayList, l3.f199751d);
                arrayList.add(new WeakReference(k3Var));
            } else {
                map.put(strA, ph5.c0.d(new WeakReference(k3Var)));
            }
            if (f199758c.contains(strA)) {
                k3Var.f199714b = false;
            }
        }
        return k3Var;
    }
}
