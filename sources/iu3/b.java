package iu3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f272549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f272551f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f272552g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f272553h;

    public b(g gVar, SnsInfo snsInfo, int i16, boolean z16, String str) {
        this.f272553h = gVar;
        this.f272549d = snsInfo;
        this.f272550e = i16;
        this.f272551f = z16;
        this.f272552g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$2");
        try {
            g.a(this.f272553h, this.f272549d, this.f272550e, this.f272551f);
        } catch (Throwable th6) {
            m2.e("SnsAd.DynamicUpdate", "doUpdateAdFinderLivingProduct exp, snsId=" + this.f272552g + ", exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$2");
    }
}
