package com.tencent.mm.vfs;

import java.util.Map;
import java.util.SortedMap;

/* loaded from: classes10.dex */
public final class a2 implements j65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f199463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SortedMap f199464b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SortedMap f199465c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g6 f199466d;

    public a2(Map map, SortedMap sortedMap, SortedMap sortedMap2, g6 g6Var) {
        this.f199463a = map;
        this.f199464b = sortedMap;
        this.f199465c = sortedMap2;
        this.f199466d = g6Var;
    }

    @Override // j65.a
    public Iterable a(Object obj) {
        String str = (String) obj;
        f1 f1Var = new f1(str);
        Map map = this.f199463a;
        String strA = f1Var.a(map);
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (strA == null) {
            return p0Var;
        }
        q2 q2VarB = new NativeFileSystem(str).b(map);
        kotlin.jvm.internal.o.f(q2VarB, "configure(...)");
        Integer num = (Integer) this.f199464b.get(strA);
        int iIntValue = num != null ? num.intValue() : 0;
        Iterable list = q2VarB.list("");
        return list == null ? p0Var : new j65.b(list, new i6(iIntValue, strA, (di5.p) this.f199465c.get(strA), this.f199466d));
    }
}
