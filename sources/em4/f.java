package em4;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;
import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgPreloadFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.shadow.dynamic.host.FailedException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class f implements a {

    /* renamed from: a */
    public final /* synthetic */ i f222141a;

    public f(i iVar) {
        this.f222141a = iVar;
    }

    public synchronized void a(l lVar) {
        WePkgDownloader$IWepkgUpdateCallback$RetCode wePkgDownloader$IWepkgUpdateCallback$RetCode;
        if (lVar.f222160b == 1) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(859L, 2L, 1L, false);
            String str = lVar.f222159a.f222152g;
            if (x8.K0(str)) {
                m2.e("MicroMsg.Wepkg.WepkgDownloader", "onDownloadComplete, pkgPath is null or nil", null);
                wePkgDownloader$IWepkgUpdateCallback$RetCode = WePkgDownloader$IWepkgUpdateCallback$RetCode.LOCAL_FILE_NOT_FOUND;
                g0Var.idkeyStat(859L, 4L, 1L, false);
            } else {
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                boolean zB = false;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!z7VarA.f199965f.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a()) {
                    zB = z2VarO.f199952a.B(z2VarO.f199953b);
                }
                if (zB) {
                    String str3 = lVar.f222159a.f222154i;
                    String strQ = w6.q(str);
                    if ((strQ == null ? "" : strQ).equalsIgnoreCase(str3)) {
                        wePkgDownloader$IWepkgUpdateCallback$RetCode = WePkgDownloader$IWepkgUpdateCallback$RetCode.OK;
                        g0Var.idkeyStat(859L, 5L, 1L, false);
                    } else {
                        m2.e("MicroMsg.Wepkg.WepkgDownloader", "onDownloadComplete, file.md5(%s) != net.md5(%s)", strQ, str3);
                        w6.h(str);
                        wePkgDownloader$IWepkgUpdateCallback$RetCode = WePkgDownloader$IWepkgUpdateCallback$RetCode.PKG_INTEGRITY_FAILED;
                        lVar.f222161c = 1012;
                        g0Var.idkeyStat(859L, 3L, 1L, false);
                    }
                } else {
                    m2.e("MicroMsg.Wepkg.WepkgDownloader", "onDownloadComplete, pkgPath is null or nil", null);
                    wePkgDownloader$IWepkgUpdateCallback$RetCode = WePkgDownloader$IWepkgUpdateCallback$RetCode.LOCAL_FILE_NOT_FOUND;
                    g0Var.idkeyStat(859L, 4L, 1L, false);
                }
            }
        }
        g0.INSTANCE.idkeyStat(859L, 1L, 1L, false);
        wePkgDownloader$IWepkgUpdateCallback$RetCode = WePkgDownloader$IWepkgUpdateCallback$RetCode.FAILED;
        m2.j("MicroMsg.Wepkg.WepkgDownloader", "download callback retCode:" + wePkgDownloader$IWepkgUpdateCallback$RetCode, null);
        h hVar = (h) ((ConcurrentHashMap) this.f222141a.f222143a).remove(lVar.f222159a.f222146a);
        if (hVar != null) {
            k kVar = lVar.f222159a;
            hVar.a(kVar.f222148c, kVar.f222152g, wePkgDownloader$IWepkgUpdateCallback$RetCode);
        } else {
            m2.j("MicroMsg.Wepkg.WepkgDownloader", "download callback invalid", null);
            k kVar2 = lVar.f222159a;
            com.tencent.mm.plugin.wepkg.utils.a.c("CallbackInvalid", kVar2.f222151f, kVar2.f222148c, null, -1L, 0L, null);
        }
        k kVar3 = lVar.f222159a;
        int i16 = kVar3.f222147b;
        if (i16 == 1 || i16 == 3) {
            String str4 = kVar3.f222148c;
            WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
            wepkgCrossProcessTask.f178127h = FailedException.ERROR_CODE_RELOAD_LOADER_EXCEPTION;
            wepkgCrossProcessTask.f178128i.f178158d = str4;
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                wepkgCrossProcessTask.w();
            } else {
                wepkgCrossProcessTask.e();
            }
        } else {
            String str5 = kVar3.f222148c;
            String str6 = kVar3.f222149d;
            WepkgCrossProcessTask wepkgCrossProcessTask2 = new WepkgCrossProcessTask();
            wepkgCrossProcessTask2.f178127h = WearableStatusCodes.ASSET_UNAVAILABLE;
            WepkgPreloadFile wepkgPreloadFile = wepkgCrossProcessTask2.f178131o;
            wepkgPreloadFile.f178147e = str5;
            wepkgPreloadFile.f178150h = str6;
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                wepkgCrossProcessTask2.w();
            } else {
                wepkgCrossProcessTask2.e();
            }
        }
        i.b(this.f222141a, lVar);
        d dVarA = d.a();
        String str7 = lVar.f222159a.f222146a;
        ConcurrentHashMap concurrentHashMap = dVarA.f222136a;
        if (concurrentHashMap.containsKey(str7)) {
            concurrentHashMap.remove(str7);
        }
    }
}
