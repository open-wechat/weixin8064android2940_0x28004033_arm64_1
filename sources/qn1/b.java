package qn1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import dm.f;
import dm.g;
import dm.l;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f338157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f338158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f338159f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f338160g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f338161h;

    public b(d dVar, String str, f fVar, boolean z16, g gVar) {
        this.f338161h = dVar;
        this.f338157d = str;
        this.f338158e = fVar;
        this.f338159f = z16;
        this.f338160g = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f338161h;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) dVar.f338168f;
        String str = this.f338157d;
        l lVar = (l) concurrentHashMap.get(str);
        if (lVar == null) {
            m2.e("MicroMsg.CdnDownloadNativeService", " task in jni get info failed mediaid:%s", str);
            return;
        }
        f fVar = this.f338158e;
        if (fVar != null) {
            fVar.f214921a = str;
            Long lValueOf = Long.valueOf(fVar.field_toltalLength);
            Long lValueOf2 = Long.valueOf(fVar.field_finishedLength);
            Boolean boolValueOf = Boolean.valueOf(fVar.field_mtlnotify);
            Boolean boolValueOf2 = Boolean.valueOf(lVar.f214948e);
            Boolean boolValueOf3 = Boolean.valueOf(fVar.field_isUploadTask);
            boolean z16 = this.f338159f;
            m2.j("MicroMsg.CdnDownloadNativeService", "MTL: total:%d, cur:%d, mtl:%b, isSend:%b, isUploadTask:%b(%b)", lValueOf, lValueOf2, boolValueOf, boolValueOf2, boolValueOf3, Boolean.valueOf(z16));
            if (z16 != lVar.f214948e) {
                return;
            }
        }
        g gVar = this.f338160g;
        if (gVar != null) {
            gVar.f214923a = str;
        }
        if (lVar.f214949f != null) {
            boolean z17 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (gVar == null && fVar != null && !fVar.field_mtlnotify && w4.m(a3.f181960a) == -1) {
                return;
            }
            lVar.field_lastProgressCallbackTime = jCurrentTimeMillis;
            lVar.f214949f.N5(this.f338157d, 0, this.f338158e, this.f338160g, lVar.field_onlycheckexist);
        }
        dVar.getClass();
        if (fVar == null || fVar.field_finishedLength == fVar.field_toltalLength) {
            ((ConcurrentHashMap) dVar.f338169g).remove(str);
        }
        if (gVar != null) {
            ((ConcurrentHashMap) dVar.f338168f).remove(str);
            if (gVar.field_retCode == -5103011) {
                m2.j("MicroMsg.CdnDownloadNativeService", "summersafecdn ERR_VALIDATE_AUTHKEY", null);
                g0.INSTANCE.idkeyStat(546L, 4L, 1L, true);
                dVar.d().keep_OnRequestDoGetCdnDnsInfo(999);
            }
        }
    }

    public String toString() {
        return super.toString() + "|callback";
    }
}
