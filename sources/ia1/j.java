package ia1;

import android.text.TextUtils;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.t3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.plugin.appbrand.utils.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f268757a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f268758b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f268759c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f268760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f268761e;

    public j(q qVar, r rVar, n nVar, long j16, p pVar) {
        this.f268761e = qVar;
        this.f268757a = rVar;
        this.f268758b = nVar;
        this.f268759c = j16;
        this.f268760d = pVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
        r rVar = this.f268757a;
        String str = rVar.f268835j;
        if (chunkedData == null || chunkedData.data == null || j16 <= 0) {
            m2.s("MicroMsg.AppBrandNetworkRequest", "onCronetReceiveChunkedData invaild length length:%d,taskid is %s,cronettaskid is %s", Long.valueOf(j16), rVar.f268835j, rVar.f268837l);
            return;
        }
        q.a(this.f268761e, rVar);
        ByteBuffer byteBufferE = u3.e(chunkedData.data);
        w51.b bVar = (w51.b) this.f268758b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) bVar.f389020a.get();
        if (lVar == null) {
            return;
        }
        q qVarA = s.f268854a.a(lVar);
        String str2 = bVar.f389022c;
        if (qVarA == null || !((ConcurrentSkipListSet) qVarA.f268810c).contains(str2)) {
            HashMap map = new HashMap();
            map.put("requestTaskId", str2);
            map.put("state", "chunked");
            map.put("data", byteBufferE);
            w51.c cVar = new w51.c();
            t3 t3VarD = u3.d(lVar.getF139120e(), map, (s3) lVar.b(s3.class));
            if (t3VarD != t3.OK) {
                if (t3VarD == t3.FAIL_SIZE_EXCEED_LIMIT) {
                    u3.b(lVar, w51.c.NAME);
                }
            } else {
                String string = new JSONObject(map).toString();
                cVar.p(lVar);
                cVar.f76779f = string;
                cVar.n(bVar.f389024e.f389017h.a(str2));
            }
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) throws JSONException {
        Integer numValueOf = Integer.valueOf(i16);
        r rVar = this.f268757a;
        m2.j("MicroMsg.AppBrandNetworkRequest", "cronet file request onCronetReceiveHeader status %d,protocol %s,taskid:%s,CronetRequestId:%s", numValueOf, str, rVar.f268835j, rVar.f268837l);
        JSONObject jSONObjectD = j0.d(CronetLogic.getHeaderList(responseHeader), 2);
        try {
            if (!x8.K0(str)) {
                jSONObjectD.put("protocol", str);
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrandNetworkRequest", e16, "JSONException: request onCronetReceiveHeader put protocol error", new Object[0]);
        }
        ((w51.b) this.f268758b).a(jSONObjectD, i16);
        return 0;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) throws JSONException, IOException {
        int i16;
        Integer numValueOf = Integer.valueOf(cronetTaskResult.errorCode);
        String str3 = cronetTaskResult.errorMsg;
        Integer numValueOf2 = Integer.valueOf(cronetTaskResult.statusCode);
        Long lValueOf = Long.valueOf(cronetTaskResult.totalReceiveByte);
        r rVar = this.f268757a;
        m2.j("MicroMsg.AppBrandNetworkRequest", "cronet onCronetTaskCompleted errorCode:%d,errorMsg:%s,statusCode:%d,totalReceiveByte:%d,taskid:%s,CronetRequestId:%s", numValueOf, str3, numValueOf2, lValueOf, rVar.f268835j, rVar.f268837l);
        CronetLogic.WebPageProfile webPageProfile = cronetTaskResult.webPageProfile;
        if (webPageProfile != null) {
            m2.j("MicroMsg.AppBrandNetworkRequest", "cronet onCronetTaskCompleted profile, protocol:%s, ip:%s, port:%d", webPageProfile.protocol, webPageProfile.peerIP, Integer.valueOf(webPageProfile.port));
        } else {
            m2.j("MicroMsg.AppBrandNetworkRequest", "cronet profile is empty", null);
        }
        q qVar = this.f268761e;
        q.a(qVar, rVar);
        if (cronetTaskResult.errorCode == 0) {
            JSONObject jSONObjectD = j0.d(cronetTaskResult.getHeaderMapList(), 2);
            int i17 = cronetTaskResult.statusCode;
            if (i17 != 200) {
                m2.e("MicroMsg.AppBrandNetworkRequest", "cronet failed code: %d,url is %s", Integer.valueOf(i17), rVar.f268828c);
                if (j0.y(i17)) {
                    String str4 = cronetTaskResult.newLocation;
                    if (rVar.B) {
                        try {
                            jSONObjectD.put("Location", str4);
                        } catch (JSONException e16) {
                            m2.n("MicroMsg.AppBrandNetworkRequest", e16, "JSONException: request onCronetReceiveHeader put Location error", new Object[0]);
                        }
                        ((w51.b) this.f268758b).a(jSONObjectD, i17);
                        if (rVar.f268841p) {
                            i16 = i17;
                            m2.e("MicroMsg.AppBrandNetworkRequest", "cronet onC2CDownloadCompleted manual redirect already callback", null);
                        } else {
                            rVar.f268841p = true;
                            if (rVar.f268845t) {
                                i16 = i17;
                                this.f268761e.d(this.f268758b, "ok", "", i17, jSONObjectD, rVar.f268835j, null, j0.k(cronetTaskResult.webPageProfile), null);
                            } else {
                                i16 = i17;
                                this.f268761e.d(this.f268758b, "ok", "", i16, jSONObjectD, rVar.f268835j, null, null, null);
                            }
                        }
                    } else {
                        i16 = i17;
                        int i18 = rVar.f268833h;
                        if (!TextUtils.isEmpty(str4)) {
                            if (i18 > 0) {
                                m2.j("MicroMsg.AppBrandNetworkRequest", "cronet redirect(%d) URL(%s) to URL(%s)", Integer.valueOf(i18), rVar.f268828c, str4);
                                rVar.f268828c = str4;
                                rVar.f268833h = i18 - 1;
                                q.b(qVar, rVar);
                                return;
                            }
                            m2.s("MicroMsg.AppBrandNetworkRequest", "cronet reach the max redirect count(%d)", 15);
                            if (rVar.f268841p) {
                                m2.e("MicroMsg.AppBrandNetworkRequest", "cronet onC2CDownloadCompleted max redirect already callback", null);
                            } else {
                                rVar.f268841p = true;
                                if (rVar.f268845t) {
                                    this.f268761e.d(this.f268758b, "ok", "reach the max redirect count 15", i16, jSONObjectD, rVar.f268835j, null, j0.k(cronetTaskResult.webPageProfile), null);
                                } else {
                                    this.f268761e.d(this.f268758b, "ok", "reach the max redirect count 15", i16, jSONObjectD, rVar.f268835j, null, null, null);
                                }
                            }
                            j0.D(1095L, 1L, 1L);
                            return;
                        }
                    }
                } else {
                    i16 = i17;
                }
                j0.D(1095L, 3L, 1L);
            } else {
                i16 = i17;
            }
            Object objE = "arraybuffer".equals(rVar.f268834i) ? u3.e(cronetTaskResult.data) : v3.a(cronetTaskResult.getDataString());
            if (rVar.f268841p) {
                m2.e("MicroMsg.AppBrandNetworkRequest", "cronet onC2CDownloadCompleted if already callback", null);
            } else {
                rVar.f268841p = true;
                HashMap map = new HashMap();
                map.put("beginCGITimestamp", Long.valueOf(this.f268759c));
                map.put("CGICallbackTimestamp", Long.valueOf(System.currentTimeMillis()));
                if (rVar.f268845t) {
                    this.f268761e.d(this.f268758b, "ok", objE, cronetTaskResult.statusCode, jSONObjectD, rVar.f268835j, null, j0.k(cronetTaskResult.webPageProfile), map);
                } else {
                    this.f268761e.d(this.f268758b, "ok", objE, cronetTaskResult.statusCode, jSONObjectD, rVar.f268835j, null, null, map);
                }
            }
            System.currentTimeMillis();
            j0.D(1095L, 8L, 1L);
            ((q91.e) ((h1) uc.f.d(h1.class, true))).b(qVar.f268816i, rVar.f268839n, rVar.f268829d, rVar.f268828c, rVar.d(), cronetTaskResult.totalReceiveByte, i16, 1, rVar.c(), System.currentTimeMillis(), "", "");
        } else {
            if (rVar.f268841p) {
                m2.e("MicroMsg.AppBrandNetworkRequest", "onC2CDownloadCompleted else already callback", null);
            } else {
                rVar.f268841p = true;
                HashMap map2 = new HashMap();
                map2.put("requestURL", rVar.f268828c);
                this.f268761e.c(this.f268758b, "fail", cronetTaskResult.errorCode + ":" + cronetTaskResult.errorMsg, rVar.f268835j, null, 600001, map2);
            }
            ((q91.e) ((h1) uc.f.d(h1.class, true))).b(qVar.f268816i, rVar.f268839n, rVar.f268829d, rVar.f268828c, rVar.d(), 0L, 0, 2, rVar.c(), System.currentTimeMillis(), "", "");
            j0.D(1095L, 5L, 1L);
        }
        ((ConcurrentSkipListSet) qVar.f268810c).remove(rVar.f268835j);
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) throws IOException {
        q qVar = this.f268761e;
        u uVar = (u) qVar.f268815h.get();
        r rVar = this.f268757a;
        if (uVar != null) {
            int iOrdinal = uVar.getAppState().ordinal();
            if (!(iOrdinal == 2 || iOrdinal == 3)) {
                if (rVar.f268841p) {
                    return;
                }
                long j16 = cronetDownloadProgress.totalByte;
                n nVar = this.f268758b;
                p pVar = this.f268760d;
                if (j16 > 0) {
                    long j17 = cronetDownloadProgress.currentWriteByte;
                    if (j17 > j16) {
                        pVar.f268804a = 100;
                    } else {
                        pVar.f268804a = (int) ((100 * j17) / j16);
                    }
                    int i16 = pVar.f268805b;
                    int i17 = pVar.f268804a;
                    if (i16 != i17) {
                        ((w51.b) nVar).c(rVar.f268835j, rVar.f268828c, i17, j17, j16);
                        pVar.f268805b = pVar.f268804a;
                    }
                } else {
                    long j18 = pVar.f268806c;
                    long j19 = cronetDownloadProgress.currentWriteByte;
                    if (j18 != j19) {
                        ((w51.b) nVar).c(rVar.f268835j, rVar.f268828c, 0, j19, 0L);
                        pVar.f268806c = cronetDownloadProgress.currentWriteByte;
                    }
                }
                if (pVar.f268804a == 100) {
                    m2.j("MicroMsg.AppBrandNetworkRequest", "cronet request size %d, totalSize %d, percent = %d", Long.valueOf(cronetDownloadProgress.currentWriteByte), Long.valueOf(cronetDownloadProgress.totalByte), Integer.valueOf(pVar.f268804a));
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.AppBrandNetworkRequest", "onDownloadProgressChanged shouldStopTask fileKey:%s,taskid is %s,cronettaskid is %s", str, rVar.f268835j, rVar.f268837l);
        CronetLogic.cancelCronetTask(rVar.f268837l);
        if (rVar.f268841p) {
            m2.e("MicroMsg.AppBrandNetworkRequest", "onDownloadProgressChanged already callback", null);
        } else {
            rVar.f268841p = true;
            this.f268761e.c(this.f268758b, "fail", "fail:network interrupted error", rVar.f268835j, null, 600003, null);
        }
        q.a(qVar, rVar);
    }
}
