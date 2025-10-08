package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.mall.ui.u2;

/* loaded from: classes4.dex */
public class u1 implements com.tencent.mm.wallet_core.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x1 f170957a;

    public u1(x1 x1Var) {
        this.f170957a = x1Var;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        x1 x1Var = this.f170957a;
        if (!(x1Var != null) || !(i16 == -1)) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("callbackEventType", 2);
        ((u2) x1Var).a(bundle2);
        return null;
    }
}
