package com.tencent.mm.matrix;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class l0 extends com.tencent.matrix.lifecycle.a {
    @Override // com.tencent.matrix.lifecycle.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j("MicroMsg.VivoPromotionLeakFixer", "fixVivoPromotionLeak", null);
        oh5.g gVar = n0.f64816a;
        try {
            StringBuilder sb6 = new StringBuilder("before fix animationHandles=");
            oh5.g gVar2 = n0.f64818c;
            sb6.append((LinkedHashMap) ((oh5.n) gVar2).getValue());
            sb6.append(", mAnimationObjs=");
            oh5.g gVar3 = n0.f64819d;
            sb6.append((LinkedHashMap) ((oh5.n) gVar3).getValue());
            m2.j("MicroMsg.VivoPromotionLeakFixer", sb6.toString(), null);
            ((LinkedHashMap) ((oh5.n) gVar2).getValue()).clear();
            ((LinkedHashMap) ((oh5.n) gVar3).getValue()).clear();
            m2.j("MicroMsg.VivoPromotionLeakFixer", "animationHandles=" + ((LinkedHashMap) ((oh5.n) gVar2).getValue()) + ", mAnimationObjs=" + ((LinkedHashMap) ((oh5.n) gVar3).getValue()), null);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.VivoPromotionLeakFixer", th6, "", new Object[0]);
        }
    }
}
