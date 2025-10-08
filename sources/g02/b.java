package g02;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.mmdata.rpt.FavCdnDownloadQualityStruct;
import com.tencent.mm.pluginsdk.model.t1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.Iterator;
import java.util.LinkedList;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import vz1.s1;
import vz1.u3;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes10.dex */
public class b extends ug0.g {

    /* renamed from: f */
    public final oh5.g f234560f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f234560f = oh5.h.a(new a(service));
    }

    public final void I3(s1 cdnInfo) {
        kotlin.jvm.internal.o.g(cdnInfo, "cdnInfo");
        int i16 = cdnInfo.field_type;
        if (i16 == 0) {
            o1.J0(cdnInfo);
        } else if (i16 == 1) {
            o1.G0(cdnInfo);
        }
    }

    public final boolean J3(tl0 tl0Var, s1 s1Var) {
        LinkedList<zk0> linkedList;
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            return false;
        }
        for (zk0 zk0Var : linkedList) {
            if (kotlin.jvm.internal.o.b(s1Var.field_dataId, zk0Var.T)) {
                zk0Var.d0(s1Var.field_cdnKey);
                zk0Var.e0(s1Var.field_cdnUrl);
                m2.j("MicroMsg.Fav.BaseFavCdnServiceFSC", "klem onCdnTranFinish nest data key and url updated, md5:%s, cdnUrl:%s", s1Var.field_dataId, s1Var.field_cdnUrl);
                return true;
            }
            if (kotlin.jvm.internal.o.b(s1Var.field_dataId, o1.T(zk0Var.T))) {
                zk0Var.f0(s1Var.field_cdnKey);
                zk0Var.g0(s1Var.field_cdnUrl);
                m2.j("MicroMsg.Fav.BaseFavCdnServiceFSC", "klem onCdnTranFinish nest thumb key and url updated, md5:%s, cdnUrl:%s", s1Var.field_dataId, s1Var.field_cdnUrl);
                return true;
            }
            if (o1.c0(zk0Var.I) && J3(zk0Var.f416102p2, s1Var)) {
                u3 u3Var = (u3) bv4.n0.c(u3.class);
                tl0 tl0Var2 = zk0Var.f416102p2;
                String str = tl0Var2 != null ? tl0Var2.f410846q : null;
                if (str == null) {
                    str = "";
                }
                String str2 = tl0Var2 != null ? tl0Var2.f410848s : null;
                String str3 = str2 != null ? str2 : "";
                kotlin.jvm.internal.o.f(tl0Var2, "getProtoItem(...)");
                zk0Var.E0(((t1) u3Var).aa(str, str3, tl0Var2, zk0Var.I));
                return true;
            }
        }
        return false;
    }

    public final int K3(s1 info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        if (info.field_totalLen > 26214400) {
            return CdnLogic.kMediaTypeFavoriteBigFile;
        }
        if ((info.field_extFlag & 1) == 0) {
            return i16;
        }
        m2.s("MicroMsg.Fav.BaseFavCdnServiceFSC", "NEED To Exchange Type, defType %d", Integer.valueOf(i16));
        return 10002 == i16 ? 10001 : 10002;
    }

    public final LifecycleScope L3() {
        return (LifecycleScope) ((oh5.n) this.f234560f).getValue();
    }

    public final void M3(s1 cdnInfo, dm.g completeResult) {
        kotlin.jvm.internal.o.g(cdnInfo, "cdnInfo");
        kotlin.jvm.internal.o.g(completeResult, "completeResult");
        if (((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta() == null) {
            m2.e("MicroMsg.Fav.BaseFavCdnServiceFSC", "klem onCdnTranFinish getFavItemInfoStorage null!", null);
            return;
        }
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(cdnInfo.field_favLocalId);
        if (d2VarV == null) {
            m2.e("MicroMsg.Fav.BaseFavCdnServiceFSC", "klem onCdnTranFinish item info null!", null);
            return;
        }
        Iterator it = d2VarV.field_favProto.f410838f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zk0 zk0Var = (zk0) it.next();
            if (kotlin.jvm.internal.o.b(cdnInfo.field_dataId, zk0Var.T)) {
                zk0Var.d0(cdnInfo.field_cdnKey);
                zk0Var.e0(cdnInfo.field_cdnUrl);
                if (cdnInfo.field_type == 0) {
                    if (cdnInfo.field_dataType == 4) {
                        m2.j("MicroMsg.Fav.BaseFavCdnServiceFSC", "video stream, id:%s", completeResult.field_videoFileId);
                        zk0Var.W0(completeResult.field_videoFileId);
                    }
                }
                d2VarV.field_xml = d2.O0(d2VarV);
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2VarV, d4.COL_LOCALID);
                m2.j("MicroMsg.Fav.BaseFavCdnServiceFSC", "klem onCdnTranFinish data key and url updated, md5:%s, cdnUrl:%s", cdnInfo.field_dataId, cdnInfo.field_cdnUrl);
            } else {
                if (kotlin.jvm.internal.o.b(cdnInfo.field_dataId, o1.T(zk0Var.T))) {
                    zk0Var.f0(cdnInfo.field_cdnKey);
                    zk0Var.g0(cdnInfo.field_cdnUrl);
                    d2VarV.field_xml = d2.O0(d2VarV);
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2VarV, d4.COL_LOCALID);
                    m2.j("MicroMsg.Fav.BaseFavCdnServiceFSC", "klem onCdnTranFinish thumb key and url updated, md5:%s, cdnUrl:%s", cdnInfo.field_dataId, cdnInfo.field_cdnUrl);
                    break;
                }
                if (o1.c0(zk0Var.I) && J3(zk0Var.f416102p2, cdnInfo)) {
                    u3 u3Var = (u3) bv4.n0.c(u3.class);
                    tl0 tl0Var = zk0Var.f416102p2;
                    String str = tl0Var != null ? tl0Var.f410846q : null;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = tl0Var != null ? tl0Var.f410848s : null;
                    String str3 = str2 != null ? str2 : "";
                    kotlin.jvm.internal.o.f(tl0Var, "getProtoItem(...)");
                    zk0Var.E0(((t1) u3Var).aa(str, str3, tl0Var, zk0Var.I));
                    d2VarV.field_xml = d2.O0(d2VarV);
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().update(d2VarV, d4.COL_LOCALID);
                }
            }
        }
        I3(cdnInfo);
    }

    public final void N3(int i16, String dataId, boolean z16, int i17, int i18) {
        kotlin.jvm.internal.o.g(dataId, "dataId");
        m2.j("MicroMsg.Fav.BaseFavCdnServiceFSC", "[reportFavCdnDownloadQuality]: dataType: " + i16 + ", dataId: " + dataId + ", isThumb: " + z16 + ", retCode: " + i17 + ", retryCount: " + i18, null);
        FavCdnDownloadQualityStruct favCdnDownloadQualityStruct = new FavCdnDownloadQualityStruct();
        favCdnDownloadQualityStruct.f53455d = (long) i16;
        favCdnDownloadQualityStruct.f53456e = favCdnDownloadQualityStruct.b("dataId", dataId, true);
        favCdnDownloadQualityStruct.f53457f = z16 ? 1L : 0L;
        favCdnDownloadQualityStruct.f53458g = i17;
        favCdnDownloadQualityStruct.f53459h = i18;
        favCdnDownloadQualityStruct.k();
    }

    public final void O3(long j16) {
        ql3.f.INSTANCE.idkeyStat(1927L, j16, 1L, false);
    }
}
