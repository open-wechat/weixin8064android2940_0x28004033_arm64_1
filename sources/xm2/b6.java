package xm2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.mm.ConnectRecord;
import com.tencent.mars.mm.ConnectRecordSerializer;
import com.tencent.mm.autogen.events.VideoFeedProgressChangeEvent;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.thumbplayer.datatransport.resourceloader.AbsTPAssetResourceLoader;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public final class b6 extends AbsTPAssetResourceLoader implements dm.m, dm.j, dm.k {

    /* renamed from: d, reason: collision with root package name */
    public final String f424831d;

    /* renamed from: e, reason: collision with root package name */
    public final ha f424832e;

    /* renamed from: f, reason: collision with root package name */
    public int f424833f;

    /* renamed from: g, reason: collision with root package name */
    public sf2.d3 f424834g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f424835h;

    /* renamed from: i, reason: collision with root package name */
    public long f424836i;

    /* renamed from: m, reason: collision with root package name */
    public String f424837m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f424838n;

    public b6(FinderThumbPlayerProxy finderThumbPlayerProxy, String mediaId, ha mediaInfo) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        this.f424838n = finderThumbPlayerProxy;
        this.f424831d = mediaId;
        this.f424832e = mediaInfo;
        this.f424835h = new AtomicBoolean(false);
        sf2.d3 d3VarC = dl2.w.c(dl2.w.f214876a, mediaId, true, false, false, 12, null);
        this.f424834g = d3VarC;
        boolean zK = com.tencent.mm.vfs.w6.k(d3VarC.D0());
        String str = mediaInfo.f424936b;
        boolean zK2 = com.tencent.mm.vfs.w6.k(str);
        long jL = com.tencent.mm.vfs.w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "create ResourceLoaderProxy, cache:" + this.f424834g + " mediaCache path:" + this.f424834g.D0() + ", exists:" + zK + " mediaInfo path:" + str + ", exists:" + zK2 + "size:" + jL + "totalSize:" + this.f424834g.field_totalSize, null);
        sf2.d3 d3Var = this.f424834g;
        int i16 = d3Var.field_state;
        y5 y5Var = finderThumbPlayerProxy.M;
        if (i16 == -2 || i16 == -1 || i16 == 0) {
            y5Var.getClass();
            y5Var.f425292d = "\u672a\u547d\u4e2d\u9884\u52a0\u8f7d";
            a();
        } else if (i16 != 3) {
            int iF0 = d3Var.F0();
            if (iF0 > 0) {
                String str2 = "\u9884\u52a0\u8f7d" + iF0 + '%';
                y5Var.getClass();
                kotlin.jvm.internal.o.g(str2, "<set-?>");
                y5Var.f425292d = str2;
            } else {
                y5Var.getClass();
                y5Var.f425292d = "\u672a\u547d\u4e2d\u9884\u52a0\u8f7d";
            }
        } else if (!zK2 || jL != d3Var.field_totalSize) {
            a();
            y5Var.getClass();
            y5Var.f425292d = "\u672a\u547d\u4e2d\u9884\u52a0\u8f7d";
        }
        this.f424837m = "";
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream byteArrayOutputStream) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        String fTPPTag = this.f424838n.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("callback() mediaId=");
        sb6.append(mediaId);
        sb6.append(" startRet=");
        sb6.append(i16);
        sb6.append(" finishedLength=");
        sb6.append(fVar != null ? Long.valueOf(fVar.field_finishedLength) : null);
        sb6.append(" fileFormat=");
        sb6.append(gVar != null ? gVar.field_videoFlag : null);
        sb6.append(' ');
        sb6.append(this);
        com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
        if (fVar != null) {
            if (!(i16 == 0 && fVar.field_finishedLength > 0)) {
                fVar = null;
            }
            if (fVar != null) {
                long j16 = fVar.field_finishedLength;
                long j17 = fVar.field_toltalLength;
                this.f424834g = dl2.w.f214876a.n(mediaId, j16, j17, j16 >= j17 ? 3 : 1);
                b();
            }
        }
        if (gVar != null) {
            dl2.w wVar = dl2.w.f214876a;
            String profile = gVar.f214935m;
            kotlin.jvm.internal.o.f(profile, "profile");
            wVar.l(mediaId, profile);
        }
        return 0;
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "resetMediaCache", null);
        dl2.w wVar = dl2.w.f214876a;
        ha haVar = this.f424832e;
        long feedId = haVar.f424940f.getFeedId();
        String str = this.f424831d;
        String string = haVar.f424939e.e().getString(9);
        String str2 = string == null ? "" : string;
        String str3 = haVar.f424935a;
        dl2.w.h(wVar, feedId, str, str2, str3 == null ? "" : str3, haVar.f424939e.b(), haVar.f424939e.g(), haVar.f424939e.c(), 0L, 0L, 1, haVar.f424939e.e().getInteger(3), "", "", false, haVar.f424939e.d(), 8192, null);
        b();
    }

    public final void b() {
        this.f424834g = dl2.w.c(dl2.w.f214876a, this.f424831d, false, false, false, 14, null);
    }

    public final void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "updateRequestingData " + z16 + ' ' + this, null);
        this.f424835h.set(z16);
    }

    @Override // dm.m
    public void e(String mediaId, int i16, dm.g sceneResult) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(sceneResult, "sceneResult");
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "FTPP.onFinish mediaId=" + mediaId + " ret=" + i16 + " recvedBytes=" + sceneResult.field_recvedBytes + " fileLength=" + sceneResult.field_fileLength + "  finderformat:" + Integer.valueOf(sceneResult.field_videoFormat), null);
        dl2.w wVar = dl2.w.f214876a;
        String profile = sceneResult.f214935m;
        kotlin.jvm.internal.o.f(profile, "profile");
        wVar.l(mediaId, profile);
        ah0.v.V(new a6(this.f424838n, i16, mediaId, sceneResult, this));
    }

    @Override // dm.m
    public void f(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424838n;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onProgress() offset=" + j16 + " total=" + j17 + ' ' + this, null);
        finderThumbPlayerProxy.P1 = Math.max(finderThumbPlayerProxy.P1, j16);
        dl2.w.f214876a.n(mediaId, j16, j17, (j16 == 0 || j16 != j17) ? 1 : 3);
        b();
        if (finderThumbPlayerProxy.isViewFocused) {
            sf2.d3 d3Var = this.f424834g;
            if (d3Var.field_videoBitrate + d3Var.field_audioBitrate > 0) {
                finderThumbPlayerProxy.getCurrentPlaySecond();
                VideoFeedProgressChangeEvent videoFeedProgressChangeEvent = new VideoFeedProgressChangeEvent();
                videoFeedProgressChangeEvent.f52274g.getClass();
                videoFeedProgressChangeEvent.e();
            }
        }
        oa downloadCallback = finderThumbPlayerProxy.getDownloadCallback();
        if (downloadCallback != null) {
            downloadCallback.B((int) j16, (int) j17, this.f424832e.f424939e);
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getContentType(int i16, String str, String str2) {
        boolean z16 = false;
        if (str != null && wk5.i0.l(str, ".m3u8", true)) {
            z16 = true;
        }
        String str3 = z16 ? "application/vnd.apple.mpegurl" : MimeTypes.VIDEO_MP4;
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "getContentType() taskId:" + i16 + ", fileKey:" + str2 + " contentType:" + str3, null);
        return str3;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getDataFilePath(int i16, String str, String str2) {
        ha haVar = this.f424832e;
        String strI = com.tencent.mm.vfs.w6.i(haVar.f424936b, false);
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "getDataFilePath(), taskId:" + i16 + " fileKey:" + str2 + " dataFilePath:" + strI + " isExists:" + com.tencent.mm.vfs.w6.k(strI) + " mediaInfoPath:" + haVar.f424936b, null);
        return strI;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public long getDataTotalSize(int i16, String str, String str2) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424838n;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "getDataTotalSize() taskId:" + i16 + ", fileKey:" + str2 + " dataTotalSize:" + this.f424834g.field_totalSize + ' ', null);
        long j16 = this.f424834g.field_totalSize;
        finderThumbPlayerProxy.O1 = j16;
        return j16;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.AbsTPAssetResourceLoader, com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getM3U8Content(int i16, String str, String str2) {
        HashSet hashSet = FinderThumbPlayerProxy.R1;
        HashMap map = FinderThumbPlayerProxy.S1;
        String str3 = this.f424831d;
        boolean zContainsKey = map.containsKey(str3);
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "getM3U8Content() taskId:" + i16 + ", fileKey:" + str2 + " contains:" + zContainsKey, null);
        String str4 = (String) map.get(str3);
        return str4 == null ? this.f424837m : str4;
    }

    @Override // dm.m
    public void onDataAvailable(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        c(false);
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424838n;
        finderThumbPlayerProxy.P1 = Math.max(finderThumbPlayerProxy.P1, j16);
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.onDataAvailable() offset=" + j16 + " length=" + j17 + ' ' + this + '}', null);
    }

    @Override // dm.m
    public void onM3U8Ready(String mediaId, String str) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "onM3U8Ready m3u8:" + str, null);
        if (str == null) {
            str = "";
        }
        this.f424837m = str;
    }

    @Override // dm.m
    public void onMoovReady(String mediaId, long j16, long j17, CdnLogic.VideoInfo info) {
        byte[] bArrH;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(info, "info");
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424838n;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "onMoovReady() offset=" + j16 + " length=" + j17 + " info=" + info.videoFormat + ' ' + info.oriVideoFormat + ' ' + info.svrFlag + ' ' + this, null);
        aq2.a aVar = finderThumbPlayerProxy.L;
        if (aVar != null) {
            aVar.c("onMoovReady");
        }
        b74.a aVar2 = finderThumbPlayerProxy.S;
        String svrFlag = info.svrFlag;
        kotlin.jvm.internal.o.f(svrFlag, "svrFlag");
        aVar2.getClass();
        boolean z16 = !this.f424834g.field_moovReady;
        dl2.w wVar = dl2.w.f214876a;
        String str = info.svrFlag;
        if (str == null) {
            str = "";
        }
        wVar.k(mediaId, str);
        b();
        if (yy0.o1.C) {
            finderThumbPlayerProxy.getClass();
            try {
                bArrH = rg0.j1.n().f345592b.f66669d.H(10, 30);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("FTPP.FinderThumbPlayerProxy", "CGI.REC deserialize " + th6, null);
            }
            ConnectRecord[] connectRecordArrDeserialize = bArrH != null ? ConnectRecordSerializer.deserialize(bArrH) : null;
            ConnectRecord[] recentConnectRecords = CdnLogic.getRecentConnectRecords(10, 30);
            ArrayList arrayList = new ArrayList();
            if (connectRecordArrDeserialize != null) {
                ph5.h0.v(arrayList, connectRecordArrDeserialize);
            }
            if (recentConnectRecords != null) {
                ph5.h0.v(arrayList, recentConnectRecords);
            }
            ConnectRecord[] connectRecordArr = (ConnectRecord[]) ph5.n0.D0(arrayList, new g6()).toArray(new ConnectRecord[0]);
            if (connectRecordArr != null) {
                Iterator itA = kotlin.jvm.internal.c.a(connectRecordArr);
                while (true) {
                    kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
                    if (!bVar.hasNext()) {
                        break;
                    }
                    ConnectRecord connectRecord = (ConnectRecord) bVar.next();
                    String fTPPTag = finderThumbPlayerProxy.getFTPPTag();
                    StringBuilder sb6 = new StringBuilder("ALL.REC biz ");
                    sb6.append(connectRecord != null ? Integer.valueOf(connectRecord.bizType) : null);
                    sb6.append(" proto ");
                    sb6.append(connectRecord != null ? Integer.valueOf(connectRecord.protoType) : null);
                    sb6.append(" succ ");
                    sb6.append(connectRecord != null ? Boolean.valueOf(connectRecord.connectSucceed) : null);
                    sb6.append(" begin ");
                    sb6.append(connectRecord != null ? Long.valueOf(connectRecord.beginTimestampMs) : null);
                    sb6.append(" cost ");
                    sb6.append(connectRecord != null ? Integer.valueOf(connectRecord.costMs) : null);
                    com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
                }
            }
        }
        oa downloadCallback = finderThumbPlayerProxy.getDownloadCallback();
        if (downloadCallback != null) {
            downloadCallback.z((int) j16, (int) j17, this.f424832e.f424939e, z16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x034d  */
    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onReadData(int r27, java.lang.String r28, java.lang.String r29, long r30, long r32) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.b6.onReadData(int, java.lang.String, java.lang.String, long, long):int");
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStartReadData(int i16, String str, String str2, long j16, long j17) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424838n;
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), "onStartReadData() taskId:" + i16 + ", fileKey:" + str2 + ", requestStart:" + j16 + ", requestEnd:" + j17, null);
        aq2.a aVar = finderThumbPlayerProxy.L;
        if (aVar != null) {
            aVar.c("onStartRead");
        }
        int i17 = this.f424833f;
        this.f424833f = i17 + 1;
        return i17;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStopReadData(int i16, String str, String str2, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f424838n.getFTPPTag(), "onStopReadData() taskId:" + i16 + ", fileName:" + str + ", requestId:" + i17, null);
        return this.f424833f;
    }

    public String toString() {
        return FinderThumbPlayerProxy.i(this.f424838n) + " isMoovReady:" + this.f424834g.field_moovReady + " isRequestingData:" + this.f424835h.get() + " isFinish:" + this.f424834g.J0() + " total:" + this.f424834g.field_totalSize + " mediacache:" + this.f424834g.hashCode();
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }

    @Override // dm.k
    public void y(String mediaId, dm.g gVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        String fTPPTag = this.f424838n.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onPreloadCompleted] mediaId=");
        sb6.append(mediaId);
        sb6.append(" Ret=");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : null);
        sb6.append(" finishedLength=");
        sb6.append(gVar != null ? Long.valueOf(gVar.field_recvedBytes) : null);
        sb6.append(' ');
        sb6.append(this);
        com.tencent.mm.sdk.platformtools.m2.j(fTPPTag, sb6.toString(), null);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).xd().i(mediaId, gVar, "proxy#complete");
    }
}
