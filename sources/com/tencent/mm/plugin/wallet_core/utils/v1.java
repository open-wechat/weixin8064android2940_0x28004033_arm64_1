package com.tencent.mm.plugin.wallet_core.utils;

import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.plugin.mall.ui.u2;

/* loaded from: classes4.dex */
public class v1 implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x1 f170959a;

    public v1(x1 x1Var) {
        this.f170959a = x1Var;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        x1 x1Var;
        if (iTransmitKvData == null || (x1Var = this.f170959a) == null || iTransmitKvData.getInt("pay.settings.refreshentrance") != 1) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("callbackEventType", 1);
        ((u2) x1Var).a(bundle);
    }
}
