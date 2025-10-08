package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class z6 implements s64.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f425323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fn2.f f425324b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b6 f425325c;

    public z6(FinderThumbPlayerProxy finderThumbPlayerProxy, fn2.f fVar, b6 b6Var) {
        this.f425323a = finderThumbPlayerProxy;
        this.f425324b = fVar;
        this.f425325c = b6Var;
    }

    @Override // s64.y
    public void b(int i16, dm.n nVar, dm.g gVar) {
        oa downloadCallback;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f425323a;
        ha mediaSource = finderThumbPlayerProxy.getMediaSource();
        if (mediaSource != null && (downloadCallback = finderThumbPlayerProxy.getDownloadCallback()) != null) {
            downloadCallback.q(mediaSource.f424939e, nVar, gVar);
        }
        fn2.f fVar = this.f425324b;
        b6 b6Var = this.f425325c;
        if (i16 == 0) {
            if (fVar != null) {
                fn2.g gVar2 = new fn2.g(false, null, b6Var.f424834g, gVar);
                fVar.f232094a = gVar2;
                di5.l lVar = fVar.f232095b;
                if (lVar != null) {
                    lVar.invoke(gVar2);
                }
            }
            fn2.y yVarXd = ((dz0.w6) bv4.n0.c(dz0.w6.class)).xd();
            String mediaId = b6Var.f424831d;
            yVarXd.getClass();
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            if (gVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("FinderNetworkFlowReport", "downloaderComeStopState mediaId:" + mediaId + " return for result is null  size:" + yVarXd.f232203c.size() + " list:", null);
            } else {
                ah0.v.N("FinderNetworkFlowReport_Thread", new fn2.i(yVarXd, mediaId, gVar));
            }
        }
        b6Var.c(false);
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.stopCdnDownload#onStop(), real cancel download task " + FinderThumbPlayerProxy.i(finderThumbPlayerProxy) + ' ' + i16 + " observer:" + fVar, null);
    }
}
