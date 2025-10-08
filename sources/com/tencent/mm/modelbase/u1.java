package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class u1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f66713d;

    public u1(s1 s1Var) {
        this.f66713d = s1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        s1 s1Var = this.f66713d;
        boolean z16 = false;
        if (s1Var.f66682t == null) {
            return false;
        }
        s1Var.f66672g.size();
        s1Var.f66673h.size();
        boolean z17 = s1Var.f66676n;
        g2 g2Var = s1Var.f66682t;
        if (s1Var.f66684v && s1Var.f66672g.isEmpty() && s1Var.f66673h.isEmpty()) {
            z16 = true;
        }
        g2Var.o(s1Var, z16);
        return true;
    }
}
