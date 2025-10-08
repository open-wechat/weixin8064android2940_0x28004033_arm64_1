package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class f7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f79725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ILaunchWxaAppInfoNotify$LaunchInfoIpcWrapper f79726e;

    public f7(com.tencent.mm.plugin.appbrand.k6 k6Var, ILaunchWxaAppInfoNotify$LaunchInfoIpcWrapper iLaunchWxaAppInfoNotify$LaunchInfoIpcWrapper) {
        this.f79725d = k6Var;
        this.f79726e = iLaunchWxaAppInfoNotify$LaunchInfoIpcWrapper;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f79725d.O1.m(this.f79726e.f79559f.f28833d);
        if (TextUtils.isEmpty(this.f79726e.f79559f.f28835f)) {
            return;
        }
        new w41.a().u(this.f79725d, this.f79726e.f79559f.f28835f);
    }
}
