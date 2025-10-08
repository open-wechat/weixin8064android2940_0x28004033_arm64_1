package com.tencent.mm.plugin.appbrand;

import java.util.Comparator;

/* loaded from: classes6.dex */
public class v2 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f85386d;

    public v2(AppBrandRuntime appBrandRuntime) {
        this.f85386d = appBrandRuntime;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Runnable runnable = (Runnable) obj;
        Runnable runnable2 = (Runnable) obj2;
        if (runnable == runnable2) {
            return 0;
        }
        return runnable.hashCode() - runnable2.hashCode();
    }
}
