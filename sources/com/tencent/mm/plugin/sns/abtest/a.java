package com.tencent.mm.plugin.sns.abtest;

import android.content.Context;
import android.view.ContextMenu;
import android.view.ViewGroup;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinishSendNotInterestSnsEvent;
import com.tencent.mm.autogen.events.SnsFinishBlockUserEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.pv;
import dl.td;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a */
    public static long f152810a;

    /* renamed from: b */
    public static final IListener f152811b;

    /* renamed from: c */
    public static final IListener f152812c;

    static {
        final b0 b0Var = b0.f50648d;
        f152811b = new IListener<SnsFinishBlockUserEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$1
            {
                this.__eventId = -1604164515;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$1");
                SnsFinishBlockUserEvent snsFinishBlockUserEvent = (SnsFinishBlockUserEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$1");
                if (snsFinishBlockUserEvent instanceof SnsFinishBlockUserEvent) {
                    pv pvVar = snsFinishBlockUserEvent.f52149g;
                    boolean z16 = pvVar.f213876a;
                    long j16 = pvVar.f213877b;
                    if (j16 != 0 && a.a() != 0 && a.a() == j16) {
                        if (z16) {
                            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        } else {
                            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        }
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        SnsMethodCalculate.markStartTimeMs("endAbTest", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        a.f152810a = 0L;
                        SnsMethodCalculate.markEndTimeMs("endAbTest", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$1");
                return false;
            }
        };
        f152812c = new IListener<FinishSendNotInterestSnsEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$2
            {
                this.__eventId = 1511451476;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$2");
                FinishSendNotInterestSnsEvent finishSendNotInterestSnsEvent = (FinishSendNotInterestSnsEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$2");
                if (finishSendNotInterestSnsEvent instanceof FinishSendNotInterestSnsEvent) {
                    td tdVar = finishSendNotInterestSnsEvent.f51686g;
                    boolean z16 = tdVar.f214154a;
                    long j16 = tdVar.f214155b;
                    if (j16 != 0 && a.a() != 0 && j16 == a.a()) {
                        if (z16) {
                            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        } else {
                            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        }
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        SnsMethodCalculate.markStartTimeMs("endAbTest", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        a.f152810a = 0L;
                        SnsMethodCalculate.markEndTimeMs("endAbTest", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$2");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager$2");
                return false;
            }
        };
    }

    public static /* synthetic */ long a() {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        long j16 = f152810a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        return j16;
    }

    public static void b(ContextMenu contextMenu, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("dealAddNotInterestContextMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        SnsMethodCalculate.markEndTimeMs("dealAddNotInterestContextMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
    }

    public static void c(Context context, ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("startAbTest", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        SnsMethodCalculate.markEndTimeMs("startAbTest", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
    }
}
