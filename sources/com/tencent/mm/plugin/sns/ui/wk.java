package com.tencent.mm.plugin.sns.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class wk extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yk f161466a;

    public wk(yk ykVar) {
        this.f161466a = ykVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onReceive", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr$1");
        if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SnsNetworkMgr", "connChangedBroadcastReceiver", null);
            yk ykVar = this.f161466a;
            int iA = yk.a(ykVar);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            int iB = ykVar.b();
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            ykVar.f161746b = iB;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SnsNetworkMgr", "network change current:%s change:%s", Integer.valueOf(iA), Integer.valueOf(yk.a(ykVar)));
            if (yk.a(ykVar) != iA) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                xk xkVar = ykVar.f161745a;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                if (xkVar != null) {
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                    xk xkVar2 = ykVar.f161745a;
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                    xkVar2.G(iA, yk.a(ykVar));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr$1");
    }
}
