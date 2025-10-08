package xt3;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import rt.a0;
import rt.c0;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f427626d;

    public a(String str) {
        this.f427626d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.adop.AdOpHelper$tryPreloadResource$1");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.adop.AdOpHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.adop.AdOpHelper");
        StringBuilder sb6 = new StringBuilder("checkUpdate avatar:");
        String str = this.f427626d;
        sb6.append(str);
        m2.j("AdOpHelper", sb6.toString(), null);
        ((w) ((c0) n0.c(c0.class))).Ia(str);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.aa().b(str);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.adop.AdOpHelper$tryPreloadResource$1");
    }
}
