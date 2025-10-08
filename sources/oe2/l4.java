package oe2;

import com.tencent.mars.cdn.CdnLogic;
import java.util.concurrent.atomic.AtomicBoolean;
import xm2.oa;

/* loaded from: classes14.dex */
public final class l4 implements aw0.g0 {

    /* renamed from: d, reason: collision with root package name */
    public final p4 f318996d;

    /* renamed from: e, reason: collision with root package name */
    public final oa f318997e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f318998f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f318999g;

    /* renamed from: h, reason: collision with root package name */
    public sf2.d3 f319000h;

    /* renamed from: i, reason: collision with root package name */
    public aw0.f0 f319001i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ n4 f319002m;

    public l4(n4 n4Var, p4 video, oa oaVar) {
        kotlin.jvm.internal.o.g(video, "video");
        this.f319002m = n4Var;
        this.f318996d = video;
        this.f318997e = oaVar;
        this.f318998f = new AtomicBoolean(false);
        this.f318999g = new Object();
    }

    @Override // aw0.g0
    public void a(String mediaId, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        synchronized (this.f318999g) {
            StringBuilder sb6 = new StringBuilder("[requestVideoData] mediaId=");
            sb6.append(mediaId);
            sb6.append(" offset=");
            sb6.append(i16);
            sb6.append(" length=");
            sb6.append(i17);
            sb6.append(" cacheSize=");
            sf2.d3 d3Var = this.f319000h;
            sb6.append(d3Var != null ? Long.valueOf(d3Var.field_cacheSize) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", sb6.toString(), null);
            ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            aw0.m2.ga().n(mediaId, i16, i17, 0);
        }
    }

    @Override // aw0.g0
    public void b(aw0.f0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f319001i = callback;
    }

    @Override // aw0.g0
    public void c(String mediaId, String filePath, String url) throws Throwable {
        Object obj;
        dl2.w wVar;
        sf2.d3 d3VarC;
        String str;
        int i16;
        String field_fileFormat;
        p4 p4Var;
        dj2.g gVar;
        dj2.g gVar2;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(url, "url");
        Object obj2 = this.f318999g;
        n4 n4Var = this.f319002m;
        synchronized (obj2) {
            try {
                this.f318998f.set(false);
                wVar = dl2.w.f214876a;
                d3VarC = dl2.w.c(wVar, mediaId, false, false, false, 14, null);
                p4 p4Var2 = this.f318996d;
                d3VarC.field_reqFormat = p4Var2.f319082h;
                String strG = d3VarC.field_fileFormat;
                if (strG == null) {
                    strG = p4Var2.g();
                }
                d3VarC.field_fileFormat = strG;
                String string = this.f318996d.f319079e.getString(9);
                if (string == null) {
                    string = "";
                }
                str = string;
                i16 = this.f318996d.f319082h;
                field_fileFormat = d3VarC.field_fileFormat;
                kotlin.jvm.internal.o.f(field_fileFormat, "field_fileFormat");
                p4Var = this.f318996d;
                obj = obj2;
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
            try {
                dl2.w.h(wVar, -1L, mediaId, str, url, i16, field_fileFormat, p4Var.f319083i, d3VarC.field_cacheSize, d3VarC.field_totalSize, 1, p4Var.f319079e.getInteger(3), this.f318996d.i(), this.f318996d.h(), false, false, 24576, null);
                String string2 = this.f318996d.f319079e.getString(54);
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = this.f318996d.f319079e.getString(55);
                if (string3 == null) {
                    string3 = "";
                }
                zi2.f fVar = new zi2.f(string2, string3, this.f318996d.f319084m);
                zi2.d dVar = zi2.d.f445007a;
                sf2.d3 d3Var = this.f319000h;
                String str2 = d3Var != null ? d3Var.field_originMediaId : null;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2;
                int i17 = d3VarC.field_reqFormat;
                String field_fileFormat2 = d3VarC.field_fileFormat;
                kotlin.jvm.internal.o.f(field_fileFormat2, "field_fileFormat");
                String strI = this.f318996d.i();
                String strH = this.f318996d.h();
                boolean z16 = this.f318996d.f319079e.getInteger(39) == 1;
                g4 g4Var = new g4(n4Var, this.f318997e, this.f319001i, this.f318996d, this.f318998f, this.f318999g);
                int i18 = n4Var.f319022b;
                com.tencent.mm.protobuf.g byteString = this.f318996d.f319079e.getByteString(66);
                dm.n nVarA = dVar.a(0, 0L, str3, mediaId, url, filePath, i17, field_fileFormat2, strI, strH, z16, g4Var, i18, "Finder.VideoDownloader", fVar, byteString != null ? byteString.f181696a : null);
                this.f319000h = d3VarC;
                dj2.h hVar = n4Var.f319021a;
                if (hVar != null && (gVar2 = hVar.f211922d) != null) {
                    ((fj2.f) gVar2).d0(mediaId, true);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "[startHttpStream] fallback cancel mediaId=" + mediaId + " isPreLoadCompleted=" + d3VarC.L0() + " isAllCompleted=" + d3VarC.J0() + " file=" + filePath + ", " + url + " isMoovReady=" + d3VarC.field_moovReady, null);
                if (!d3VarC.J0()) {
                    ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
                    aw0.m2.ga().e(nVarA);
                    n4Var.a(new i4(this));
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "[finish] mediaId=" + mediaId + " cacheSize=" + d3VarC.field_cacheSize + " totalSize=" + d3VarC.field_totalSize + '}', null);
                dm.m mVar = nVarA.T1;
                long j16 = d3VarC.field_cacheSize;
                long j17 = d3VarC.field_totalSize;
                CdnLogic.VideoInfo videoInfo = new CdnLogic.VideoInfo();
                videoInfo.svrFlag = d3VarC.field_fileFormat;
                mVar.onMoovReady(mediaId, j16, j17, videoInfo);
                nVarA.T1.f(mediaId, d3VarC.field_cacheSize, d3VarC.field_totalSize);
                nVarA.T1.e(mediaId, 0, null);
                dj2.h hVar2 = n4Var.f319021a;
                if (hVar2 != null && (gVar = hVar2.f211922d) != null) {
                    ((fj2.f) gVar).d0(mediaId, false);
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    @Override // aw0.g0
    public void d(String str) {
        dj2.g gVar;
        Object obj = this.f318999g;
        n4 n4Var = this.f319002m;
        synchronized (obj) {
            this.f318998f.compareAndSet(false, true);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "[stop] mediaId=" + str, null);
            if (str != null) {
                ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
                aw0.m2.ga().h(str, null, new k4(n4Var, this));
                dj2.h hVar = n4Var.f319021a;
                if (hVar != null && (gVar = hVar.f211922d) != null) {
                    gVar.d0(str, false);
                }
            }
        }
    }

    @Override // aw0.g0
    public boolean g(String mediaId, int i16, int i17) {
        boolean zM;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        synchronized (this.f318999g) {
            StringBuilder sb6 = new StringBuilder("[isVideoDataAvailable] mediaId=");
            sb6.append(mediaId);
            sb6.append(" offset=");
            sb6.append(i16);
            sb6.append(" length=");
            sb6.append(i17);
            sb6.append(" cacheSize=");
            sf2.d3 d3Var = this.f319000h;
            sb6.append(d3Var != null ? Long.valueOf(d3Var.field_cacheSize) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", sb6.toString(), null);
            oa oaVar = this.f318997e;
            if (oaVar != null) {
                oaVar.o(mediaId, i16, i17);
            }
            ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            zM = aw0.m2.ga().m(mediaId, i16, i17);
        }
        return zM;
    }
}
