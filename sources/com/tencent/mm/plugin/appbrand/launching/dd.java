package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcelable;
import android.util.SparseIntArray;
import com.tencent.mm.plugin.appbrand.api.ParcelableMultiTaskData;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class dd {

    /* renamed from: a, reason: collision with root package name */
    public static final dd f79685a = new dd();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f79686b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final SparseIntArray f79687c = new SparseIntArray();

    public static final void b(AppBrandInitConfigWC initConfig, LaunchParcel launchParcel) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        kotlin.jvm.internal.o.g(launchParcel, "launchParcel");
        j11.w0 w0VarF = g5.f79741a.f(launchParcel.Q);
        j11.z0 z0Var = w0VarF != null ? w0VarF.K : null;
        if (z0Var != null && !f79685a.a(z0Var)) {
            f79686b.put(initConfig, z0Var);
        }
        Parcelable parcelable = launchParcel.X;
        initConfig.f72879r2 = parcelable instanceof ParcelableMultiTaskData ? (ParcelableMultiTaskData) parcelable : null;
        initConfig.f72885x2 = launchParcel.f80029q1;
        initConfig.f72878q2 = w0VarF != null ? w0VarF.L : false;
        launchParcel.f80042z = null;
    }

    public final boolean a(j11.z0 z0Var) {
        boolean z16;
        SparseIntArray sparseIntArray = f79687c;
        synchronized (sparseIntArray) {
            z16 = sparseIntArray.get(z0Var.hashCode(), 0) == 1;
        }
        return z16;
    }
}
