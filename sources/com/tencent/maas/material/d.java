package com.tencent.maas.material;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.material.MJMaterialManagerCallback$MJMaterialManagerCallbackArg;
import com.tencent.mm.sdk.platformtools.m2;
import rq0.e5;

/* loaded from: classes6.dex */
public class d extends MJMaterialManagerCallback$BaseCallback {

    /* renamed from: a */
    public final a f29684a;

    public d(MJMaterialManager mJMaterialManager, a aVar) {
        super(mJMaterialManager);
        this.f29684a = aVar;
    }

    @Override // com.tencent.maas.material.MJMaterialManagerCallback$BaseCallback
    public void onInvoke(MJMaterialManager mJMaterialManager, Object obj) {
        MJMaterialManagerCallback$MJMaterialManagerCallbackArg.CompleteArg completeArg = (MJMaterialManagerCallback$MJMaterialManagerCallbackArg.CompleteArg) obj;
        a aVar = this.f29684a;
        if (aVar == null || completeArg == null) {
            return;
        }
        MJError mJError = completeArg.error;
        e5 e5Var = (e5) aVar;
        String str = e5Var.f347898a;
        if (mJError != null) {
            m2.e("MaterialResourceLoadUIC", "onComplete: materialID = " + str + ", mjError " + mJError.f29625ec.getErrorCode() + ", " + mJError.message, null);
        } else {
            m2.j("MaterialResourceLoadUIC", "onComplete: materialID = " + str + ", load success", null);
        }
        e5Var.f347899b.invoke(mJError);
    }
}
