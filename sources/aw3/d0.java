package aw3;

import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f10169d;

    public d0(e0 e0Var) {
        this.f10169d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$6$1");
        TwistRoateCardsView.a(this.f10169d.f10171d).c();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$6$1");
    }
}
