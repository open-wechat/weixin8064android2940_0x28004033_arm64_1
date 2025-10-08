package com.tencent.mm.wallet_core.ui;

import java.util.Comparator;

/* loaded from: classes7.dex */
public final class d2 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f200772d = new d2();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        f2 f2Var = (f2) obj;
        f2 f2Var2 = (f2) obj2;
        int i16 = kotlin.jvm.internal.o.i(f2Var.f200784a.f360363a, f2Var2.f200784a.f360363a);
        return i16 != 0 ? i16 : f2Var.f200784a.f360364b.compareTo(f2Var2.f200784a.f360364b);
    }
}
