package com.tencent.mm.plugin.appbrand;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class u2 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f84047d;

    public u2(AppBrandRuntime appBrandRuntime) {
        this.f84047d = appBrandRuntime;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        nc ncVar = (nc) obj;
        nc ncVar2 = (nc) obj2;
        if (ncVar == ncVar2) {
            return 0;
        }
        return ncVar.hashCode() - ncVar2.hashCode();
    }
}
