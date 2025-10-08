package rn1;

import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.downloader.model.b0;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import rs1.m;

/* loaded from: classes9.dex */
public class d extends on1.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f347554d;

    public d(f fVar) {
        this.f347554d = fVar;
    }

    @Override // on1.f
    public void Ad(String str, long j16, long j17) {
        g gVar = this.f347554d.f347562h;
        if (gVar != null) {
            w wVar = (w) gVar;
            os1.a aVarE = m0.e(str);
            if (aVarE == null) {
                m2.j("MicroMsg.FileCDNDownloader", "onDownloadTaskProgressChanged, info is null", null);
                return;
            }
            boolean z16 = aVarE.field_downloadInWifi;
            b0 b0Var = wVar.f91825a;
            if (z16 && !w4.y(a3.f181960a)) {
                long j18 = aVarE.field_downloadId;
                b0Var.getClass();
                os1.a aVarC = m0.c(j18);
                if (aVarC != null) {
                    aVarC.field_downloadType = 2;
                    m0.k(aVarC);
                }
                ns1.b.e(j18, 13);
                b0Var.c(j18);
            }
            Long lValueOf = Long.valueOf(x8.r1((Long) b0Var.f91625h.get(aVarE.field_downloadUrl)));
            long jLongValue = lValueOf.longValue();
            HashMap map = b0Var.f91625h;
            if (jLongValue == 0) {
                lValueOf = Long.valueOf(j16);
                map.put(aVarE.field_downloadUrl, Long.valueOf(j16));
            }
            long jLongValue2 = j16 - lValueOf.longValue();
            if (j17 == 0) {
                m2.j("MicroMsg.FileCDNDownloader", "onDownloadTaskProgressChanged, totalDataLen = 0", null);
            } else {
                int i16 = (int) ((j16 / j17) * 100.0f);
                if ((100 * jLongValue2) / j17 >= 1) {
                    HashMap map2 = b0Var.f91626i;
                    long jK1 = x8.k1((Long) map2.get(aVarE.field_downloadUrl), aVarE.field_startTime);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    m.a(aVarE.field_downloadId, ((jLongValue2 * 1000.0f) / (jCurrentTimeMillis - jK1)) / 1048576.0f, i16);
                    map2.put(aVarE.field_downloadUrl, Long.valueOf(jCurrentTimeMillis));
                    map.put(aVarE.field_downloadUrl, Long.valueOf(j16));
                }
            }
            HashMap map3 = b0Var.f91623f;
            Long lValueOf2 = Long.valueOf(x8.r1((Long) map3.get(aVarE.field_downloadUrl)));
            Long lValueOf3 = Long.valueOf(System.currentTimeMillis());
            long jLongValue3 = lValueOf3.longValue() - lValueOf2.longValue();
            if (jLongValue3 <= 0 || jLongValue3 >= 500) {
                map3.put(aVarE.field_downloadUrl, lValueOf3);
                aVarE.field_downloadedSize = j16;
                aVarE.field_totalSize = j17;
                m0.k(aVarE);
                b0Var.f91849a.f(aVarE.field_downloadId, str, j16, j17);
                int i17 = j17 > 0 ? (int) ((j16 / j17) * 100.0f) : 0;
                b0Var.j(aVarE.field_downloadUrl, 1, i17 < 0 ? 0 : i17 > 100 ? 100 : i17, false, false);
            }
        }
    }

    @Override // on1.f
    public void v2(String str, int i16, int i17, String str2) {
        m2.j("MicroMsg.CDNDownloadClient", "onDownloadStateChange, mediaId = %s, state = %d, errCode = %d, errMsg = %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        f fVar = this.f347554d;
        if (i16 != 1) {
            fVar.h(new CDNTaskInfo(str));
        }
        g gVar = fVar.f347562h;
        if (gVar != null) {
            ((w) gVar).a(str, i16, i17, str2);
        }
    }
}
