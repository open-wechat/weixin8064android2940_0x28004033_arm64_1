package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public class t4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public float f84996d = 50.0f;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v4 f84997e;

    public t4(v4 v4Var, h4 h4Var) {
        this.f84997e = v4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        float f16 = this.f84996d;
        if (f16 >= 100.0f) {
            return false;
        }
        this.f84996d = f16 + 0.33f;
        v4 v4Var = this.f84997e;
        if (v4Var.V.getVisibility() != 0) {
            return true;
        }
        v4Var.f85038p0.setProgress(this.f84996d);
        return true;
    }
}
