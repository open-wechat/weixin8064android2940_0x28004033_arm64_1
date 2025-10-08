package com.tencent.mm.smiley;

import android.util.SparseArray;
import android.util.SparseIntArray;

/* loaded from: classes10.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f182843a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f182844b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f182845c = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f182846d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final v1 f182847e;

    public p(kotlin.jvm.internal.i iVar) {
        new SparseIntArray();
        this.f182847e = d0.f182747a.f182759a;
    }

    public void a(CharSequence charSequence, int i16, int i17, a1 matchCallback) {
        kotlin.jvm.internal.o.g(matchCallback, "matchCallback");
        new r(this.f182847e).a(charSequence, i16, i17, matchCallback);
    }
}
