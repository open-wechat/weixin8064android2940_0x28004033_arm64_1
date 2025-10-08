package qn1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dm.e;
import dm.f;
import dm.g;
import dm.j;
import dm.l;
import hu0.c3;
import hu0.h1;
import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class d implements e {

    /* renamed from: m */
    public static d f338165m;

    /* renamed from: d */
    public final Queue f338166d = new LinkedList();

    /* renamed from: e */
    public final Map f338167e = new ConcurrentHashMap();

    /* renamed from: f */
    public final Map f338168f = new ConcurrentHashMap();

    /* renamed from: g */
    public final Map f338169g = new ConcurrentHashMap();

    /* renamed from: h */
    public final q3 f338170h = new q3("CdnDownloadNativeService#" + hashCode());

    /* renamed from: i */
    public h1 f338171i = null;

    public d() {
        new HashSet();
    }

    public static synchronized d e() {
        if (f338165m == null) {
            f338165m = new d();
        }
        return f338165m;
    }

    @Override // dm.e
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.CdnDownloadNativeService", "cdn callback getauthbuf mediaid is null", null);
            return;
        }
        l lVar = (l) ((ConcurrentHashMap) this.f338168f).get(str);
        if (lVar == null) {
            m2.e("MicroMsg.CdnDownloadNativeService", " getauthbuf task in jni get info failed mediaid:%s", str);
            return;
        }
        j jVar = lVar.f214949f;
        if (jVar != null) {
            jVar.N(str, byteArrayOutputStream);
        } else {
            m2.e("MicroMsg.CdnDownloadNativeService", "getCdnAuthInfo fail, null taskcallback.", null);
        }
    }

    public int a(l lVar) {
        if (lVar == null) {
            m2.e("MicroMsg.CdnDownloadNativeService", "addRecvTask task info is null", null);
            return -1;
        }
        if (x8.K0(lVar.field_mediaId)) {
            m2.e("MicroMsg.CdnDownloadNativeService", "addRecvTask mediaId is null", null);
            return -1;
        }
        if (lVar.field_fileId == null) {
            lVar.field_fileId = "";
        }
        if (lVar.field_aesKey == null) {
            lVar.field_aesKey = "";
        }
        if (((LinkedList) this.f338166d).contains(lVar.field_fileId)) {
            m2.e("MicroMsg.CdnDownloadNativeService", "addRecvTask mediaId  exists in queueTask", null);
        } else {
            if (((ConcurrentHashMap) this.f338167e).containsKey(lVar.field_fileId)) {
                m2.e("MicroMsg.CdnDownloadNativeService", "addRecvTask mediaId  exists in mapWaitTask", null);
            } else {
                if (!((ConcurrentHashMap) this.f338168f).containsKey(lVar.field_fileId)) {
                    lVar.f214948e = false;
                    this.f338170h.postToWorker(new a(this, -1, lVar));
                    return 0;
                }
                m2.e("MicroMsg.CdnDownloadNativeService", "addRecvTask mediaId  exists in mapTaskInJni", null);
            }
        }
        return -2;
    }

    public boolean b(String str) {
        l lVar = (l) ((ConcurrentHashMap) this.f338168f).get(str);
        c(str);
        if (lVar == null || lVar.field_fullpath == null) {
            return true;
        }
        m2.j("MicroMsg.CdnDownloadNativeService", "cancelGameRecvTask, delete file:" + lVar.field_fullpath, null);
        w6.h(lVar.field_fullpath);
        return true;
    }

    public boolean c(String str) {
        l lVar = (l) ((ConcurrentHashMap) this.f338168f).remove(str);
        if (lVar != null) {
            int i16 = lVar.field_fileType;
            if (i16 == 30001 || i16 == 30003 || i16 == 30007) {
                d().s(str);
            } else if (lVar.F) {
                d().getClass();
                m2.j("MicroMsg.CdnTransportEngine", "stopGamePackageDownload: mediaid:" + str, null);
                CdnLogic.cancelTask(str);
            } else {
                d().getClass();
                CdnLogic.cancelTask(str);
            }
            g0 g0Var = g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(lVar.field_fileType);
            boolean z16 = x8.f182599a;
            g0Var.c(10769, -10002, numValueOf, Long.valueOf(System.currentTimeMillis() - lVar.field_startTime));
        }
        ((ConcurrentHashMap) this.f338167e).remove(str);
        ((ConcurrentHashMap) this.f338169g).remove(str);
        m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn cdntra cancelRecvTask mediaid:%s mapremove:%s engine ret:%d", str, lVar, 0);
        return true;
    }

    public h1 d() {
        if (this.f338171i == null) {
            if (a3.q()) {
                m2.j("MicroMsg.CdnDownloadNativeService", "use mm process cdn engine.", null);
                this.f338171i = c3.Ka();
            } else {
                m2.j("MicroMsg.CdnDownloadNativeService", "use new cdn engine.", null);
                this.f338171i = new h1(a3.f181960a.getFilesDir() + "/NativeCDNInfo", this);
            }
        }
        return this.f338171i;
    }

    public int f(l lVar) {
        if (!((ConcurrentHashMap) this.f338168f).containsKey(lVar.field_mediaId)) {
            m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn cdntra resumeRecvTask task add new mediaid:%s", lVar.field_mediaId);
            return a(lVar);
        }
        int iResumeHttpMultiSocketDownloadTask = CdnLogic.resumeHttpMultiSocketDownloadTask(lVar.field_mediaId);
        m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn cdntra resumeRecvTask task resume mediaid:%s, ret:%d", lVar.field_mediaId, Integer.valueOf(iResumeHttpMultiSocketDownloadTask));
        return iResumeHttpMultiSocketDownloadTask;
    }

    @Override // dm.e
    public byte[] w(String str, byte[] bArr) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.CdnDownloadNativeService", "cdn callback decodePrepareResponse mediaid is null", null);
            return null;
        }
        l lVar = (l) ((ConcurrentHashMap) this.f338168f).get(str);
        if (lVar == null) {
            m2.e("MicroMsg.CdnDownloadNativeService", " decodePrepareResponse task in jni get info failed mediaid:%s", str);
            return null;
        }
        j jVar = lVar.f214949f;
        if (jVar != null) {
            return jVar.w(str, bArr);
        }
        m2.e("MicroMsg.CdnDownloadNativeService", "decodePrepareResponse fail, null taskcallback.", null);
        return null;
    }

    @Override // dm.e
    public int x(String str, f fVar, g gVar) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.CdnDownloadNativeService", "cdn callback mediaid is null", null);
            return -1;
        }
        if (fVar == null && gVar == null) {
            m2.e("MicroMsg.CdnDownloadNativeService", "cdn callback info all null", null);
            return -2;
        }
        boolean z16 = fVar != null ? fVar.field_isUploadTask : false;
        System.currentTimeMillis();
        this.f338170h.postToWorker(new b(this, str, fVar, z16, gVar));
        return 0;
    }

    @Override // dm.e
    public int y(String str, g gVar) {
        if (x8.K0(str)) {
            return 0;
        }
        this.f338170h.postToWorker(new c(this, str, gVar));
        return 0;
    }
}
