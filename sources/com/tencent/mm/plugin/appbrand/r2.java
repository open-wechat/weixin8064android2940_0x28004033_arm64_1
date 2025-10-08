package com.tencent.mm.plugin.appbrand;

import android.util.SparseArray;
import java.util.Set;

/* loaded from: classes8.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ec f82668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f82669e;

    public r2(AppBrandRuntime appBrandRuntime, ec ecVar) {
        this.f82669e = appBrandRuntime;
        this.f82668d = ecVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SparseArray sparseArray = this.f82669e.J1;
        ec ecVar = this.f82668d;
        Set set = (Set) sparseArray.get(ecVar.f73586a);
        if (set != null) {
            set.remove(ecVar);
        }
    }
}
