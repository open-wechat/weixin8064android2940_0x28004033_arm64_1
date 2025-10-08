package com.tencent.mm.vfs;

import java.util.HashSet;

/* loaded from: classes10.dex */
public final class l0 implements j65.a, j65.d {

    /* renamed from: a, reason: collision with root package name */
    public final String f199726a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f199727b = new HashSet();

    public l0(String str) {
        this.f199726a = str;
    }

    @Override // j65.a
    public Iterable a(Object obj) {
        return ((q2) obj).y(this.f199726a);
    }

    @Override // j65.d
    public boolean b(Object obj) {
        String str = (String) obj;
        return str == null || !this.f199727b.add(str);
    }
}
