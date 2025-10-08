package bu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import mx0.w;

/* loaded from: classes4.dex */
public final class n implements w {

    /* renamed from: a */
    public final WeakReference f18130a;

    /* renamed from: b */
    public final WeakReference f18131b;

    /* renamed from: c */
    public final WeakReference f18132c;

    /* renamed from: d */
    public final AdClickActionInfo f18133d;

    /* renamed from: e */
    public final SnsInfo f18134e;

    /* renamed from: f */
    public final int f18135f;

    /* renamed from: g */
    public final int f18136g;

    public n(WeakReference weakReference, WeakReference weakReference2, WeakReference weakReference3, AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, int i16, int i17, String str) {
        this.f18130a = weakReference;
        this.f18131b = weakReference2;
        this.f18132c = weakReference3;
        this.f18133d = adClickActionInfo;
        this.f18134e = snsInfo;
        this.f18135f = i16;
        this.f18136g = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0371  */
    @Override // mx0.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(mx0.i0 r30) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bu3.n.a(mx0.i0):void");
    }

    @Override // mx0.w
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onTryFetch", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$AdGetContactCallback");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        m2.j("AdJumpWxKefuClick", "onTryFetch username: %s", str);
        SnsMethodCalculate.markEndTimeMs("onTryFetch", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$AdGetContactCallback");
    }
}
