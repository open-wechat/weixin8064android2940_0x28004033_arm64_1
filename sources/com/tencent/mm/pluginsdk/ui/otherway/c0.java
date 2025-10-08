package com.tencent.mm.pluginsdk.ui.otherway;

import java.util.Comparator;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class c0 implements Comparator {

    /* renamed from: d */
    public final /* synthetic */ Comparator f180494d;

    /* renamed from: e */
    public final /* synthetic */ HashMap f180495e;

    public c0(Comparator comparator, HashMap map) {
        this.f180494d = comparator;
        this.f180495e = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f180494d.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        d0 d0Var = d0.f180499a;
        HashMap map = this.f180495e;
        return rh5.a.b(Long.valueOf(d0Var.c((u) obj2, map)), Long.valueOf(d0Var.c((u) obj, map)));
    }
}
