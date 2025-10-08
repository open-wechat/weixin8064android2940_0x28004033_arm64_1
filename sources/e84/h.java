package e84;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingTPDownloadUseSimpleDns;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.qqmusicplayerprocess.audio.playermanager.EKeyDecryptor;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoaderListener;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest;
import com.tencent.thumbplayer.api.resourceloader.TPAssetResourceLoadingContentInformationRequest;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import d84.s;
import di5.l;
import dm.n;
import eo.d0;
import iw1.e0;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.o;
import rd5.t0;
import rj.k;
import wk5.n0;

/* loaded from: classes14.dex */
public final class h implements ITPAssetResourceLoaderListener {

    /* renamed from: u, reason: collision with root package name */
    public static final c f219773u = new c(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f219774a;

    /* renamed from: b, reason: collision with root package name */
    public final String f219775b;

    /* renamed from: c, reason: collision with root package name */
    public final String f219776c;

    /* renamed from: d, reason: collision with root package name */
    public final l f219777d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f219778e;

    /* renamed from: f, reason: collision with root package name */
    public EKeyDecryptor f219779f;

    /* renamed from: g, reason: collision with root package name */
    public long f219780g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f219781h;

    /* renamed from: i, reason: collision with root package name */
    public long f219782i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f219783j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f219784k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f219785l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f219786m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f219787n;

    /* renamed from: o, reason: collision with root package name */
    public final ConcurrentLinkedDeque f219788o;

    /* renamed from: p, reason: collision with root package name */
    public final rd5.f f219789p;

    /* renamed from: q, reason: collision with root package name */
    public l f219790q;

    /* renamed from: r, reason: collision with root package name */
    public final n f219791r;

    /* renamed from: s, reason: collision with root package name */
    public final f f219792s;

    /* renamed from: t, reason: collision with root package name */
    public final d f219793t;

    public h(String dataUrl, String fileCacheId, String str, String str2, l onError) {
        o.g(dataUrl, "dataUrl");
        o.g(fileCacheId, "fileCacheId");
        o.g(onError, "onError");
        this.f219774a = dataUrl;
        this.f219775b = fileCacheId;
        this.f219776c = str2;
        this.f219777d = onError;
        this.f219778e = new Object();
        d();
        this.f219782i = -1L;
        this.f219788o = new ConcurrentLinkedDeque();
        this.f219789p = ((t0) t0.f344539d).n("TingTPResourceLoader:" + fileCacheId, 2, 2, new LinkedBlockingQueue());
        n nVar = new n();
        nVar.D1 = dataUrl;
        nVar.field_mediaId = fileCacheId;
        nVar.field_fullpath = s.f209078d.j0(fileCacheId);
        boolean z16 = true;
        nVar.f214980y1 = 1;
        nVar.f214947d = "task_TingAudioDownloader";
        nVar.W = 10;
        nVar.Z = 4;
        nVar.f214958p0 = true;
        if (str != null && !n0.K(str)) {
            z16 = false;
        }
        if (!z16) {
            nVar.E1 = str;
        }
        this.f219791r = nVar;
        this.f219792s = new f(this);
        this.f219793t = new d(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(e84.h r19, com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e84.h.a(e84.h, com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest):boolean");
    }

    public static int f(h hVar, long j16, long j17, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        m2.j("MicroMsg.TingTPResourceLoader", "requestVideoData, mediaId:" + hVar.f219775b + ", offset: " + j16 + ", length: " + j17 + ", durationMs: " + i16, null);
        return CdnLogic.requestVideoData(hVar.f219775b, j16, j17, 10000);
    }

    public final void b() {
        if (this.f219786m) {
            synchronized (this.f219778e) {
                if (!this.f219783j) {
                    if (this.f219784k) {
                        if (this.f219787n) {
                            if (this.f219782i > 0) {
                                this.f219787n = false;
                                long jC = c(0L);
                                m2.j("MicroMsg.TingTPResourceLoader", "checkBufferTask fileCacheId " + this.f219775b + " requestAllData currentOffset " + jC, null);
                                f(this, jC, this.f219782i, 0, 4, null);
                                return;
                            }
                            return;
                        }
                        synchronized (this.f219778e) {
                            if (this.f219788o.isEmpty()) {
                                return;
                            }
                            ITPAssetResourceLoadingRequest iTPAssetResourceLoadingRequest = (ITPAssetResourceLoadingRequest) this.f219788o.getLast();
                            long currentOffset = iTPAssetResourceLoadingRequest.getLoadingDataRequest().getCurrentOffset();
                            long requestedOffset = (iTPAssetResourceLoadingRequest.getLoadingDataRequest().getRequestedOffset() + iTPAssetResourceLoadingRequest.getLoadingDataRequest().getRequestedLength()) - currentOffset;
                            long j16 = this.f219782i;
                            if (requestedOffset > j16) {
                                requestedOffset = j16;
                            }
                            if (requestedOffset <= 0) {
                                return;
                            }
                            m2.j("MicroMsg.TingTPResourceLoader", "checkBufferTask currentOffset:" + currentOffset + ", leftLength:" + requestedOffset, null);
                            f(this, currentOffset, requestedOffset, 0, 4, null);
                        }
                    }
                }
            }
        }
    }

    public final int c(long j16) {
        if (this.f219783j) {
            return ((int) this.f219782i) - ((int) j16);
        }
        long[] jArr = new long[2];
        int iQueryContinuousSize = CdnLogic.queryContinuousSize(this.f219775b, j16, jArr);
        long j17 = jArr[0];
        if (iQueryContinuousSize != 0 || j17 == -1) {
            return 0;
        }
        return (int) j17;
    }

    public final void d() {
        if (this.f219779f != null) {
            return;
        }
        boolean z16 = true;
        String str = this.f219776c;
        if (str != null && (n0.K(str) ^ true)) {
            if (!EKeyDecryptor.f201871c) {
                try {
                    d0.n("ekeydecryptor");
                } catch (Exception e16) {
                    m2.e("MicroMsg.TingTPResourceLoader", "loadLibrary failed e " + e16.getMessage(), null);
                    this.f219777d.invoke("Decrypt init error: " + e16.getMessage());
                    z16 = false;
                }
                EKeyDecryptor.f201871c = z16;
            }
            if (EKeyDecryptor.f201871c) {
                this.f219779f = new EKeyDecryptor(str);
            } else {
                m2.e("MicroMsg.TingTPResourceLoader", "loadLibrary failed", null);
            }
        }
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoaderListener
    public void didCancelLoadingRequest(ITPAssetResourceLoadingRequest iTPAssetResourceLoadingRequest) {
        synchronized (this.f219778e) {
            this.f219788o.remove(iTPAssetResourceLoadingRequest);
        }
    }

    public final void e() {
        this.f219789p.execute(new g(this));
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoaderListener
    public void fillInContentInformation(TPAssetResourceLoadingContentInformationRequest tPAssetResourceLoadingContentInformationRequest) {
        if (tPAssetResourceLoadingContentInformationRequest == null) {
            return;
        }
        tPAssetResourceLoadingContentInformationRequest.contentType = MimeTypes.VIDEO_MP4;
        if (this.f219782i <= 0) {
            return;
        }
        m2.j("MicroMsg.TingTPResourceLoader", "fillInContentInformation, totalLen:" + this.f219782i, null);
        tPAssetResourceLoadingContentInformationRequest.dataTotalSize = this.f219782i;
    }

    public final void g(boolean z16) throws NoSuchAlgorithmException {
        String str;
        boolean z17;
        synchronized (this.f219778e) {
            if (this.f219784k) {
                return;
            }
            this.f219784k = true;
            if (z16) {
                d();
            }
            CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
            n nVar = this.f219791r;
            c2CDownloadRequest.fileKey = nVar.field_mediaId;
            c2CDownloadRequest.url = nVar.D1;
            c2CDownloadRequest.referer = nVar.E1;
            c2CDownloadRequest.setSavePath(nVar.field_fullpath);
            c2CDownloadRequest.fileType = 90;
            c2CDownloadRequest.apptype = 276;
            c2CDownloadRequest.bizid = 3;
            c2CDownloadRequest.concurrentCount = 4;
            c2CDownloadRequest.transforTimeoutSeconds = 60;
            n nVar2 = this.f219791r;
            c2CDownloadRequest.preloadRatio = nVar2.field_preloadRatio;
            c2CDownloadRequest.preloadMinSize = nVar2.f214971x;
            c2CDownloadRequest.treatAsVideoFile = nVar2.f214958p0;
            c cVar = f219773u;
            if (((oy1.e) ((e0) bv4.n0.c(e0.class))).Ta(new RepairerConfigTingTPDownloadUseSimpleDns()) == 1) {
                c2CDownloadRequest.resolveHostPriority = 1;
                c2CDownloadRequest.resolveHostFlags = 7;
            }
            n nVar3 = this.f219791r;
            if (w6.k(nVar3.D1)) {
                str = nVar3.D1;
            } else {
                String field_fullpath = nVar3.field_fullpath;
                o.f(field_fullpath, "field_fullpath");
                str = (w6.k(cVar.a(field_fullpath)) && w6.k(nVar3.field_fullpath)) ? nVar3.field_fullpath : null;
            }
            if (str != null && (n0.K(str) ^ true)) {
                long jL = w6.l(str);
                StringBuilder sb6 = new StringBuilder("checkIsDownloadComplete mediaId:");
                sb6.append(this.f219775b);
                sb6.append(" total:");
                sb6.append(jL);
                sb6.append(", decryptKeySize:");
                String str2 = this.f219776c;
                sb6.append(str2 != null ? str2.length() : 0);
                m2.j("MicroMsg.TingTPResourceLoader", sb6.toString(), null);
                if (this.f219782i <= 0 && jL > 0) {
                    this.f219782i = jL;
                    this.f219783j = true;
                    l lVar = this.f219790q;
                    if (lVar != null) {
                        lVar.invoke(Long.valueOf(jL));
                    }
                }
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                this.f219781h = true;
                return;
            }
            int iStartSNSDownload = CdnLogic.startSNSDownload(c2CDownloadRequest, this.f219792s, this.f219793t, this.f219791r.f214980y1);
            String str3 = this.f219774a;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = this.f219776c;
            if (str4 == null) {
                str4 = "";
            }
            String strConcat = str3.concat(str4);
            if (strConcat.length() > 0) {
                byte[] bytes = strConcat.getBytes(wk5.c.f393260a);
                o.f(bytes, "getBytes(...)");
                m2.j("MicroMsg.TingTPResourceLoader", "tingTp startDownload md5hash:" + k.g(bytes), null);
            }
            StringBuilder sb7 = new StringBuilder("startSNSDownload, useSimpleDns: ");
            sb7.append(((oy1.e) ((e0) bv4.n0.c(e0.class))).Ta(new RepairerConfigTingTPDownloadUseSimpleDns()) == 1);
            sb7.append(", mediaId: ");
            sb7.append(this.f219791r.field_mediaId);
            sb7.append(", result: ");
            sb7.append(iStartSNSDownload);
            sb7.append(", decryptKeySize:");
            String str5 = this.f219776c;
            sb7.append(str5 != null ? str5.length() : 0);
            sb7.append(", url:");
            sb7.append(this.f219791r.D1);
            m2.j("MicroMsg.TingTPResourceLoader", sb7.toString(), null);
            if (iStartSNSDownload != 0) {
                this.f219777d.invoke("download error: " + iStartSNSDownload);
            }
        }
    }

    public final void h(boolean z16) {
        synchronized (this.f219778e) {
            if (this.f219784k) {
                this.f219786m = false;
                this.f219784k = false;
                m2.j("MicroMsg.TingTPResourceLoader", "stopDownload", null);
                if (z16) {
                    EKeyDecryptor eKeyDecryptor = this.f219779f;
                    this.f219779f = null;
                    if (eKeyDecryptor != null) {
                        eKeyDecryptor.a();
                    }
                }
                CdnLogic.cancelTask(this.f219775b);
            }
        }
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoaderListener
    public boolean shouldWaitForLoadingOfRequestedResource(ITPAssetResourceLoadingRequest iTPAssetResourceLoadingRequest) {
        if (iTPAssetResourceLoadingRequest == null) {
            return false;
        }
        ITPAssetResourceLoadingDataRequest loadingDataRequest = iTPAssetResourceLoadingRequest.getLoadingDataRequest();
        m2.j("MicroMsg.TingTPResourceLoader", "shouldWaitForLoadingOfRequestedResource, requestedOffset:" + loadingDataRequest.getRequestedOffset() + ", currentOffset:" + loadingDataRequest.getCurrentOffset() + ", requestedLength:" + loadingDataRequest.getRequestedLength(), null);
        synchronized (this.f219778e) {
            this.f219788o.add(iTPAssetResourceLoadingRequest);
        }
        e();
        b();
        return true;
    }
}
