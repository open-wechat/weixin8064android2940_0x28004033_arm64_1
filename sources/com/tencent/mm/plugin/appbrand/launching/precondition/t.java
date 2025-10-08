package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public class t implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f80155d;

    public t(String str) {
        this.f80155d = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        s sVarL = s.l(this.f80155d);
        if (sVarL == null) {
            return false;
        }
        sVarL.d();
        return false;
    }
}
