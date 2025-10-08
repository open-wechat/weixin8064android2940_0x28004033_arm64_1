package com.tencent.mm.xcompat.recyclerview.widget;

import android.util.SparseArray;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* loaded from: classes14.dex */
public class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f201202a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public int f201203b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final Set f201204c = Collections.newSetFromMap(new IdentityHashMap());

    public final l1 a(int i16) {
        SparseArray sparseArray = this.f201202a;
        l1 l1Var = (l1) sparseArray.get(i16);
        if (l1Var != null) {
            return l1Var;
        }
        l1 l1Var2 = new l1();
        sparseArray.put(i16, l1Var2);
        return l1Var2;
    }
}
