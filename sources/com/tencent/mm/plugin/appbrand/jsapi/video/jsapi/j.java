package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import bv4.n0;
import c71.r1;
import c71.y1;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dm.n;
import gd1.a0;
import gd1.b0;
import gd1.c0;
import gd1.e0;
import gd1.j0;
import gd1.t;
import gd1.y;
import gd1.z;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "preDownloadVideoResource";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        x1 x1VarM;
        if (jSONObject == null) {
            if (lVar != null) {
                lVar.a(i16, o("fail:miss params"));
            }
            m2.s("MicroMsg.JsApiPreDownloadVideoResource", "data is null", null);
            return;
        }
        String url = jSONObject.optString("videoUrl");
        int iOptInt = jSONObject.optInt("downloadRatio", 100);
        m2.j("MicroMsg.JsApiPreDownloadVideoResource", "preDownloadVideoResource videoUrl:%s downloadRatio:%d", url, Integer.valueOf(iOptInt));
        if (x8.K0(url)) {
            m2.s("MicroMsg.JsApiPreDownloadVideoResource", "videoUrl is null", null);
            if (lVar != null) {
                lVar.a(i16, o("fail:videoUrl is empty"));
                return;
            }
            return;
        }
        if (iOptInt <= 0) {
            if (lVar != null) {
                lVar.a(i16, o("fail:downloadRatio is invalid"));
                return;
            }
            return;
        }
        if (((r1) n0.c(r1.class)) == null) {
            if (lVar != null) {
                lVar.a(i16, o("fail:service not found"));
                return;
            }
            return;
        }
        i iVar = new i(new WeakReference(lVar), i16, this);
        o.g(url, "url");
        e0 e0Var = e0.f237541d;
        y1 y1Var = new y1(iVar);
        t tVar = y.f237591a.b(url).f237587a;
        String downloadId = tVar.f237584b;
        a0 a0Var = a0.f237517d;
        o.g(downloadId, "downloadId");
        ReentrantLock reentrantLock = a0.f237518e;
        reentrantLock.lock();
        try {
            int iStartHttpVideoStreamingDownload = -21006;
            long j16 = 0;
            if ((((z) a0.f237519f.get(downloadId)) != null ? j0.f237566e : j0.f237565d) == j0.f237566e) {
                m2.s("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "media is downloading", null);
                b0[] b0VarArr = b0.f237532d;
                y1Var.invoke(-21006, 0L, -1L);
                return;
            }
            boolean z16 = tVar.f237586d;
            String str = tVar.f237585c;
            if (z16) {
                m2.s("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "media is cached finished", null);
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                    j16 = x1VarM.f199919c;
                }
                b0[] b0VarArr2 = b0.f237532d;
                y1Var.invoke(1, Long.valueOf(j16), Long.valueOf(j16));
                return;
            }
            gd1.b bVar = gd1.b.f237528d;
            n nVar = new n();
            nVar.D1 = url;
            nVar.field_mediaId = downloadId;
            nVar.field_fullpath = str;
            nVar.T1 = e0Var;
            nVar.f214947d = "task_AppbrandCdnService_2";
            nVar.W = 4;
            nVar.field_preloadRatio = iOptInt;
            m2.j("MicroMsg.AppBrandCdnService", "addPreDownloadTask, mediaId: " + nVar.field_mediaId, null);
            ConcurrentHashMap concurrentHashMap = gd1.b.f237530f;
            if (concurrentHashMap.putIfAbsent(nVar.field_mediaId, nVar) != null) {
                m2.s("MicroMsg.AppBrandCdnService", "preDownload task has already add", null);
            } else {
                CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
                c2CDownloadRequest.fileKey = nVar.field_mediaId;
                c2CDownloadRequest.url = nVar.D1;
                c2CDownloadRequest.setSavePath(nVar.field_fullpath);
                c2CDownloadRequest.fileType = CdnLogic.kMediaTypeAdVideo;
                c2CDownloadRequest.concurrentCount = 10;
                c2CDownloadRequest.preloadRatio = nVar.field_preloadRatio;
                c2CDownloadRequest.customHeader = gd1.b.f237529e;
                iStartHttpVideoStreamingDownload = CdnLogic.startHttpVideoStreamingDownload(c2CDownloadRequest, bVar, bVar, 2);
                m2.j("MicroMsg.AppBrandCdnService", "startHttpVideoStreamingDownload preDownload result: " + iStartHttpVideoStreamingDownload, null);
                if (iStartHttpVideoStreamingDownload != 0) {
                    concurrentHashMap.remove(nVar.field_mediaId);
                }
            }
            m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "preDownload, addPreDownloadTask result:" + iStartHttpVideoStreamingDownload, null);
            if (iStartHttpVideoStreamingDownload != 0) {
                y1Var.invoke(Integer.valueOf(iStartHttpVideoStreamingDownload), 0L, -1L);
                return;
            }
            ReentrantLock reentrantLock2 = e0.f237542e;
            reentrantLock2.lock();
            try {
                e0.f237543f.put(downloadId, new c0(url, downloadId, 0L, 0L, 12, null));
                reentrantLock2.unlock();
                ReentrantLock reentrantLock3 = e0.f237544g;
                reentrantLock3.lock();
                try {
                    HashMap map = e0.f237545h;
                    Object hashSet = map.get(downloadId);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(downloadId, hashSet);
                    }
                    ((HashSet) hashSet).add(y1Var);
                } finally {
                    reentrantLock3.unlock();
                }
            } catch (Throwable th6) {
                reentrantLock2.unlock();
                throw th6;
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
