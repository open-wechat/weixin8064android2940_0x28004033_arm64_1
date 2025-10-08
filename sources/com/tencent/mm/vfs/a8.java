package com.tencent.mm.vfs;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes10.dex */
public class a8 implements j65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b8 f199481a;

    public a8(b8 b8Var) {
        this.f199481a = b8Var;
    }

    @Override // j65.a
    public Iterable a(Object obj) {
        q2 q2Var = (q2) obj;
        Set setSingleton = Collections.singleton(q2Var);
        if (!(q2Var instanceof p2)) {
            return setSingleton;
        }
        b8 b8Var = this.f199481a;
        return (b8Var == null || b8Var.accept(q2Var)) ? new j65.i(setSingleton, new j65.b(((p2) q2Var).A(), this)) : setSingleton;
    }
}
