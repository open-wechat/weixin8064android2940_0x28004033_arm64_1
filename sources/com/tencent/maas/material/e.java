package com.tencent.maas.material;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.material.MJMaterialManagerCallback$MJMaterialManagerCallbackArg;
import com.tencent.mm.sdk.platformtools.m2;
import rq0.f5;

/* loaded from: classes6.dex */
public class e extends MJMaterialManagerCallback$BaseCallback {

    /* renamed from: a */
    public final b f29685a;

    public e(MJMaterialManager mJMaterialManager, b bVar) {
        super(mJMaterialManager);
        this.f29685a = bVar;
    }

    @Override // com.tencent.maas.material.MJMaterialManagerCallback$BaseCallback
    public void onInvoke(MJMaterialManager mJMaterialManager, Object obj) {
        MJMaterialManagerCallback$MJMaterialManagerCallbackArg.MaterialPackCompleteArg materialPackCompleteArg = (MJMaterialManagerCallback$MJMaterialManagerCallbackArg.MaterialPackCompleteArg) obj;
        b bVar = this.f29685a;
        if (bVar == null || materialPackCompleteArg == null) {
            return;
        }
        MJMaterialPack mJMaterialPack = materialPackCompleteArg.materialPack;
        MJError mJError = materialPackCompleteArg.error;
        f5 f5Var = (f5) bVar;
        g gVar = f5Var.f347923a;
        if (mJError != null) {
            m2.e("MaterialResourceLoadUIC", "onComplete: MaterialScene = " + gVar + ", mjError " + mJError.f29625ec.getErrorCode() + ", " + mJError.message, null);
        } else {
            m2.j("MaterialResourceLoadUIC", "onComplete: MaterialScene = " + gVar + ", load success", null);
        }
        f5Var.f347924b.invoke(mJMaterialPack, mJError);
    }
}
