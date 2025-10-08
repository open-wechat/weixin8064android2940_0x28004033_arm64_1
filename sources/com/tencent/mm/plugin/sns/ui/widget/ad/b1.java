package com.tencent.mm.plugin.sns.ui.widget.ad;

import com.tencent.mm.autogen.events.SnsAdBonusSlideEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import dl.uu;

/* loaded from: classes4.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f161125d;

    /* renamed from: e */
    public final /* synthetic */ int f161126e;

    /* renamed from: f */
    public final /* synthetic */ int f161127f;

    /* renamed from: g */
    public final /* synthetic */ int f161128g;

    public b1(OverScrollLinearout overScrollLinearout, int i16, int i17, int i18, int i19) {
        this.f161125d = i16;
        this.f161126e = i17;
        this.f161127f = i18;
        this.f161128g = i19;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout$1");
        StringBuilder sb6 = new StringBuilder("the onScrollChanged: l is ");
        sb6.append(this.f161125d);
        sb6.append(", t is ");
        int i16 = this.f161126e;
        sb6.append(i16);
        sb6.append(", old l is ");
        sb6.append(this.f161127f);
        sb6.append(", oldt is ");
        int i17 = this.f161128g;
        sb6.append(i17);
        m2.s("OverScrollLinearout", sb6.toString(), null);
        SnsAdBonusSlideEvent snsAdBonusSlideEvent = new SnsAdBonusSlideEvent();
        uu uuVar = snsAdBonusSlideEvent.f52128g;
        uuVar.getClass();
        uuVar.f214296a = i16;
        uuVar.getClass();
        uuVar.f214297b = i17;
        snsAdBonusSlideEvent.e();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.ad.OverScrollLinearout$1");
    }
}
