package pp2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidExposeStruct;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedHashMap;
import java.util.Map;
import qb2.nc;

/* loaded from: classes9.dex */
public interface qa extends bv4.m {
    static /* synthetic */ void E1(qa qaVar, BaseFinderFeed baseFinderFeed, long j16, yc2.u1 u1Var, String str, String str2, String str3, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21053OnClick");
        }
        ((yc2.h0) qaVar).hb(baseFinderFeed, j16, u1Var, str, (i16 & 16) != 0 ? "" : str2, (i16 & 32) != 0 ? null : str3);
    }

    static /* synthetic */ void K3(qa qaVar, RecyclerView recyclerView, yc2.u1 u1Var, String str, yc2.w wVar, int i16, long j16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21053");
        }
        ((yc2.h0) qaVar).Ta(recyclerView, u1Var, str, wVar, (i18 & 16) != 0 ? 0 : i16, (i18 & 32) != 0 ? -1L : j16, (i18 & 64) != 0 ? 0 : i17);
    }

    static /* synthetic */ void L6(qa qaVar, yc2.i4 i4Var, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21054");
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        ((yc2.h0) qaVar).Mb(i4Var, str, str2);
    }

    static /* synthetic */ void Le(qa qaVar, long j16, long j17, String str, long j18, long j19, yc2.u1 u1Var, String str2, String str3, int i16, FinderObject finderObject, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21053OnClick");
        }
        ((yc2.h0) qaVar).cb(j16, j17, str, j18, j19, u1Var, str2, (i17 & 128) != 0 ? "" : str3, (i17 & 256) != 0 ? 0 : i16, finderObject);
    }

    static void Od(qa qaVar, yc2.i4 actionType, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21054AssistantEnable");
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        yc2.h0 h0Var = (yc2.h0) qaVar;
        h0Var.getClass();
        kotlin.jvm.internal.o.g(actionType, "actionType");
        if (!md2.k4.f304092a.A1()) {
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            if ((v0Var == null || v0Var.Q) ? false : true) {
                return;
            }
        }
        h0Var.gc(actionType, str, str2);
    }

    static /* synthetic */ void fb(qa qaVar, yc2.t2 t2Var, String str, String str2, String str3, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21106");
        }
        if ((i16 & 8) != 0) {
            str3 = "";
        }
        ((yc2.h0) qaVar).mc(t2Var, str, str2, str3);
    }

    static void j5(qa qaVar, yc2.q1 elementId, Map eidUdfKVMap, String str, String str2, String str3, String str4, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportElementClick");
        }
        if ((i16 & 2) != 0) {
            eidUdfKVMap = new LinkedHashMap();
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        if ((i16 & 16) != 0) {
            str3 = null;
        }
        if ((i16 & 32) != 0) {
            str4 = null;
        }
        if ((i16 & 64) != 0) {
            z16 = true;
        }
        yc2.h0 h0Var = (yc2.h0) qaVar;
        h0Var.getClass();
        kotlin.jvm.internal.o.g(elementId, "elementId");
        kotlin.jvm.internal.o.g(eidUdfKVMap, "eidUdfKVMap");
        FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
        if (str4 == null || str4.length() == 0) {
            str4 = yc2.h0.f433913i.C;
        }
        finderBroadcastEidClickStruct.u(str4);
        finderBroadcastEidClickStruct.p("");
        finderBroadcastEidClickStruct.B("");
        finderBroadcastEidClickStruct.y("");
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidClickStruct.w(strYa);
        if (str == null) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            str = fx1.b.c();
            if (str == null) {
                str = "";
            }
        }
        finderBroadcastEidClickStruct.r(str);
        if (str2 == null) {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            str2 = ex1.a.f224471n;
        }
        finderBroadcastEidClickStruct.q(str2);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        finderBroadcastEidClickStruct.A(strD);
        finderBroadcastEidClickStruct.x("");
        finderBroadcastEidClickStruct.v("");
        finderBroadcastEidClickStruct.s(elementId.f434342d);
        finderBroadcastEidClickStruct.t(h0Var.fa(eidUdfKVMap, z16));
        finderBroadcastEidClickStruct.f53692r = finderBroadcastEidClickStruct.b("session_buffer", str3, true);
        finderBroadcastEidClickStruct.z(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
        finderBroadcastEidClickStruct.k();
    }

    static /* synthetic */ void o1(qa qaVar, BaseFinderFeed baseFinderFeed, yc2.u1 u1Var, String str, String str2, String str3, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21053OnExpose");
        }
        if ((i16 & 8) != 0) {
            str2 = "";
        }
        String str4 = str2;
        if ((i16 & 16) != 0) {
            str3 = null;
        }
        ((yc2.h0) qaVar).Hb(baseFinderFeed, u1Var, str, str4, str3);
    }

    static /* synthetic */ void te(qa qaVar, int i16, int i17, long j16, Map map, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21017ForAnchorLivePath");
        }
        if ((i18 & 8) != 0) {
            map = ph5.q0.f327432d;
        }
        ((yc2.h0) qaVar).Pa(i16, i17, j16, map);
    }

    static void w4(qa qaVar, yc2.r1 elementId, Map eidUdfKVMap, String str, String str2, String str3, String str4, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportElementExpose");
        }
        if ((i16 & 2) != 0) {
            eidUdfKVMap = new LinkedHashMap();
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        if ((i16 & 16) != 0) {
            str3 = null;
        }
        if ((i16 & 32) != 0) {
            str4 = null;
        }
        if ((i16 & 64) != 0) {
            z16 = true;
        }
        yc2.h0 h0Var = (yc2.h0) qaVar;
        h0Var.getClass();
        kotlin.jvm.internal.o.g(elementId, "elementId");
        kotlin.jvm.internal.o.g(eidUdfKVMap, "eidUdfKVMap");
        FinderBroadcastEidExposeStruct finderBroadcastEidExposeStruct = new FinderBroadcastEidExposeStruct();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        finderBroadcastEidExposeStruct.f53693d = System.currentTimeMillis();
        if (str4 == null || str4.length() == 0) {
            str4 = yc2.h0.f433913i.C;
        }
        finderBroadcastEidExposeStruct.u(str4);
        finderBroadcastEidExposeStruct.p("");
        finderBroadcastEidExposeStruct.A("");
        finderBroadcastEidExposeStruct.y("");
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidExposeStruct.w(strYa);
        if (str == null) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            str = fx1.b.c();
            if (str == null) {
                str = "";
            }
        }
        finderBroadcastEidExposeStruct.r(str);
        if (str2 == null) {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            str2 = ex1.a.f224471n;
        }
        finderBroadcastEidExposeStruct.q(str2);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        finderBroadcastEidExposeStruct.f53701l = finderBroadcastEidExposeStruct.b("TabContextID", strD, true);
        finderBroadcastEidExposeStruct.x("");
        finderBroadcastEidExposeStruct.v("");
        finderBroadcastEidExposeStruct.f53704o = finderBroadcastEidExposeStruct.b("ref_commentscene", "", true);
        finderBroadcastEidExposeStruct.s(elementId.f434481d);
        finderBroadcastEidExposeStruct.t(h0Var.fa(eidUdfKVMap, z16));
        if (str3 == null) {
            str3 = "";
        }
        finderBroadcastEidExposeStruct.f53708s = finderBroadcastEidExposeStruct.b("session_buffer", str3, true);
        finderBroadcastEidExposeStruct.z(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
        finderBroadcastEidExposeStruct.k();
    }

    static /* synthetic */ void wf(qa qaVar, long j16, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21017");
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        ((yc2.h0) qaVar).Na(j16, str, str2);
    }
}
