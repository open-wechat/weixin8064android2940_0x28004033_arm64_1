package com.tencent.maas.lowerthird;

import c72.m0;
import com.tencent.maas.lowerthird.MJLowerThirdImageGeneratorCallback$MJLowerThirdImageGeneratorCallbackArg;

/* loaded from: classes12.dex */
public class c extends MJLowerThirdImageGeneratorCallback$BaseCallback {

    /* renamed from: a */
    public final b f29667a;

    public c(MJLowerThirdImageGenerator mJLowerThirdImageGenerator, b bVar) {
        super(mJLowerThirdImageGenerator);
        this.f29667a = bVar;
    }

    @Override // com.tencent.maas.lowerthird.MJLowerThirdImageGeneratorCallback$BaseCallback
    public void onInvoke(MJLowerThirdImageGenerator mJLowerThirdImageGenerator, Object obj) {
        MJLowerThirdImageGeneratorCallback$MJLowerThirdImageGeneratorCallbackArg.ImageCompleteArg imageCompleteArg = (MJLowerThirdImageGeneratorCallback$MJLowerThirdImageGeneratorCallbackArg.ImageCompleteArg) obj;
        b bVar = this.f29667a;
        if (bVar == null || imageCompleteArg == null) {
            return;
        }
        ((m0) bVar).f20107a.a(imageCompleteArg.bitmap);
    }
}
