package com.tencent.mm.plugin.appbrand;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class t2 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f83765d;

    public t2(AppBrandRuntime appBrandRuntime) {
        this.f83765d = appBrandRuntime;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        oc ocVar = (oc) obj;
        oc ocVar2 = (oc) obj2;
        if (ocVar == ocVar2) {
            return 0;
        }
        return ocVar.hashCode() - ocVar2.hashCode();
    }
}
