package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class db implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ eb f158369d;

    public db(eb ebVar) {
        this.f158369d = ebVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$12$1");
        eb ebVar = this.f158369d;
        Context applicationContext = ebVar.f158471a.getApplicationContext();
        if (applicationContext != null) {
            tw4.u7.g(applicationContext, "\u5e7f\u544a\u65e0\u6548\uff0c\u5df2\u4e3a\u4f60\u5173\u95ed");
        }
        ebVar.f158471a.d8();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$12$1");
    }
}
