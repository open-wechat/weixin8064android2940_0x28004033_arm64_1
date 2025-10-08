package qn1;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import dm.j;
import dm.l;
import dm.n;
import hu0.h1;
import iw1.d0;
import iw1.e0;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import oy1.e;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f338154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f338155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f338156f;

    public a(d dVar, int i16, l lVar) {
        this.f338156f = dVar;
        this.f338154d = i16;
        this.f338155e = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        int i18;
        int iStartC2CDownload;
        int iL;
        l lVar = this.f338155e;
        d dVar = this.f338156f;
        int i19 = this.f338154d;
        if (i19 != -1) {
            ((ConcurrentHashMap) dVar.f338169g).put(lVar.field_mediaId, Integer.valueOf(i19));
        }
        ((LinkedList) dVar.f338166d).add(lVar.field_mediaId);
        Map map = dVar.f338167e;
        ((ConcurrentHashMap) map).put(lVar.field_mediaId, lVar);
        Queue queue = dVar.f338166d;
        m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn tryStart queue:%d", Integer.valueOf(((LinkedList) queue).size()));
        CdnLogic.Config config = new CdnLogic.Config();
        config.EnableSafeCDN = 1;
        String str = "clicfg_android_new_multiconn_game_download=" + qy1.d.g().j("clicfg_android_new_multiconn_game_download", "0", false, true) + ";";
        config.MiscellaneousExptValues = str;
        m2.j("MicroMsg.CdnDownloadNativeService", "[push.miscell.config] expt %s", str);
        CdnLogic.setConfig(config);
        while (!queue.isEmpty()) {
            l lVar2 = (l) ((ConcurrentHashMap) map).remove((String) ((LinkedList) queue).poll());
            if (lVar2 == null) {
                m2.e("MicroMsg.CdnDownloadNativeService", "summersafecdn task queue is empty , maybe bug here", null);
                return;
            }
            m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn id:%s cdnautostart :%s chatroom:%s", lVar2.field_mediaId, Boolean.valueOf(lVar2.field_autostart), Integer.valueOf(lVar2.field_chattype));
            boolean z16 = x8.f182599a;
            lVar2.field_startTime = System.currentTimeMillis();
            boolean z17 = lVar2.f214948e;
            Map map2 = dVar.f338168f;
            if (z17) {
                Object[] objArr = new Object[7];
                String str2 = lVar2.field_fullpath;
                objArr[0] = Integer.valueOf(str2 == null ? -1 : str2.length());
                String str3 = lVar2.field_thumbpath;
                objArr[1] = Integer.valueOf(str3 == null ? -1 : str3.length());
                objArr[2] = x8.G1(lVar2.field_svr_signature);
                objArr[3] = x8.G1(lVar2.field_aesKey);
                objArr[4] = Integer.valueOf(lVar2.field_fileType);
                objArr[5] = lVar2.field_mediaId;
                objArr[6] = Boolean.valueOf(lVar2.field_onlycheckexist);
                m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn tryStart send file:%d thumb:%d, field_svr_signature[%s], field_aesKey[%s], field_fileType[%d], field_mediaId[%s], onlycheckexist[%b]", objArr);
                if (lVar2.field_fullpath == null) {
                    lVar2.field_fullpath = "";
                }
                if (lVar2.field_thumbpath == null) {
                    lVar2.field_thumbpath = "";
                }
                int iR = dVar.d().r(lVar2);
                if (iR != 0) {
                    m2.e("MicroMsg.CdnDownloadNativeService", "summersafecdn startupUploadMedia error:%d clientid:%s", Integer.valueOf(iR), lVar2.field_mediaId);
                    j jVar = lVar2.f214949f;
                    if (jVar != null) {
                        jVar.N5(lVar2.field_mediaId, iR, null, null, lVar2.field_onlycheckexist);
                    }
                } else {
                    m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn startupUploadMedia ok, field_mediaId[%s]", lVar2.field_mediaId);
                    ((ConcurrentHashMap) map2).put(lVar2.field_mediaId, lVar2);
                }
            } else {
                int i26 = lVar2.field_fileType;
                if (i26 == 30001 || i26 == 30003 || i26 == 30007 || i26 == 30004 || i26 == 30005 || i26 == 30006 || i26 == 50001) {
                    String str4 = lVar2.field_fullpath;
                    if (str4 == null || str4.isEmpty()) {
                        i16 = -1;
                        i17 = -1;
                    } else {
                        i16 = -1;
                        lVar2.f214951h = -1;
                        int i27 = lVar2.field_fileType;
                        if ((i27 == 30003 || i27 == 30007) && lVar2.M) {
                            lVar2.f214959p1 = 30002;
                            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_patchdl_maxpcdn, 0);
                            lVar2.f214953l1 = iSa;
                            m2.j("MicroMsg.CdnDownloadNativeService", "pcdn maxconn %d for patch", Integer.valueOf(iSa));
                        }
                        if (!lVar2.C) {
                            lVar2.N = "Accept-Encoding:";
                        }
                        i17 = dVar.d().i(lVar2);
                    }
                    Object[] objArr2 = new Object[5];
                    String str5 = lVar2.field_fullpath;
                    objArr2[0] = Integer.valueOf(str5 == null ? i16 : str5.length());
                    objArr2[1] = lVar2.field_mediaId;
                    objArr2[2] = lVar2.f214975z;
                    objArr2[3] = Integer.valueOf(lVar2.field_fileType);
                    objArr2[4] = Integer.valueOf(i17);
                    m2.j("MicroMsg.CdnDownloadNativeService", "url download tryStart recv file:%d field_mediaId[%s], download_url[%s], filetype:[%d], ret:%d", objArr2);
                    i18 = i17;
                } else {
                    if (lVar2.F) {
                        String str6 = lVar2.field_fullpath;
                        if (str6 == null || str6.isEmpty()) {
                            iStartC2CDownload = -1;
                        } else {
                            lVar2.f214951h = -1;
                            lVar2.N = String.format("X-Forwarded-Access-Type:%s\r\n", w4.c(a3.f181960a));
                            lVar2.field_fileType = 30002;
                            lVar2.D = 18;
                            lVar2.f214959p1 = CdnLogic.PCDNAppID.kGame;
                            lVar2.f214953l1 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_gamedl_maxpcdn, 0);
                            iStartC2CDownload = dVar.d().i(lVar2);
                        }
                        Object[] objArr3 = new Object[4];
                        String str7 = lVar2.field_fullpath;
                        objArr3[0] = str7 != null ? str7 : "";
                        objArr3[1] = lVar2.field_mediaId;
                        objArr3[2] = lVar2.f214975z;
                        objArr3[3] = lVar2.I;
                        m2.j("MicroMsg.CdnDownloadNativeService", "game package download tryStart recv file:%s field_mediaId[%s], download_url[%s] https url[%s]", objArr3);
                    } else {
                        Object[] objArr4 = new Object[7];
                        String str8 = lVar2.field_fullpath;
                        objArr4[0] = Integer.valueOf(str8 == null ? -1 : str8.length());
                        String str9 = lVar2.field_thumbpath;
                        objArr4[1] = Integer.valueOf(str9 == null ? -1 : str9.length());
                        objArr4[2] = lVar2.field_svr_signature;
                        objArr4[3] = lVar2.field_aesKey;
                        objArr4[4] = Integer.valueOf(lVar2.field_fileType);
                        objArr4[5] = lVar2.field_mediaId;
                        objArr4[6] = Boolean.valueOf(lVar2.field_onlycheckexist);
                        m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn tryStart recv file:%d thumb:%d, field_svr_signature[%s], field_aesKey[%s], field_fileType[%d], field_mediaId[%s], onlycheckexist[%b]", objArr4);
                        if (lVar2.V != 2) {
                            h1 h1VarD = dVar.d();
                            iStartC2CDownload = CdnLogic.startC2CDownload(h1VarD.a(lVar2), h1VarD);
                        } else if (lVar2 instanceof n) {
                            n nVar = (n) lVar2;
                            if (nVar.h()) {
                                h1 h1VarD2 = dVar.d();
                                iL = CdnLogic.startVideoStreamingDownload(h1VarD2.a(lVar2), h1VarD2, h1VarD2, 2);
                            } else {
                                if (nVar.i()) {
                                    nVar.Y = 1;
                                    nVar.Z = 1;
                                    iL = dVar.d().l(nVar);
                                }
                                iStartC2CDownload = -1;
                            }
                            iStartC2CDownload = iL;
                        } else {
                            iStartC2CDownload = -1;
                        }
                    }
                    i18 = iStartC2CDownload;
                    i16 = -1;
                }
                if (i18 != 0) {
                    m2.e("MicroMsg.CdnDownloadNativeService", "summersafecdn startupDownloadMedia error:%d clientid:%s", Integer.valueOf(i18), lVar2.field_mediaId);
                    j jVar2 = lVar2.f214949f;
                    if (jVar2 != null) {
                        jVar2.N5(lVar2.field_mediaId, i18, null, null, lVar2.field_onlycheckexist);
                    }
                } else {
                    m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn startupDownloadMedia ok, field_mediaId[%s]", lVar2.field_mediaId);
                    ((ConcurrentHashMap) map2).put(lVar2.field_mediaId, lVar2);
                }
            }
        }
    }

    public String toString() {
        return super.toString() + "|addRecvTask";
    }
}
