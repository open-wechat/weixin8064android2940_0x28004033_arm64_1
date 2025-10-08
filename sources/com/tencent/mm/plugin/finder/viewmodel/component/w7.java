package com.tencent.mm.plugin.finder.viewmodel.component;

import android.util.LruCache;
import android.util.SparseArray;

/* loaded from: classes2.dex */
public final class w7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SparseArray f128161d;

    /* renamed from: e */
    public final /* synthetic */ y7 f128162e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(SparseArray sparseArray, y7 y7Var) {
        super(0);
        this.f128161d = sparseArray;
        this.f128162e = y7Var;
    }

    @Override // di5.a
    public Object invoke() {
        SparseArray sparseArray = this.f128161d;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            sparseArray.keyAt(i16);
            sf2.w0 w0Var = (sf2.w0) sparseArray.valueAt(i16);
            y7 y7Var = this.f128162e;
            ((LruCache) ((oh5.n) y7Var.f128372f).getValue()).put(w0Var.f355638c, w0Var);
            y7Var.D3(w0Var);
        }
        return oh5.f0.f319900a;
    }
}
