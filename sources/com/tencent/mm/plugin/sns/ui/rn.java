package com.tencent.mm.plugin.sns.ui;

import android.util.Base64;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class rn implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSightPlayerUI f160473d;

    public rn(SnsSightPlayerUI snsSightPlayerUI) {
        this.f160473d = snsSightPlayerUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
        int i16 = SnsSightPlayerUI.Z;
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsSightPlayerUI snsSightPlayerUI = this.f160473d;
        boolean z16 = snsSightPlayerUI.f157592i;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (!z16) {
            SnsSightPlayerUI.M6(snsSightPlayerUI).post(new qn(this));
        }
        SnsSightPlayerUI.V6(snsSightPlayerUI).setLoop(true);
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        snsSightPlayerUI.f157588e.f306647i.f314648b++;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        snsSightPlayerUI.Z6(false);
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSightPlayerUI", "on play video error, what %d extra %d", Integer.valueOf(i16), Integer.valueOf(i17));
        SnsSightPlayerUI snsSightPlayerUI = this.f160473d;
        SnsSightPlayerUI.V6(snsSightPlayerUI).stop();
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        boolean z16 = snsSightPlayerUI.f157606z;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        snsSightPlayerUI.f157606z = true;
        SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(com.tencent.mm.plugin.sight.base.e.b());
        sb6.append("[SnsSightPlayerUI] on play video error, what ");
        sb6.append(i16);
        sb6.append(" extra ");
        sb6.append(i17);
        sb6.append(", path=");
        String strT6 = SnsSightPlayerUI.T6(snsSightPlayerUI);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strT6 == null) {
            strT6 = "";
        }
        sb6.append(strT6);
        vs4.c.b(Base64.encodeToString(sb6.toString().getBytes(), 2), "FullScreenPlaySight");
        String strT62 = SnsSightPlayerUI.T6(snsSightPlayerUI);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new pn(this, com.tencent.mm.modelimage.c2.ya().t4(strT62, is4.a.g(snsSightPlayerUI.getContext()), snsSightPlayerUI.getContext(), -1), strT62));
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
        eo.k.b();
        int i16 = SnsSightPlayerUI.Z;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        this.f160473d.Z6(true);
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
        SnsMethodCalculate.markEndTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$4");
        return 0;
    }
}
