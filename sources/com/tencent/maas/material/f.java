package com.tencent.maas.material;

import com.tencent.maas.material.MJMaterialManagerCallback$MJMaterialManagerCallbackArg;
import rq0.d5;

/* loaded from: classes6.dex */
public class f extends MJMaterialManagerCallback$BaseCallback {

    /* renamed from: a */
    public final c f29686a;

    public f(MJMaterialManager mJMaterialManager, c cVar, boolean z16) {
        super(mJMaterialManager, z16);
        this.f29686a = cVar;
    }

    @Override // com.tencent.maas.material.MJMaterialManagerCallback$BaseCallback
    public void onInvoke(MJMaterialManager mJMaterialManager, Object obj) {
        MJMaterialManagerCallback$MJMaterialManagerCallbackArg.ProgressArg progressArg = (MJMaterialManagerCallback$MJMaterialManagerCallbackArg.ProgressArg) obj;
        c cVar = this.f29686a;
        if (cVar == null || progressArg == null) {
            return;
        }
        ((d5) cVar).f347875a.invoke(Float.valueOf(progressArg.progress));
    }
}
