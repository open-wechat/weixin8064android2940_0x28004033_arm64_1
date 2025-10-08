package ep4;

import android.util.Pair;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.pluginsdk.model.app.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import cs.q0;
import oh3.l0;

/* loaded from: classes7.dex */
public final class g implements CdnLogic.DownloadCallback {
    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        StringBuilder sb6 = new StringBuilder("onC2CDownloadCompleted: ");
        sb6.append(str);
        sb6.append(", ");
        sb6.append(c2CDownloadResult != null ? Integer.valueOf(c2CDownloadResult.errorCode) : null);
        m2.j("MicroMsg.FileLanDownloadMgr", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c2CDownloadResult != null) {
            if (c2CDownloadResult.errorCode == 0) {
                oh5.l lVar = (oh5.l) h.f223018b.get(str);
                if (lVar != null) {
                    Object obj = lVar.f319907d;
                    m2.j("MicroMsg.FileLanDownloadMgr", "onC2CDownloadCompleted msgId:%s, msgSvrId:%s", Long.valueOf(((i8) obj).getMsgId()), Long.valueOf(((i8) obj).P0()));
                    if (((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).R0(((i8) obj).getMsgId(), ((i8) obj).V0()) == null) {
                        Pair pairR = c0.r((i8) obj, true);
                        m2.j("MicroMsg.FileLanDownloadMgr", "onC2CDownloadCompleted info is null, initPair:" + ((Boolean) pairR.first) + ", " + ((String) pairR.second), null);
                    }
                    l0.M((i8) obj, (String) lVar.f319908e);
                } else {
                    m2.e("MicroMsg.FileLanDownloadMgr", "onC2CDownloadCompleted pair is null", null);
                }
                ql3.f.INSTANCE.idkeyStat(1680L, 14L, 1L, false);
            } else {
                ql3.f.INSTANCE.idkeyStat(1680L, 15L, 1L, false);
            }
        }
        m2.j("MicroMsg.FileLanDownloadMgr", "cdnCallback downloadTaskMap:" + h.f223018b.size() + ", internal:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
        m2.j("MicroMsg.FileLanDownloadMgr", "onDownloadProgressChanged: " + str + ", " + j16 + ", " + j17 + ", " + z16, null);
    }
}
