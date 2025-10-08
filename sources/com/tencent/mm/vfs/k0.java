package com.tencent.mm.vfs;

import java.util.HashSet;

/* loaded from: classes10.dex */
public final class k0 implements j65.a, j65.d {

    /* renamed from: a, reason: collision with root package name */
    public final String f199708a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f199709b = new HashSet();

    public k0(String str) {
        this.f199708a = str;
    }

    @Override // j65.a
    public Iterable a(Object obj) {
        return ((q2) obj).list(this.f199708a);
    }

    @Override // j65.d
    public boolean b(Object obj) {
        x1 x1Var = (x1) obj;
        return x1Var == null || !this.f199709b.add(x1Var.f199917a);
    }
}
