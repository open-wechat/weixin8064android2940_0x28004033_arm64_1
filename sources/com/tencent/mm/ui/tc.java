package com.tencent.mm.ui;

import androidx.activity.result.ActivityResult;

/* loaded from: classes9.dex */
public class tc implements androidx.activity.result.b, oc {

    /* renamed from: a, reason: collision with root package name */
    public rc f196675a = null;

    /* renamed from: b, reason: collision with root package name */
    public androidx.activity.result.c f196676b = null;

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        androidx.activity.result.c cVar = this.f196676b;
        if (cVar != null) {
            cVar.b();
        }
        rc rcVar = this.f196675a;
        if (rcVar != null) {
            rcVar.a(activityResult.f4894d, activityResult.f4895e);
        }
    }
}
