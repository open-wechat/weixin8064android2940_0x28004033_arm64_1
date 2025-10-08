package ec3;

import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.g4;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase;
import com.tencent.wechat.aff.newlife.FinderBaseRequest;
import com.tencent.wechat.aff.newlife.FinderRedDotCtrlInfo;
import com.tencent.wechat.aff.newlife.FinderSyncClientInfo;
import com.tencent.wechat.aff.newlife.FinderTipsShowInfo;
import com.tencent.wechat.aff.newlife.LongVideoClientInfo;
import com.tencent.wechat.aff.newlife.SourceInfo;
import com.tencent.wechat.aff.newlife.SyncLocation;
import d05.u;
import dz0.w6;
import f60.a0;
import f60.w;
import g32.i4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import nt0.kc;
import pp2.f5;
import pp2.p;
import pp2.z8;
import to2.c0;
import wb3.b0;
import we2.u0;
import wq4.g10;
import wq4.kr2;
import wq4.rq0;
import wq4.ta5;
import yt4.e1;
import yt4.g0;
import yt4.h0;

/* loaded from: classes9.dex */
public final class a implements AffFinderCppToNativeManagerBase {
    @Override // com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase
    public FinderTipsShowInfo findShowInfoByPath(String str) {
        try {
            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
            if (str == null) {
                str = "";
            }
            kr2 kr2VarG0 = z8VarKe.G0(str);
            if (kr2VarG0 != null) {
                FinderTipsShowInfo from = new FinderTipsShowInfo().parseFrom(kr2VarG0.toByteArray());
                o.f(from, "parseFrom(...)");
                return from;
            }
        } catch (Exception unused) {
        }
        FinderTipsShowInfo finderTipsShowInfoBuild = FinderTipsShowInfo.newBuilder().build();
        o.f(finderTipsShowInfoBuild, "build(...)");
        return finderTipsShowInfoBuild;
    }

    @Override // com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase
    public FinderBaseRequest getFinderBaseReq(int i16, int i17, int i18) {
        FinderBaseRequest finderBaseRequest = new FinderBaseRequest();
        ((b0) ((w) n0.c(w.class))).getClass();
        rq0 rq0VarA = i4.f235504a.a(i18);
        rq0VarA.set(1, Integer.valueOf(i17));
        rq0VarA.set(4, new g10());
        g10 g10Var = (g10) rq0VarA.getCustom(4);
        if (g10Var != null) {
            a0 a0Var = a0.f226061a;
            String debugInfo = "genNewLifeFinderBaseRequest[" + i17 + '-' + i18 + ']';
            o.g(debugInfo, "debugInfo");
            m2.k();
            String str = (String) ((HashMap) a0.f226064d).get(Integer.valueOf(i16));
            if (str == null) {
                str = a0.f226062b;
            }
            g10Var.set(0, str);
        }
        FinderBaseRequest from = finderBaseRequest.parseFrom(rq0VarA.toByteArray());
        o.f(from, "parseFrom(...)");
        return from;
    }

    @Override // com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase
    public FinderRedDotCtrlInfo getFinderCtrlInfoByKeyPath(String str) {
        try {
            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
            if (str == null) {
                str = "";
            }
            ra raVarI0 = z8VarKe.I0(str);
            if (raVarI0 != null) {
                FinderRedDotCtrlInfo from = new FinderRedDotCtrlInfo().parseFrom(raVarI0.field_ctrInfo.toByteArray());
                o.f(from, "parseFrom(...)");
                return from;
            }
        } catch (Exception unused) {
        }
        FinderRedDotCtrlInfo finderRedDotCtrlInfoBuild = FinderRedDotCtrlInfo.newBuilder().build();
        o.f(finderRedDotCtrlInfoBuild, "build(...)");
        return finderRedDotCtrlInfoBuild;
    }

    @Override // com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase
    public FinderSyncClientInfo getFinderSyncClientInfo(SourceInfo sourceInfo) {
        Integer numValueOf = sourceInfo != null ? Integer.valueOf(sourceInfo.getSourceType()) : null;
        int iB = g4.f96694a.b((numValueOf != null && numValueOf.intValue() == 0) ? p.NewLife : (numValueOf != null && numValueOf.intValue() == 1) ? p.Search : p.Finder, null);
        boolean zK = u0.f391426a.k();
        m2.j("MicroMsg.NewLife.AffFinderSyncCppToNativeManagerImpl", "getFinderSyncClientInfo, singleMaxWords: " + iB + ", " + zK, null);
        LongVideoClientInfo longVideoClientInfoNewBuilder = LongVideoClientInfo.newBuilder();
        longVideoClientInfoNewBuilder.setIsChannelUi(zK);
        LongVideoClientInfo longVideoClientInfoBuild = longVideoClientInfoNewBuilder.build();
        FinderSyncClientInfo finderSyncClientInfoNewBuilder = FinderSyncClientInfo.newBuilder();
        finderSyncClientInfoNewBuilder.setFinderEntranceTitleLengthLimit(iB * 2);
        finderSyncClientInfoNewBuilder.setFinderEntranceSingleTitleLengthLimit(iB);
        finderSyncClientInfoNewBuilder.setLongvideoClientInfo(longVideoClientInfoBuild);
        return finderSyncClientInfoNewBuilder.build();
    }

    @Override // com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase
    public String getFinderUserName() {
        return k12.b.f285577e.m0();
    }

    @Override // com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase
    public SyncLocation getLocation(int i16) {
        ta5 ta5Var;
        SyncLocation syncLocationNewBuilder = SyncLocation.newBuilder();
        h0 h0Var = h0.LOCAION;
        boolean zSa = i16 == 9 ? ((e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(h0Var, g0.f439608s) : ((e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(h0Var, g0.f439603n);
        c1 c1VarA = u.f207372a.e(w6.class).a(c0.class);
        o.f(c1VarA, "get(...)");
        c0 c0Var = (c0) c1VarA;
        boolean zA3 = c0Var.A3();
        m2.j("MicroMsg.NewLife.AffFinderSyncCppToNativeManagerImpl", "getLocation businessType=" + i16 + " switchOpen=" + zSa + " locationPermissionGranted=" + zA3, null);
        if (zA3 && zSa) {
            syncLocationNewBuilder.longitude = ((Number) c0Var.C3().f319907d).floatValue();
            syncLocationNewBuilder.latitude = ((Number) c0Var.C3().f319908e).floatValue();
            long jC = (kc.c() / 1000) - c0Var.D3();
            double d16 = jC;
            TimeUnit timeUnit = TimeUnit.HOURS;
            if (d16 < timeUnit.toSeconds(1L) * 0.5d) {
                ta5Var = ta5.CACHE_TIME_HALF_HOUR;
            } else if (jC < timeUnit.toSeconds(1L)) {
                ta5Var = ta5.CACHE_TIME_ONE_HOUR;
            } else if (jC < 6 * timeUnit.toSeconds(1L)) {
                ta5Var = ta5.CACHE_TIME_SIX_HOUR;
            } else {
                TimeUnit timeUnit2 = TimeUnit.DAYS;
                ta5Var = jC < timeUnit2.toSeconds(1L) ? ta5.CACHE_TIME_ONE_DAY : jC < ((long) 3) * timeUnit2.toSeconds(1L) ? ta5.CACHE_TIME_THREE_DAY : jC < ((long) 7) * timeUnit2.toSeconds(1L) ? ta5.CACHE_TIME_SEVEN_DAY : jC < ((long) 30) * timeUnit2.toSeconds(1L) ? ta5.CACHE_TIME_THIRTY_DAY : ta5.CACHE_TIME_MORE_THAN_THIRTY_DAY;
            }
            syncLocationNewBuilder.setLbsCacheTime(ta5Var.f410626d);
            m2.j("MicroMsg.NewLife.AffFinderSyncCppToNativeManagerImpl", "getLocation longitude=" + syncLocationNewBuilder + ".longitude latitude=" + syncLocationNewBuilder + ".latitude", null);
        }
        SyncLocation syncLocationBuild = syncLocationNewBuilder.build();
        o.f(syncLocationBuild, "build(...)");
        return syncLocationBuild;
    }

    @Override // com.tencent.wechat.aff.newlife.AffFinderCppToNativeManagerBase
    public ArrayList getMultiFinderUserNames() {
        return new ArrayList(k12.b.f285577e.z3(true));
    }
}
