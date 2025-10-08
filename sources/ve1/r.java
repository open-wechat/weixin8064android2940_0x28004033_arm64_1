package ve1;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.plugin.appbrand.v8_snapshot.j3;

/* loaded from: classes8.dex */
public final class r implements fk.o {

    /* renamed from: a */
    public final /* synthetic */ WxaPkgV8SnapshotInfo f381276a;

    /* renamed from: b */
    public final /* synthetic */ s f381277b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.m f381278c;

    public r(WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo, s sVar, com.tencent.mm.plugin.appbrand.jsapi.m mVar) {
        this.f381276a = wxaPkgV8SnapshotInfo;
        this.f381277b = sVar;
        this.f381278c = mVar;
    }

    @Override // fk.o
    public void a() {
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.f381276a;
        if (wxaPkgV8SnapshotInfo != null) {
            s.n(this.f381277b, this.f381278c, new q(wxaPkgV8SnapshotInfo));
        }
        j3.f85495a.p(null, wxaPkgV8SnapshotInfo);
    }

    @Override // fk.o
    public void b(long j16, long j17) {
        com.tencent.mm.plugin.appbrand.jsapi.m mVar = this.f381278c;
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.f381276a;
        if (wxaPkgV8SnapshotInfo != null) {
            s.n(this.f381277b, mVar, new p(wxaPkgV8SnapshotInfo));
        }
        j3.f85495a.o(null, this.f381276a, j16, j17, false, mVar instanceof x ? (x) mVar : null);
    }
}
