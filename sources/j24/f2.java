package j24;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import wq4.x16;

/* loaded from: classes4.dex */
public final class f2 implements aw0.g0 {

    /* renamed from: d */
    public e24.o f276305d;

    /* renamed from: e */
    public aw0.f0 f276306e;

    /* renamed from: f */
    public z14.h f276307f;

    /* renamed from: g */
    public int f276308g;

    /* renamed from: h */
    public boolean f276309h;

    /* renamed from: i */
    public final /* synthetic */ j2 f276310i;

    public f2(j2 j2Var) {
        this.f276310i = j2Var;
    }

    @Override // aw0.g0
    public void a(String mediaId, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ah0.v.V(new e2(this, mediaId, i16, i17));
    }

    @Override // aw0.g0
    public void b(aw0.f0 f0Var) {
        this.f276306e = f0Var;
    }

    @Override // aw0.g0
    public void c(String str, String str2, String str3) throws Throwable {
        String strB;
        Object next;
        int i16;
        p1 p1Var;
        int i17;
        x16 x16Var;
        m2.j("MicroMsg.VideoPlayProxy", "startHttpStream " + str + ' ' + str2 + ' ' + str3 + " this:" + this, null);
        z14.h hVar = this.f276307f;
        if (hVar != null) {
            v14.k0 k0Var = v14.k0.f377867a;
            e24.o oVarB = k0Var.b(hVar);
            this.f276305d = oVarB;
            if (!w6.k(oVarB.field_filePath)) {
                String field_filePath = oVarB.field_filePath;
                kotlin.jvm.internal.o.f(field_filePath, "field_filePath");
                if (!(field_filePath.length() == 0)) {
                    String strS = w6.s(field_filePath);
                    w6.v(strS);
                    w6.u(strS);
                }
                m2.j("MicroMsg.VideoPlayProxy", "startHttpStream error downloadFinish " + oVarB.y0() + " ret:" + w6.k(oVarB.field_filePath) + " path:" + oVarB.field_filePath, null);
                oVarB.field_cacheSize = 0;
                oVarB.field_totalSize = 0;
                v14.w.f377876t.k().O0(oVarB);
            }
            z14.h hVar2 = this.f276310i.f276336f;
            if (hVar2 != null) {
                if (d24.c.f207619d > 0) {
                    m2.j("MicroMsg.StoryBrowseIDKeyStat", "startHttp", null);
                    d24.c.f207625j = true;
                }
                d24.b bVar = d24.b.f207609a;
                long j16 = hVar2.f441076b;
                if (bVar.a()) {
                    Long lValueOf = Long.valueOf(j16);
                    Map map = d24.b.f207611c;
                    if (map.containsKey(lValueOf)) {
                        s.e.a(map.get(Long.valueOf(j16)));
                    }
                }
            }
            z14.h hVar3 = this.f276307f;
            if (x8.K0((hVar3 == null || (x16Var = hVar3.f441080f) == null) ? null : x16Var.f413919f)) {
                return;
            }
            j2 j2Var = this.f276310i;
            j2Var.f276341k++;
            StoryVideoView storyVideoView = j2Var.f276331a;
            if (storyVideoView != null) {
                storyVideoView.setNeedShowLoading(true);
            }
            d2 d2Var = new d2(this.f276310i);
            d2Var.f276281e = this.f276306e;
            e24.o oVar = this.f276305d;
            z14.h hVar4 = this.f276307f;
            d2Var.f276282f = oVar;
            d2Var.f276283g = hVar4;
            dm.n nVar = new dm.n();
            nVar.f214947d = "task_StoryVideoViewMgr";
            nVar.field_mediaId = str;
            nVar.D1 = str3;
            nVar.f214980y1 = 1;
            nVar.W = 6;
            nVar.Z = 4;
            nVar.field_fullpath = str2;
            nVar.T1 = d2Var;
            nVar.field_fileType = CdnLogic.kMediaTypeAppVideo;
            nVar.field_requestVideoFormat = ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).da(1, str2);
            u1 u1Var = u1.f276415a;
            z14.h hVar5 = this.f276307f;
            kotlin.jvm.internal.o.d(hVar5);
            int i18 = hVar5.f441077c;
            String str4 = hVar5.f441080f.f413919f;
            if (str4 == null) {
                strB = "story_local_video_" + i18;
            } else {
                strB = hu0.x1.b("storyvideo", i18, "story", str4);
            }
            if (x8.K0(strB)) {
                strB = null;
            }
            u1.f276426l = strB;
            u1.f276427m = Long.valueOf(hVar5.f441076b);
            m2.j("MicroMsg.StoryVideoPreloadMgr", "markCurrentPlay:" + u1.f276426l + " then remove it from preload", null);
            Iterator it = u1.f276423i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(strB, ((q1) next).f276405c)) {
                        break;
                    }
                }
            }
            q1 q1Var = (q1) next;
            if (q1Var != null) {
                u1.f276423i.remove(q1Var);
                u1.f276415a.d(q1Var.f276403a);
            }
            z14.h hVar6 = this.f276310i.f276336f;
            if (hVar6 != null) {
                d24.b bVar2 = d24.b.f207609a;
                long j17 = hVar6.f441076b;
                e24.o oVar2 = this.f276305d;
                if (oVar2 != null) {
                    int i19 = oVar2.field_cacheSize;
                }
                Long lValueOf2 = Long.valueOf(j17);
                Map map2 = d24.b.f207611c;
                if (map2.containsKey(lValueOf2)) {
                    s.e.a(map2.get(Long.valueOf(j17)));
                }
            }
            ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            aw0.m2.ga().e(nVar);
            z14.h hVar7 = this.f276307f;
            if (hVar7 == null || str == null) {
                return;
            }
            u1 u1Var2 = u1.f276415a;
            String strA = k0Var.a(hVar7.f441077c, hVar7.f441080f.f413919f);
            m2.j("MicroMsg.StoryVideoPreloadMgr", "checkPreloadOnVideoPlay:" + strA, null);
            e24.o oVarB2 = k0Var.b(hVar7);
            int i26 = oVarB2.field_cacheSize;
            if (i26 <= 0 || (i17 = oVarB2.field_totalSize) <= 0) {
                i16 = 0;
                m2.j("MicroMsg.StoryVideoPreloadMgr", strA + " not hit cache or moov not ready", null);
                p1Var = new p1(false, 0L, 0L, false);
            } else {
                m2.j("MicroMsg.StoryVideoPreloadMgr", "hit cache, mediaId:" + strA + ", cachePercent:" + (i26 / i17) + ", filePath:" + oVarB2.field_filePath, null);
                String str5 = oVarB2.field_filePath;
                CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
                long[] jArr = new long[2];
                c2CDownloadRequest.fileKey = strA;
                c2CDownloadRequest.fileType = 6;
                c2CDownloadRequest.url = hVar7.f441080f.f413919f;
                c2CDownloadRequest.setSavePath(str5);
                c2CDownloadRequest.requestVideoFormat = ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).da(1, str5);
                boolean zQueryVideoMoovInfo = CdnLogic.queryVideoMoovInfo(c2CDownloadRequest, jArr);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strA);
                sb6.append(" queryMoovReady: ");
                sb6.append(zQueryVideoMoovInfo);
                sb6.append(", offset:");
                sb6.append(jArr[0]);
                sb6.append(", length:");
                sb6.append(jArr[1]);
                sb6.append(", preloadFinish:");
                Set set = u1.f276422h;
                sb6.append(ph5.n0.M(set, strA));
                m2.j("MicroMsg.StoryVideoPreloadMgr", sb6.toString(), null);
                i16 = 0;
                p1Var = new p1(true, jArr[0], jArr[1], ph5.n0.M(set, strA));
            }
            p1 p1Var2 = p1Var;
            if (!p1Var2.f276388a || d2Var.f276280d) {
                return;
            }
            StringBuilder sb7 = new StringBuilder("checkPreloadOnVideoPlay ");
            sb7.append(str);
            sb7.append(", moovReady, offset:");
            sb7.append(p1Var2.f276389b);
            sb7.append(", length:");
            sb7.append(p1Var2.f276390c);
            sb7.append(", cacheSize:");
            e24.o oVar3 = this.f276305d;
            sb7.append(oVar3 != null ? Integer.valueOf(oVar3.field_cacheSize) : null);
            sb7.append(", totalSize:");
            e24.o oVar4 = this.f276305d;
            sb7.append(oVar4 != null ? Integer.valueOf(oVar4.field_totalSize) : null);
            sb7.append(", preloadFinish:");
            sb7.append(p1Var2.f276391d);
            m2.j("MicroMsg.VideoPlayProxy", sb7.toString(), null);
            long j18 = p1Var2.f276389b;
            if (j18 > 0) {
                long j19 = p1Var2.f276390c;
                if (j19 > 0) {
                    d2Var.onMoovReady(str, j18, j19, new CdnLogic.VideoInfo());
                    e24.o oVar5 = this.f276305d;
                    this.f276308g = oVar5 != null ? oVar5.field_cacheSize : i16;
                    this.f276309h = p1Var2.f276391d;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x017a  */
    @Override // aw0.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j24.f2.d(java.lang.String):void");
    }

    @Override // aw0.g0
    public boolean g(String mediaId, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        z14.h hVar = this.f276307f;
        if (hVar != null) {
            e24.o oVarB = v14.k0.f377867a.b(hVar);
            this.f276305d = oVarB;
            if (oVarB.y0()) {
                StringBuilder sb6 = new StringBuilder("isVideoDataAvailable ");
                sb6.append(mediaId);
                sb6.append(", ");
                sb6.append(i16);
                sb6.append(", ");
                sb6.append(i17);
                sb6.append(", download finish cacheSize:");
                e24.o oVar = this.f276305d;
                sb6.append(oVar != null ? Integer.valueOf(oVar.field_cacheSize) : null);
                sb6.append(" this:");
                sb6.append(this);
                m2.j("MicroMsg.VideoPlayProxy", sb6.toString(), null);
                return true;
            }
        }
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        boolean zM = aw0.m2.ga().m(mediaId, i16, i17);
        StringBuilder sb7 = new StringBuilder("isVideoDataAvailable ");
        sb7.append(mediaId);
        sb7.append(", ");
        sb7.append(i16);
        sb7.append(", ");
        sb7.append(i17);
        sb7.append(", available:");
        sb7.append(zM);
        sb7.append(" cacheSize:");
        e24.o oVar2 = this.f276305d;
        sb7.append(oVar2 != null ? Integer.valueOf(oVar2.field_cacheSize) : null);
        sb7.append(" this:");
        sb7.append(this);
        m2.j("MicroMsg.VideoPlayProxy", sb7.toString(), null);
        return zM;
    }
}
