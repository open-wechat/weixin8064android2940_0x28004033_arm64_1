package fr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f232968d;

    /* renamed from: e */
    public final /* synthetic */ b f232969e;

    /* renamed from: f */
    public final /* synthetic */ Object f232970f;

    /* renamed from: g */
    public final /* synthetic */ d f232971g;

    public c(d dVar, int i16, b bVar, Object obj) {
        this.f232971g = dVar;
        this.f232968d = i16;
        this.f232969e = bVar;
        this.f232970f = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f232968d;
        d dVar = this.f232971g;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestCallback$1");
        try {
            m2.j("SnsAd.FinderLivingRequest", "onResult:: snsId = " + dVar.f232972a + ", action type = " + dVar.f232973b + ", errorCode = " + i16, null);
            this.f232969e.a(dVar.f232972a, dVar.f232973b, i16, this.f232970f);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestCallback$1");
    }
}
