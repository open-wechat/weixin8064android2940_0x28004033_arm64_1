package com.tencent.mm.plugin.appbrand.app;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes8.dex */
public final class c extends com.tencent.mm.app.i6 {

    /* renamed from: d, reason: collision with root package name */
    public int f70692d;

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        int i16 = this.f70692d;
        if (i16 > 0) {
            this.f70692d = i16 + 1;
        } else {
            ad1.a.INST.a(activity);
            this.f70692d = 1;
        }
    }

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        int i16 = this.f70692d - 1;
        this.f70692d = i16;
        if (i16 <= 0) {
            ad1.a.INST.h();
        }
    }
}
