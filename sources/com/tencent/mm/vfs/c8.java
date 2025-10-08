package com.tencent.mm.vfs;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public final class c8 implements j65.a {

    /* renamed from: a, reason: collision with root package name */
    public final q2 f199569a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f199570b;

    /* renamed from: c, reason: collision with root package name */
    public final b8 f199571c;

    /* renamed from: d, reason: collision with root package name */
    public final x1[] f199572d;

    /* renamed from: e, reason: collision with root package name */
    public final List f199573e;

    public c8(q2 q2Var, boolean z16, b8 b8Var) {
        this.f199569a = q2Var;
        this.f199570b = z16;
        this.f199571c = b8Var;
        x1[] x1VarArr = new x1[1];
        this.f199572d = x1VarArr;
        this.f199573e = Arrays.asList(x1VarArr);
    }

    @Override // j65.a
    public Iterable a(Object obj) {
        Iterable list;
        x1 x1Var = (x1) obj;
        this.f199572d[0] = x1Var;
        boolean z16 = x1Var.f199922f;
        List list2 = this.f199573e;
        if (!z16) {
            return list2;
        }
        b8 b8Var = this.f199571c;
        if (!(b8Var == null || b8Var.accept(x1Var)) || (list = this.f199569a.list(x1Var.f199917a)) == null) {
            return list2;
        }
        j65.b bVar = new j65.b(list, this);
        Set setSingleton = Collections.singleton(x1Var);
        return this.f199570b ? new j65.i(bVar, setSingleton) : new j65.i(setSingleton, bVar);
    }
}
