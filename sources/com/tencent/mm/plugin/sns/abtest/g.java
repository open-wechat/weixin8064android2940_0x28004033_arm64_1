package com.tencent.mm.plugin.sns.abtest;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsFinishBlockUserEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.pv;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f152816a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static final IListener f152817b;

    static {
        final b0 b0Var = b0.f50648d;
        f152817b = new IListener<SnsFinishBlockUserEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.abtest.SellerABTestManager$1
            {
                this.__eventId = -1604164515;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager$1");
                SnsFinishBlockUserEvent snsFinishBlockUserEvent = (SnsFinishBlockUserEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager$1");
                if (snsFinishBlockUserEvent instanceof SnsFinishBlockUserEvent) {
                    pv pvVar = snsFinishBlockUserEvent.f52149g;
                    boolean z16 = pvVar.f213876a;
                    long j16 = pvVar.f213877b;
                    if (j16 != 0) {
                        Set set = g.f152816a;
                        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
                        Set set2 = g.f152816a;
                        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
                        if (((HashSet) set2).contains(Long.valueOf(j16))) {
                            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
                            SnsMethodCalculate.markStartTimeMs("endABTestWhenFinishBlock", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
                            SnsMethodCalculate.markEndTimeMs("endABTestWhenFinishBlock", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
                            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager$1");
                return false;
            }
        };
    }

    public static void a() {
        SnsMethodCalculate.markStartTimeMs("startABTest", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
        SnsMethodCalculate.markEndTimeMs("startABTest", "com.tencent.mm.plugin.sns.abtest.SellerABTestManager");
    }
}
