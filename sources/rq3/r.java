package rq3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import xt.c0;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f348641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f348642e;

    public r(s sVar, String str, String str2) {
        this.f348641d = str;
        this.f348642e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.SnsAdService$1$1");
        ((c0) ((p70.i) n0.c(p70.i.class))).getClass();
        String businessType = this.f348641d;
        kotlin.jvm.internal.o.g(businessType, "businessType");
        qo4.q.f338554a.b(businessType, "", this.f348642e, 1);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.SnsAdService$1$1");
    }
}
