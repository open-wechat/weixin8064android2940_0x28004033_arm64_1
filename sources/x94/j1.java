package x94;

import aw0.m2;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.na6;

/* loaded from: classes14.dex */
public class j1 implements aw0.g0 {

    /* renamed from: d, reason: collision with root package name */
    public na6 f421698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f421699e;

    public j1(l1 l1Var, d1 d1Var) {
        this.f421699e = l1Var;
    }

    @Override // aw0.g0
    public void a(String str, int i16, int i17) {
        na6 na6Var = this.f421698d;
        if (na6Var == null || i16 + i17 > na6Var.f405544e) {
            ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            m2.ga().n(str, i16, i17, 0);
        }
    }

    @Override // aw0.g0
    public void b(aw0.f0 f0Var) {
    }

    @Override // aw0.g0
    public void c(String str, String str2, String str3) {
        na6 na6Var;
        boolean zQueryVideoMoovInfo;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "startHttpStream %s %s", str, str2);
        l1 l1Var = this.f421699e;
        b bVar = l1Var.f421720j;
        if (bVar == null) {
            return;
        }
        r0 r0VarQ4 = bVar.Q4();
        j94.d dVar = r0VarQ4.f421739a.q4().f421618f;
        if (dVar != null) {
            Map map = r0VarQ4.f421741c;
            if (map.containsKey(str)) {
                na6Var = (na6) map.get(str);
                long j16 = na6Var.f405545f;
                if (j16 >= 5) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "hit preload cache %s percent %d offset %s", str, Long.valueOf(j16), x8.g0(na6Var.f405544e));
                    dVar.f278708i = 1L;
                    dVar.f278709j = na6Var.f405545f;
                    dVar.f278710k = na6Var.f405544e;
                    oh4.a.a(25);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "hit preload cache %s but preload percent too small %d offset %s", str, Long.valueOf(j16), x8.g0(na6Var.f405544e));
                    dVar.f278708i = 3L;
                }
            } else {
                na6 na6Var2 = new na6();
                na6Var2.f405543d = str;
                map.put(str, na6Var2);
            }
            r0VarQ4.b();
            na6Var = null;
        } else {
            r0VarQ4.b();
            na6Var = null;
        }
        this.f421698d = na6Var;
        i1 i1Var = new i1(l1Var, null);
        if (na6Var == null) {
            ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            m2.ga().d(l1.a(l1Var, str, str3, str2, i1Var), false);
            return;
        }
        long[] jArr = new long[2];
        boolean z16 = true;
        if (na6Var.f405545f < 100) {
            ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            m2.ga().d(l1.a(l1Var, str, str3, str2, i1Var), false);
            CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
            c2CDownloadRequest.fileKey = str;
            c2CDownloadRequest.fileType = 90;
            c2CDownloadRequest.url = str3;
            c2CDownloadRequest.setSavePath(str2);
            zQueryVideoMoovInfo = CdnLogic.queryVideoMoovInfo(c2CDownloadRequest, jArr);
        } else {
            jArr[0] = new ez0.b().a(str2);
            zQueryVideoMoovInfo = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "moov check mediaId %s ret %b", str, Boolean.valueOf(zQueryVideoMoovInfo));
        if (zQueryVideoMoovInfo && !i1Var.f421694d) {
            i1Var.onMoovReady(str, (int) jArr[0], (int) jArr[1], new CdnLogic.VideoInfo());
        }
        na6 na6Var3 = this.f421698d;
        long j17 = na6Var3.f405545f;
        long j18 = na6Var3.f405544e;
        if (j17 < 50 && j18 <= 5242880) {
            z16 = false;
        }
        if (z16) {
            i1Var.a();
        }
        j94.d dVar2 = l1Var.f421720j.q4().f421618f;
        if (dVar2 != null) {
            dVar2.f278722w = this.f421698d.f405546g;
        }
        if (this.f421698d.f405545f == 100) {
            i1Var.f(str, (int) r1.f405544e, (int) r1.f405546g);
            i1Var.e(str, 0, null);
        }
    }

    @Override // aw0.g0
    public void d(String str) {
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        m2.ga().f(str, null);
    }

    @Override // aw0.g0
    public boolean g(String str, int i16, int i17) {
        b bVar;
        j94.d dVar;
        na6 na6Var = this.f421698d;
        boolean z16 = na6Var != null && ((long) (i16 + i17)) <= na6Var.f405544e;
        if (i16 == 0 && z16 && (bVar = this.f421699e.f421720j) != null && (dVar = bVar.q4().f421618f) != null && dVar.f278716q == 0) {
            dVar.f278716q = System.currentTimeMillis() - dVar.f278700a;
            dVar.f278717r = i16;
            dVar.f278718s = i16 + i17;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "firstDataAvailable %d %d %d", Long.valueOf(dVar.f278713n), Integer.valueOf(i16), Integer.valueOf(i17));
        }
        if (z16) {
            return z16;
        }
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        return m2.ga().m(str, i16, i17);
    }
}
