package b22;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f11264d;

    public g(k kVar) {
        this.f11264d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("Finder.FinderTopicCoverUIC", "forceCampaignVisible execute!", null);
        this.f11264d.M3(true);
    }
}
