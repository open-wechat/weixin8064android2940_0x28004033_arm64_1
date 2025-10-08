package fj;

import bv4.n0;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiCallbackData;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiData;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiPullData;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiReportData;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cw3.c0;
import dj.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import rq3.t;
import wq4.bv4;
import wq4.cv4;
import wq4.dd5;
import wq4.ed5;
import wq4.k03;
import wq4.l03;
import wq4.v4;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lfj/e;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/advertise/cgi/MagicAdIPCCgiData;", "Lcom/tencent/mm/advertise/cgi/MagicAdIPCCgiCallbackData;", "<init>", "()V", "fj/a", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class e implements com.tencent.mm.ipcinvoker.i<MagicAdIPCCgiData, MagicAdIPCCgiCallbackData> {
    public final a a(MagicAdIPCCgiReportData magicAdIPCCgiReportData, v4 v4Var) {
        f0 f0Var;
        a aVar = new a(null, 0, 3, null);
        int iOrdinal = magicAdIPCCgiReportData.f50508d.ordinal();
        if (iOrdinal == 0) {
            com.tencent.mm.protobuf.g byteString = v4Var.getByteString(3);
            o.f(byteString, "getApurl(...)");
            aVar.f229612a = byteString;
        } else if (iOrdinal == 1) {
            com.tencent.mm.protobuf.g byteString2 = v4Var.getByteString(2);
            o.f(byteString2, "getRl(...)");
            aVar.f229612a = byteString2;
        }
        if (magicAdIPCCgiReportData.f50508d == e0.f211826h) {
            Integer num = magicAdIPCCgiReportData.f50511g;
            if (num != null) {
                aVar.f229613b = num.intValue();
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MagicAdCommonFeatureService", "processReportData fail, reject reason not found", null);
                return null;
            }
        }
        return aVar;
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        MagicAdIPCCgiPullData magicAdIPCCgiPullData;
        MagicAdIPCCgiData ipcData = (MagicAdIPCCgiData) obj;
        o.g(ipcData, "ipcData");
        f fVar = ipcData.f50504d;
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            MagicAdIPCCgiReportData magicAdIPCCgiReportData = ipcData.f50506f;
            if (magicAdIPCCgiReportData != null) {
                v4 v4Var = new v4();
                byte[] bArr = magicAdIPCCgiReportData.f50510f;
                if (bArr == null) {
                    v4Var = null;
                } else {
                    try {
                        v4Var.parseFrom(bArr);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                if (v4Var == null) {
                    m2.e("MagicAdCommonFeatureService", "reportAd, adInfo parse error", null);
                    return;
                }
                String string = v4Var.getString(5);
                pj.g gVar = pj.g.f327727a;
                o.d(string);
                boolean z16 = pj.b.f327722a[gVar.b(string).ordinal()] == 1;
                f0 f0Var = f0.f319900a;
                e0 e0Var = magicAdIPCCgiReportData.f50508d;
                String str = magicAdIPCCgiReportData.f50509e;
                if (z16) {
                    bv4 bv4Var = new bv4();
                    bv4Var.set(1, Integer.valueOf(e0Var.f211831d));
                    bv4Var.set(3, Long.valueOf(x8.E1(str)));
                    bv4Var.set(4, v4Var.getByteString(1));
                    bv4Var.set(5, v4Var.getString(5));
                    bv4Var.set(6, v4Var.getString(22));
                    m2.j("MagicAdCommonFeatureService", "try reportAd(pay) cgi, aid: " + str + ", reportType: " + e0Var, null);
                    a aVarA = a(magicAdIPCCgiReportData, v4Var);
                    if (aVarA != null) {
                        bv4Var.set(2, aVarA.f229612a);
                        bv4Var.set(7, Integer.valueOf(aVarA.f229613b));
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        m2.e("MagicAdCommonFeatureService", "reportAd(pay), process data fail", null);
                        return;
                    }
                    l lVar = new l();
                    lVar.f66577d = 16858;
                    lVar.f66576c = "/cgi-bin/mmpay-bin/mkt/reportmmads";
                    lVar.f66574a = bv4Var;
                    lVar.f66575b = new cv4();
                    com.tencent.mm.modelbase.o oVarA = lVar.a();
                    com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
                    iVar.k(oVarA);
                    iVar.j().K(new d(magicAdIPCCgiReportData));
                    return;
                }
                dd5 dd5Var = new dd5();
                dd5Var.set(1, Integer.valueOf(e0Var.f211831d));
                dd5Var.set(3, Long.valueOf(x8.E1(str)));
                dd5Var.set(4, v4Var.getByteString(1));
                dd5Var.set(5, string);
                dd5Var.set(6, v4Var.getString(22));
                m2.j("MagicAdCommonFeatureService", "try report cgi, aid: " + str + ", reportType: " + e0Var, null);
                a aVarA2 = a(magicAdIPCCgiReportData, v4Var);
                if (aVarA2 != null) {
                    dd5Var.set(2, aVarA2.f229612a);
                    dd5Var.set(7, Integer.valueOf(aVarA2.f229613b));
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.e("MagicAdCommonFeatureService", "reportAd, process data fail", null);
                    return;
                }
                l lVar2 = new l();
                lVar2.f66577d = 24079;
                lVar2.f66576c = "/cgi-bin/micromsg-bin/mmadsreport";
                lVar2.f66574a = dd5Var;
                lVar2.f66575b = new ed5();
                com.tencent.mm.modelbase.o oVarA2 = lVar2.a();
                com.tencent.mm.modelbase.i iVar2 = new com.tencent.mm.modelbase.i();
                iVar2.k(oVarA2);
                iVar2.j().K(new c(magicAdIPCCgiReportData));
                return;
            }
        } else if (iOrdinal == 1 && (magicAdIPCCgiPullData = ipcData.f50505e) != null) {
            k03 k03Var = new k03();
            k03Var.set(1, "Mozilla/5.0 (iPhone; CPU iPhone OS 11_2 like Mac OS X) AppleWebKit/604.4.7 (KHTML, like Gecko) Mobile/15C114 MicroMessenger/7.0.13(0x17000d2a) NetType/WIFI Language/zh_CN");
            ((t) ((c0) n0.c(c0.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getCommonDeviceId", "com.tencent.mm.plugin.sns.ad.SnsAdService");
            String strB = xq3.b.b();
            SnsMethodCalculate.markEndTimeMs("getCommonDeviceId", "com.tencent.mm.plugin.sns.ad.SnsAdService");
            k03Var.set(2, strB);
            String str2 = magicAdIPCCgiPullData.f50507d;
            k03Var.set(4, com.tencent.mm.protobuf.g.c(str2));
            m2.j("MagicAdCommonFeatureService", "try cgi request, posIds: " + str2, null);
            l lVar3 = new l();
            lVar3.f66577d = 20712;
            lVar3.f66576c = "/cgi-bin/micromsg-bin/mmgetads";
            lVar3.f66574a = k03Var;
            lVar3.f66575b = new l03();
            com.tencent.mm.modelbase.o oVarA3 = lVar3.a();
            com.tencent.mm.modelbase.i iVar3 = new com.tencent.mm.modelbase.i();
            iVar3.k(oVarA3);
            iVar3.j().K(new b(rVar, this));
            return;
        }
        m2.e("MagicAdCommonFeatureService", "input data not match, action: " + fVar, null);
    }
}
