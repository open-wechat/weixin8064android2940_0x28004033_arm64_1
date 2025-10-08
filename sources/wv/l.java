package wv;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hu0.c3;
import hu0.q1;
import hu0.w1;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

@cv4.b
/* loaded from: classes7.dex */
public class l extends bv4.w implements xv.z {
    public boolean aa(dm.l lVar) {
        w1 w1VarMa = c3.Ma();
        w1VarMa.getClass();
        if (lVar == null) {
            m2.e("MicroMsg.CdnTransportService", "addRecvTask task info is null", null);
            return false;
        }
        if (x8.K0(lVar.field_mediaId)) {
            m2.e("MicroMsg.CdnTransportService", "addRecvTask mediaId is null", null);
            return false;
        }
        if (lVar.field_fileId == null) {
            lVar.field_fileId = "";
        }
        if (lVar.field_aesKey == null) {
            lVar.field_aesKey = "";
        }
        lVar.f214948e = false;
        m2.j("MicroMsg.CdnTransportService", "addRecvTask id:%s appType:%s fileType:%s", lVar.field_mediaId, Integer.valueOf(lVar.field_appType), Integer.valueOf(lVar.field_appType));
        ((t0) t0.f344539d).h(new q1(w1VarMa, -1, lVar), "MicroMsg.Cdn.ThreadName");
        return true;
    }

    public boolean da(dm.l lVar) {
        w1 w1VarMa = c3.Ma();
        w1VarMa.getClass();
        if (lVar == null) {
            m2.e("MicroMsg.CdnTransportService", "addRecvTask task info is null", null);
            return false;
        }
        if (x8.K0(lVar.field_mediaId)) {
            m2.e("MicroMsg.CdnTransportService", "addRecvTask mediaId is null", null);
            return false;
        }
        if (lVar.field_fileId == null) {
            lVar.field_fileId = "";
        }
        if (lVar.field_aesKey == null) {
            lVar.field_aesKey = "";
        }
        lVar.f214948e = false;
        m2.j("MicroMsg.CdnTransportService", "CdnTransportService cdn thread run %s", lVar.field_mediaId);
        ((LinkedList) w1VarMa.f265156q).add(lVar.field_mediaId);
        ((HashMap) w1VarMa.f265157r).put(lVar.field_mediaId, lVar);
        w1VarMa.j(false);
        return true;
    }

    public boolean fa(dm.l lVar) {
        return c3.Ma().c(lVar);
    }

    public boolean ga(String str) {
        w1 w1VarMa = c3.Ma();
        dm.l lVar = (dm.l) ((ConcurrentHashMap) w1VarMa.f265158s).remove(str);
        if (lVar != null) {
            int i16 = lVar.field_fileType;
            if (i16 == 30001 || i16 == 30003 || i16 == 30007 || i16 == 31000) {
                c3.Ka().s(str);
            } else if (lVar.F) {
                c3.Ka().getClass();
                m2.j("MicroMsg.CdnTransportEngine", "stopGamePackageDownload: mediaid:" + str, null);
                CdnLogic.cancelTask(str);
            } else {
                c3.Ka().getClass();
                CdnLogic.cancelTask(str);
            }
            ql3.f fVar = ql3.f.INSTANCE;
            Integer numValueOf = Integer.valueOf(lVar.field_fileType);
            boolean z16 = x8.f182599a;
            fVar.c(10769, -10002, numValueOf, Long.valueOf(System.currentTimeMillis() - lVar.field_startTime));
        }
        ((HashMap) w1VarMa.f265157r).remove(str);
        ((HashMap) w1VarMa.f265159t).remove(str);
        m2.j("MicroMsg.CdnTransportService", "summersafecdn cdntra cancelRecvTask mediaid:%s mapremove:%s engine ret:%d", str, lVar, 0);
        return true;
    }

    public boolean ma(String str) {
        c3.Ma().e(str);
        return true;
    }

    public boolean sa(int i16) {
        return c3.Ma().k(i16);
    }
}
