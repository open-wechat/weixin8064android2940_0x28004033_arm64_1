package oe2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes12.dex */
public final class x0 implements dm.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f319151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y00.t0 f319152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f319153f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p4 f319154g;

    public x0(z0 z0Var, y00.t0 t0Var, FinderItem finderItem, p4 p4Var) {
        this.f319151d = z0Var;
        this.f319152e = t0Var;
        this.f319153f = finderItem;
        this.f319154g = p4Var;
    }

    @Override // dm.k
    public void y(String mediaId, dm.g gVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        boolean z16 = gVar != null && gVar.field_retCode == -21112;
        FinderItem finderItem = this.f319153f;
        y00.t0 t0Var = this.f319152e;
        z0 z0Var = this.f319151d;
        if (z16) {
            z0.a(t0Var, finderItem, z0Var, mediaId, -11);
            return;
        }
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e(z0Var.f319167a, "[onPreloadCompleted] sceneResult == null", null);
            z0.a(t0Var, finderItem, z0Var, mediaId, -21);
            return;
        }
        long[] jArr = new long[3];
        CdnLogic.queryDownloadedSize(mediaId, jArr);
        long j16 = jArr[0];
        long j17 = jArr[2];
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(mediaId);
        if (j16 <= 0 || j17 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e(z0Var.f319167a, "[onPreloadCompleted] ERROR! mediaId=" + mediaId + " recvedBytes=" + j16 + " fileLength=" + j17 + " fileFormat=" + gVar.field_videoFlag + " videoFormat=" + gVar.field_videoFormat, null);
            z0.a(t0Var, finderItem, z0Var, mediaId, -21);
            return;
        }
        dl2.w wVar = dl2.w.f214876a;
        sf2.d3 d3VarC = dl2.w.c(wVar, mediaId, false, false, false, 14, null);
        d3VarC.field_cacheSize = j16;
        d3VarC.field_totalSize = j17;
        d3VarC.field_state = j17 <= j16 ? 3 : 1;
        d3VarC.field_reqFormat = gVar.field_videoFormat;
        String strG = gVar.field_videoFlag;
        p4 p4Var = this.f319154g;
        if (strG == null) {
            strG = p4Var.g();
        }
        d3VarC.field_fileFormat = strG;
        wVar.g(d3VarC, "onPreloadCompleted");
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.f319167a, "[onPreloadCompleted] successfully! mediaId=" + mediaId + " receivedBytes=" + j16 + " (query[0]:" + jArr[0] + " x:" + gVar.field_recvedBytes + ") fileLength=" + j17 + " result=" + ((int) ((j16 * 100.0f) / j17)) + "% fileFormat=" + gVar.field_videoFlag + " videoFormat=" + gVar.field_videoFormat, null);
        ((zj3.d) t0Var).a(finderItem.getId(), 0, p4Var.j());
        z0Var.f319168b.remove(mediaId);
    }
}
