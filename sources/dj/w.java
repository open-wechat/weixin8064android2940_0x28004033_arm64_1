package dj;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiData;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiReportData;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.repairer.config.ad.RepairerConfigCommonAdServiceUseMockData;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import cw3.p0;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;
import wq4.v4;

@cv4.b
/* loaded from: classes7.dex */
public final class w extends bv4.w implements ej.i {

    /* renamed from: d */
    public final ConcurrentHashMap f211880d = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:211:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0280 A[PHI: r5
  0x0280: PHI (r5v39 java.lang.String) = (r5v38 java.lang.String), (r5v64 java.lang.String), (r5v64 java.lang.String) binds: [B:234:0x025f, B:239:0x0277, B:241:0x027d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0311  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ej.m aa(dj.b0 r27) {
        /*
            Method dump skipped, instructions count: 1047
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dj.w.aa(dj.b0):ej.m");
    }

    public void da(String aid) {
        kotlin.jvm.internal.o.g(aid, "aid");
        m2.j("MagicAdCommonFeatureService", "handleAdFeedbackClose, aid: ".concat(aid), null);
        ej.i.Bg(this, aid, e0.f211825g, null, 4, null);
        v4 v4VarA = nj.b.f311830a.a(aid);
        if (v4VarA == null) {
            m2.e("MagicAdCommonFeatureService", "handleAdFeedbackClose, ad not found", null);
            return;
        }
        String string = v4VarA.getString(5);
        kotlin.jvm.internal.o.d(string);
        String strConcat = "magicAd-feedback-".concat(string);
        r4 r4Var = nj.b.f311831b;
        r4Var.C(strConcat, true);
        m2.j("AdCommonFeatureMAP", "set feedback for posId: ".concat(string), null);
        r4Var.remove("magicAd-adsInfo-".concat(aid));
        m2.j("AdCommonFeatureMAP", "reset adInfo, aid: ".concat(aid), null);
        r4Var.remove("magicAd-posAid-".concat(string));
    }

    public void fa(String aid, ej.o oVar, ej.l lVar) {
        Context context;
        boolean zA;
        Intent intent;
        kotlin.jvm.internal.o.g(aid, "aid");
        m2.j("MagicAdCommonFeatureService", "handleAdOpen, aid: ".concat(aid), null);
        ej.i.Bg(this, aid, e0.f211824f, null, 4, null);
        v4 v4VarA = nj.b.f311830a.a(aid);
        if (v4VarA == null) {
            m2.e("MagicAdCommonFeatureService", "handleAdOpen, adInfo not found", null);
            return;
        }
        if (oVar == null || (context = oVar.f221740c) == null) {
            context = a3.f181960a;
        }
        Context context2 = context;
        com.tencent.mm.protobuf.g byteString = v4VarA.getByteString(14);
        String strI = byteString != null ? byteString.i() : null;
        pj.g gVar = pj.g.f327727a;
        long j16 = v4VarA.getLong(15);
        if (strI != null ? zc1.b.b(a3.f181960a, strI) : false) {
            zA = gVar.a(strI, j16);
        } else {
            m2.j("MagicAdCommonUtils", "checkPkgInstalledAndVersionOk, pkg not found, pkg: " + strI, null);
            zA = false;
        }
        if (zA) {
            com.tencent.mm.protobuf.g byteString2 = v4VarA.getByteString(12);
            String strI2 = byteString2 != null ? byteString2.i() : null;
            if (strI2 == null) {
                m2.e("MagicAdCommonFeatureService", "handleAdOpen, try open, but schemeUrl is empty", null);
                return;
            }
            if (oVar == null || (intent = oVar.f221739b) == null) {
                intent = new Intent("android.intent.action.VIEW", Uri.parse(strI2));
            }
            intent.setPackage(strI);
            intent.addFlags(268435456);
            Bundle bundle = new Bundle();
            bundle.putString("scheme", strI2);
            intent.putExtra("EXTRA_AD_INFO", bundle);
            m2.j("MagicAdCommonFeatureService", "handleAdOpen try open, pkg: " + strI + ", appId: " + String.valueOf(v4VarA.getLong(13)) + ", schemeUrl: " + strI2 + ", appName: \u817e\u8baf\u5143\u5b9d", null);
            ((t0) t0.f344539d).B(new p(context2, intent, "\u817e\u8baf\u5143\u5b9d", oVar, lVar, this, aid));
            return;
        }
        com.tencent.mm.protobuf.g byteString3 = v4VarA.getByteString(18);
        long jE1 = x8.E1(byteString3 != null ? byteString3.i() : null);
        com.tencent.mm.protobuf.g byteString4 = v4VarA.getByteString(19);
        String strI3 = byteString4 != null ? byteString4.i() : null;
        if (strI3 == null) {
            strI3 = "";
        }
        String string = v4VarA.getString(0);
        String string2 = v4VarA.getString(5);
        b0 b0VarB = gVar.b(string2 != null ? string2 : "");
        m2.j("MagicAdCommonFeatureService", "open install page, canvasId: " + jE1 + ", dynamicInfo; " + strI3, null);
        p0 p0Var = new p0();
        p0Var.f206606g = strI3;
        String adPosId = b0VarB.f211808d;
        kotlin.jvm.internal.o.g(adPosId, "adPosId");
        b0 b0Var = b0.f211800g;
        int i16 = kotlin.jvm.internal.o.b(adPosId, "3129000639557638") ? 34 : kotlin.jvm.internal.o.b(adPosId, "9149505629256890") ? 36 : kotlin.jvm.internal.o.b(adPosId, "6149404629250842") ? 37 : kotlin.jvm.internal.o.b(adPosId, "1129709619951853") ? 38 : kotlin.jvm.internal.o.b(adPosId, "6149005689753884") ? 39 : kotlin.jvm.internal.o.b(adPosId, "8199405689756825") ? 40 : 0;
        if (i16 == 0) {
            m2.s("MagicAdCommonFeatureService", "get openAdCanvas source, but not found, posId: " + b0VarB, null);
        }
        p0Var.f206604e = i16;
        if (pj.b.f327722a[b0VarB.ordinal()] == 1) {
            p0Var.f206613n = false;
        }
        ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).aa(context2, jE1, string, p0Var);
        ej.i.Bg(this, aid, e0.f211827i, null, 4, null);
        if (lVar != null) {
            lVar.onJumpDownloadPage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ga(java.util.List r28, dj.c0 r29) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dj.w.ga(java.util.List, dj.c0):void");
    }

    public final void ma(String str, v4 v4Var, Long l16) {
        com.tencent.mm.protobuf.g byteString;
        nj.b bVar = nj.b.f311830a;
        String strB = bVar.b(str);
        if (!x8.K0(strB)) {
            nj.b.f311831b.remove("magicAd-adsInfo-".concat(strB));
            m2.j("AdCommonFeatureMAP", "reset adInfo, aid: ".concat(strB), null);
        }
        if (l16 != null) {
            long jLongValue = l16.longValue();
            pj.g gVar = pj.g.f327727a;
            String str2 = z9.f182649a;
            long j16 = ((IPCLong) com.tencent.mm.ipcinvoker.extension.l.b(str2, new IPCVoid(), pj.a.class)).f64405d + (jLongValue * 1000);
            long j17 = ((IPCLong) com.tencent.mm.ipcinvoker.extension.l.b(str2, new IPCVoid(), pj.a.class)).f64405d;
            bVar.c(j16, str);
        }
        String strI = (v4Var == null || (byteString = v4Var.getByteString(6)) == null) ? null : byteString.i();
        if (v4Var == null || strI == null) {
            m2.j("MagicAdCommonFeatureService", "innerSaveAdsInfo, clean adsInfo, posId: ".concat(str), null);
            nj.b.f311831b.remove("magicAd-posAid-".concat(str));
            return;
        }
        m2.j("MagicAdCommonFeatureService", "innerSaveAdsInfo, override adsInfo, aid: " + strI + ", posId: " + str, null);
        String strConcat = "magicAd-feedback-".concat(str);
        r4 r4Var = nj.b.f311831b;
        r4Var.C(strConcat, false);
        m2.j("AdCommonFeatureMAP", "set feedback for posId: ".concat(str), null);
        byte[] byteArray = v4Var.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        r4Var.D("magicAd-adsInfo-".concat(strI), byteArray);
        m2.j("AdCommonFeatureMAP", "Ad info (byte array) set for aid: ".concat(strI), null);
        m2.j("AdCommonFeatureMAP", "Ad info set for aid: ".concat(strI), null);
        r4Var.A("magicAd-posAid-".concat(str), strI);
        m2.j("AdCommonFeatureMAP", "Aid set to " + strI + " for posId: " + str, null);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        pj.g gVar = pj.g.f327727a;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigCommonAdServiceUseMockData()) == 1) {
            ys4.c.d(ij.a.f270436a, new t(this));
        } else {
            m2.j("MagicAdCommonFeatureService", "onCreate", null);
            ProcessUIResumedStateOwner.INSTANCE.addLifecycleCallback(new u(this));
        }
    }

    public void sa(String aid, e0 reportType, hj.a aVar) {
        a0 a0Var;
        a0 a0Var2;
        kotlin.jvm.internal.o.g(aid, "aid");
        kotlin.jvm.internal.o.g(reportType, "reportType");
        m2.j("MagicAdCommonFeatureService", "reportAd, aid: " + aid + ", reportType: " + reportType, null);
        v4 v4VarA = nj.b.f311830a.a(aid);
        if (v4VarA == null) {
            m2.s("MagicAdCommonFeatureService", "reportAd, adInfo not found, aid: ".concat(aid), null);
            return;
        }
        String string = v4VarA.getString(5);
        Integer numValueOf = aVar instanceof hj.b ? Integer.valueOf(((hj.b) aVar).f262042a.f211822d) : null;
        pj.g gVar = pj.g.f327727a;
        switch (reportType.ordinal()) {
            case 0:
                a0Var = a0.f211791m;
                a0Var2 = a0Var;
                break;
            case 1:
                a0Var = a0.f211792n;
                a0Var2 = a0Var;
                break;
            case 2:
                a0Var = a0.f211793o;
                a0Var2 = a0Var;
                break;
            case 3:
                a0Var = a0.f211786e;
                a0Var2 = a0Var;
                break;
            case 4:
                a0Var = a0.f211794p;
                a0Var2 = a0Var;
                break;
            case 5:
                a0Var = a0.f211795q;
                a0Var2 = a0Var;
                break;
            case 6:
                a0Var = a0.f211796r;
                a0Var2 = a0Var;
                break;
            default:
                a0Var2 = null;
                break;
        }
        if (a0Var2 != null) {
            if (a0Var2 == a0.f211786e) {
                kotlin.jvm.internal.o.d(string);
                z[] zVarArr = z.f211885d;
                mj.b.a(a0Var2, string, aid, 4, String.valueOf(numValueOf), String.valueOf(v4VarA.getInteger(21)));
            } else {
                kotlin.jvm.internal.o.d(string);
                mj.b.b(a0Var2, string, aid, 0, null, null, 56, null);
            }
        }
        try {
            byte[] byteArray = v4VarA.toByteArray();
            if (byteArray == null) {
                m2.e("MagicAdCommonFeatureService", "reportAd, serialize adsInfo fail, result is empty", null);
            } else {
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new MagicAdIPCCgiData(fj.f.f229617d, null, new MagicAdIPCCgiReportData(reportType, aid, byteArray, numValueOf), 2, null), fj.e.class, new v(aid, reportType));
            }
        } catch (Exception e16) {
            m2.e("MagicAdCommonFeatureService", "reportAd, serialize adsInfo fail, errMsg: " + e16.getMessage(), null);
        }
    }

    public ej.m ya(b0 posId, byte[] adInfo) {
        kotlin.jvm.internal.o.g(posId, "posId");
        kotlin.jvm.internal.o.g(adInfo, "adInfo");
        v4 v4Var = new v4();
        try {
            v4Var.parseFrom(adInfo);
        } catch (Exception e16) {
            m2.m("safeParser", "", e16);
            v4Var = null;
        }
        if (v4Var == null) {
            m2.e("MagicAdCommonFeatureService", "saveAdInfo, but adInfo parse error", null);
            a0 a0Var = a0.f211787f;
            String str = posId.f211808d;
            f0[] f0VarArr = f0.f211833d;
            mj.b.b(a0Var, str, "", 2, null, null, 48, null);
            return null;
        }
        if (v4Var.getByteString(6) == null) {
            m2.e("MagicAdCommonFeatureService", "saveAdInfo, but aid is empty", null);
            a0 a0Var2 = a0.f211787f;
            String str2 = posId.f211808d;
            f0[] f0VarArr2 = f0.f211833d;
            mj.b.b(a0Var2, str2, "", 1, null, null, 48, null);
            return null;
        }
        String string = v4Var.getString(5);
        String str3 = posId.f211808d;
        if (!kotlin.jvm.internal.o.b(str3, string)) {
            m2.e("MagicAdCommonFeatureService", "saveAdInfo, but posId not match, input: " + str3 + ", info: " + string, null);
            a0 a0Var3 = a0.f211787f;
            String str4 = posId.f211808d;
            String string2 = v4Var.getByteString(6).toString();
            f0[] f0VarArr3 = f0.f211833d;
            mj.b.b(a0Var3, str4, string2, 3, null, null, 48, null);
            return null;
        }
        m2.j("MagicAdCommonFeatureService", "saveAdInfo, posId: " + posId, null);
        ma(str3, v4Var, null);
        ej.m mVarAa = aa(posId);
        if (mVarAa != null) {
            m2.j("MagicAdCommonFeatureService", "saveAdInfo, reportSuccess, posId: " + posId, null);
            a0 a0Var4 = a0.f211787f;
            String str5 = posId.f211808d;
            String str6 = mVarAa.f221725a;
            f0[] f0VarArr4 = f0.f211833d;
            mj.b.b(a0Var4, str5, str6, 0, null, null, 48, null);
        }
        return mVarAa;
    }
}
