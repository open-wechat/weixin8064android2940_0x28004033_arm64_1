package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class p10 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q10 f102843d;

    public p10(q10 q10Var) {
        this.f102843d = q10Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        q10 q10Var = this.f102843d;
        if (q10Var.f102922c) {
            q10Var.f102923d = null;
            q10Var.f102922c = false;
            ((i7) q10Var.f102920a).b(1, -1, null, q10Var.f102921b, null);
        }
        return false;
    }
}
