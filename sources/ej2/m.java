package ej2;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import sf2.d3;

/* loaded from: classes12.dex */
public final class m implements dm.k {

    /* renamed from: d, reason: collision with root package name */
    public final int f221765d;

    /* renamed from: e, reason: collision with root package name */
    public final long f221766e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f221767f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentLinkedQueue f221768g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b0 f221769h;

    public m(b0 b0Var, int i16, long j16, HashMap loadingMap, ConcurrentLinkedQueue preLoadCallbacks) {
        kotlin.jvm.internal.o.g(loadingMap, "loadingMap");
        kotlin.jvm.internal.o.g(preLoadCallbacks, "preLoadCallbacks");
        this.f221769h = b0Var;
        this.f221765d = i16;
        this.f221766e = j16;
        this.f221767f = loadingMap;
        this.f221768g = preLoadCallbacks;
    }

    @Override // dm.k
    public void y(String mediaId, dm.g gVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ((w6) n0.c(w6.class)).xd().i(mediaId, gVar, "worker#complete");
        boolean z16 = gVar != null && gVar.field_retCode == -21112;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f221768g;
        if (z16) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                ((wi2.r) it.next()).a(mediaId);
            }
            return;
        }
        HashMap map = this.f221767f;
        b0 b0Var = this.f221769h;
        if (gVar == null) {
            m2.e(b0Var.f221749g, "[onPreloadCompleted] sceneResult == null", null);
            dj2.m mVar = (dj2.m) b0Var.g("onPreloadCompleted", new k(this, mediaId));
            if (mVar != null) {
                Iterator it5 = concurrentLinkedQueue.iterator();
                while (it5.hasNext()) {
                    ((wi2.r) it5.next()).d(mediaId, "onPreloadCompleted sceneResult null error", mVar, map.size(), b0Var.f221746d.size());
                }
                return;
            }
            return;
        }
        long[] jArr = new long[3];
        CdnLogic.queryDownloadedSize(mediaId, jArr);
        long j16 = jArr[0];
        long j17 = jArr[2];
        dj2.m mVar2 = (dj2.m) b0Var.g("onPreloadCompleted", new l(this, mediaId));
        ((wv.l) ((xv.z) n0.c(xv.z.class))).ga(mediaId);
        dl2.w wVar = dl2.w.f214876a;
        String profile = gVar.f214935m;
        kotlin.jvm.internal.o.f(profile, "profile");
        wVar.l(mediaId, profile);
        int i16 = this.f221765d;
        long j18 = this.f221766e;
        if (j16 > 0 && j17 > 0 && mVar2 != null) {
            d3 d3VarC = dl2.w.c(wVar, mediaId, false, false, false, 14, null);
            d3VarC.field_cacheSize = j16;
            d3VarC.field_totalSize = j17;
            d3VarC.field_state = j17 <= j16 ? 3 : 2;
            int i17 = d3VarC.field_reqFormat;
            int i18 = gVar.field_videoFormat;
            if (i17 != i18) {
                d3VarC.field_reqFormat = i18;
            }
            String strK = gVar.field_videoFlag;
            if (strK == null) {
                strK = mVar2.k();
            }
            d3VarC.field_fileFormat = strK;
            wVar.g(d3VarC, "onPreloadCompleted");
            String str = b0Var.f221749g;
            StringBuilder sb6 = new StringBuilder("[onPreloadCompleted] successfully! mediaId=");
            sb6.append(mediaId);
            sb6.append(" startTick=");
            sb6.append(j18);
            sb6.append(" receivedBytes=");
            sb6.append(j16);
            sb6.append(" (query[0]:");
            sb6.append(jArr[0]);
            sb6.append(" x:");
            sb6.append(gVar.field_recvedBytes);
            sb6.append(") fileLength=");
            sb6.append(j17);
            sb6.append(" expect=");
            sb6.append(i16);
            sb6.append("% result=");
            float f16 = (j16 * 100.0f) / j17;
            sb6.append((int) f16);
            sb6.append("% fileFormat=");
            sb6.append(gVar.field_videoFlag);
            sb6.append(" videoFormat=");
            sb6.append(gVar.field_videoFormat);
            m2.j(str, sb6.toString(), null);
            Iterator it6 = concurrentLinkedQueue.iterator();
            while (it6.hasNext()) {
                ((wi2.r) it6.next()).h(mediaId, j17 == j16, fi5.d.b(f16), mVar2, j16, map.size(), b0Var.f221746d.size());
            }
            wi2.q.a(gVar, mVar2);
            ah0.v.V(new j(mediaId));
            return;
        }
        if (j16 <= 0 || j17 <= 0) {
            m2.e(b0Var.f221749g, "[onPreloadCompleted] ERROR! mediaId=" + mediaId + " startTick=" + j18 + " recvedBytes=" + j16 + " fileLength=" + j17 + " fileFormat=" + gVar.field_videoFlag + " videoFormat=" + gVar.field_videoFormat, null);
            if (mVar2 != null) {
                Iterator it7 = concurrentLinkedQueue.iterator();
                while (it7.hasNext()) {
                    ((wi2.r) it7.next()).d(mediaId, "onPreloadCompleted error", mVar2, map.size(), b0Var.f221746d.size());
                }
                return;
            }
            return;
        }
        m2.j(b0Var.f221749g, "[onPreloadCompleted] canceled! mediaId=" + mediaId + " startTick=" + j18 + " receivedBytes=" + j16 + " (query[0]:" + jArr[0] + " x:" + gVar.field_recvedBytes + ") fileLength=" + j17 + " expect=" + i16 + "% result=" + ((int) ((j16 * 100.0f) / j17)) + "% fileFormat=" + gVar.field_videoFlag + " videoFormat=" + gVar.field_videoFormat, null);
        d3 d3VarC2 = dl2.w.c(wVar, mediaId, false, false, false, 14, null);
        d3VarC2.field_cacheSize = j16;
        d3VarC2.field_totalSize = j17;
        wVar.g(d3VarC2, "onPreloadCompleted#cancel");
    }
}
