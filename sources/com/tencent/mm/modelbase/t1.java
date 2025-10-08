package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class t1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public long f66701d = 10;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f66702e;

    public t1(s1 s1Var) {
        this.f66702e = s1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        s1 s1Var = this.f66702e;
        if (s1Var.f66669d == null) {
            long j16 = this.f66701d;
            this.f66701d = j16 - 1;
            if (j16 > 0) {
                return true;
            }
        }
        s1Var.x(3);
        return false;
    }
}
