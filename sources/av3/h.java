package av3;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol;
import mt3.a1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a */
    public final String f9660a;

    /* renamed from: b */
    public a1 f9661b;

    /* renamed from: c */
    public SnsInfo f9662c;

    /* renamed from: d */
    public q84 f9663d;

    /* renamed from: e */
    public ViewGroup f9664e;

    /* renamed from: f */
    public String f9665f;

    /* renamed from: g */
    public String f9666g;

    /* renamed from: h */
    public c f9667h;

    /* renamed from: i */
    public a f9668i;

    public h(String str) {
        this.f9660a = TextUtils.isEmpty(str) ? "OnlineVideoPlayBuilder" : str;
    }

    public h a(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("container", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        this.f9664e = viewGroup;
        SnsMethodCalculate.markEndTimeMs("container", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        return this;
    }

    public h b(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("mediaObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        this.f9663d = q84Var;
        SnsMethodCalculate.markEndTimeMs("mediaObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        return this;
    }

    public h c(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        this.f9662c = snsInfo;
        SnsMethodCalculate.markEndTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        return this;
    }

    public h d(String str) {
        SnsMethodCalculate.markStartTimeMs("snsLocalId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        this.f9666g = str;
        SnsMethodCalculate.markEndTimeMs("snsLocalId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(int r20, n04.w r21) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: av3.h.e(int, n04.w):void");
    }

    public h f(a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs(TencentMapServiceProtocol.SERVICE_NAME_STATISTIC, "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        this.f9661b = a1Var;
        SnsMethodCalculate.markEndTimeMs(TencentMapServiceProtocol.SERVICE_NAME_STATISTIC, "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        return this;
    }

    public h g(String str) {
        SnsMethodCalculate.markStartTimeMs("timelineId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        this.f9665f = str;
        SnsMethodCalculate.markEndTimeMs("timelineId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoPlayBuilder");
        return this;
    }
}
