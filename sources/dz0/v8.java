package dz0;

import com.tencent.mars.cdn.CdnLogic;
import pp2.db;

/* loaded from: classes9.dex */
public final class v8 implements xm2.oa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ db f217453d;

    public v8(db dbVar) {
        this.f217453d = dbVar;
    }

    @Override // xm2.oa
    public void B(int i16, int i17, oe2.s4 video) {
        kotlin.jvm.internal.o.g(video, "video");
    }

    @Override // xm2.oa
    public void D(int i16, oe2.s4 video, dm.g gVar) {
        CdnLogic.C2CDownloadResult c2CDownloadResult;
        CdnLogic.VideoInfo videoInfo;
        kotlin.jvm.internal.o.g(video, "video");
        zj3.j jVar = (zj3.j) this.f217453d;
        jVar.getClass();
        String str = (gVar == null || (c2CDownloadResult = gVar.f214938p) == null || (videoInfo = c2CDownloadResult.snsVideoInfo) == null) ? null : videoInfo.videoPath;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j(jVar.f445299a.f445311b, "[onFinishDownload] ret:" + i16 + " videoUrl:" + str, null);
        zj3.f.f445285a.b(jVar.f445300b, str, jVar.f445301c);
    }

    @Override // xm2.oa
    public void m(oe2.s4 video) {
        kotlin.jvm.internal.o.g(video, "video");
    }

    @Override // xm2.oa
    public void o(String mediaId, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // xm2.oa
    public void q(oe2.s4 video, dm.n nVar, dm.g gVar) {
        kotlin.jvm.internal.o.g(video, "video");
    }

    @Override // xm2.oa
    public void z(int i16, int i17, oe2.s4 video, boolean z16) {
        kotlin.jvm.internal.o.g(video, "video");
    }
}
