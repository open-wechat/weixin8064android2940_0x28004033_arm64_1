package ki0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f289635d;

    public l(q qVar) {
        this.f289635d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f289635d;
        if (qVar.f289657i) {
            qVar.f289657i = false;
            m2.j("FinderLivePublishMediaStream", "Call realPublishMediaStream", null);
            if (qVar.f289654f != null) {
                m2.j("FinderLivePublishMediaStream", "Has nextDataWrap", null);
                qVar.f289653e = qVar.f289654f;
                qVar.f289654f = null;
            }
            qVar.e();
        } else {
            m2.e("FinderLivePublishMediaStream", "shouldPublishMediaStreamAfterDelay is false", null);
        }
        qVar.f289660l = null;
    }
}
