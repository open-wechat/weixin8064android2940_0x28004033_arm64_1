package com.tencent.mm.ui.report;

import android.text.TextUtils;
import bc.n;
import com.tencent.mm.autogen.mmdata.rpt.DiscoverNearbyEntranceStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderRedDotNewStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONObject;
import pp2.f5;
import pp2.i9;
import v00.s;

/* loaded from: classes9.dex */
public final class z {

    /* renamed from: a */
    public static final z f196552a = new z();

    /* renamed from: b */
    public static String f196553b = "";

    /* renamed from: c */
    public static String f196554c = "";

    public static final String a() {
        if (TextUtils.isEmpty(f196554c)) {
            f196554c = ((w6) ((f5) bv4.n0.c(f5.class))).lc(23, 2, ((s) ((n) bv4.n0.c(n.class))).ga(94, 0));
        }
        return f196554c;
    }

    public static final String b() {
        if (TextUtils.isEmpty(f196553b)) {
            if (((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).da()) {
                ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
                f196553b = ((w6) ((f5) bv4.n0.c(f5.class))).lc(12, 2, vf2.n0.f381356a.a());
            } else {
                ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
                f196553b = ((w6) ((f5) bv4.n0.c(f5.class))).lc(12, 2, vf2.n0.f381356a.a());
            }
        }
        return f196553b;
    }

    public static final void c(long j16) {
        long j17 = j16 != 0 ? 2L : 1L;
        FinderRedDotNewStruct finderRedDotNewStruct = new FinderRedDotNewStruct();
        finderRedDotNewStruct.f54877m = finderRedDotNewStruct.b("CurrUI", "1", true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderRedDotNewStruct.f54884t = finderRedDotNewStruct.b("SessionID", strYa, true);
        finderRedDotNewStruct.f54878n = finderRedDotNewStruct.b("ContextID", b(), true);
        finderRedDotNewStruct.f54868d = 1011L;
        finderRedDotNewStruct.f54869e = finderRedDotNewStruct.b("RedDotTipsID", "FinderLocal_" + ((kc.c() * 1.0f) / 100000), true);
        finderRedDotNewStruct.f54870f = finderRedDotNewStruct.b("RedDotShowInfoPath", "NearbyEntrance", true);
        finderRedDotNewStruct.f54871g = finderRedDotNewStruct.b("RedDotShowInfoParentPath", "Discovery", true);
        finderRedDotNewStruct.f54872h = j17;
        finderRedDotNewStruct.f54873i = j16;
        finderRedDotNewStruct.f54874j = finderRedDotNewStruct.b("RedDotShowInfoTitle", "", true);
        finderRedDotNewStruct.f54875k = finderRedDotNewStruct.b("RedDotShowInfoExt", "", true);
        finderRedDotNewStruct.f54876l = 1;
        finderRedDotNewStruct.f54879o = finderRedDotNewStruct.b("ClickTabContextID", "1011-" + kc.c(), true);
        finderRedDotNewStruct.f54880p = 1L;
        finderRedDotNewStruct.f54881q = 1L;
        finderRedDotNewStruct.f54882r = 1L;
        ((i9) bv4.n0.c(i9.class)).getClass();
        finderRedDotNewStruct.f54883s = 1L;
        finderRedDotNewStruct.f54885u = kc.c() / 1000;
        finderRedDotNewStruct.f54886v = finderRedDotNewStruct.b("RedDotShowInfoIconUrl", "", true);
        finderRedDotNewStruct.f54887w = 1L;
        finderRedDotNewStruct.f54888x = ((w6) ((f5) bv4.n0.c(f5.class))).Ie() ? 1L : 2L;
        finderRedDotNewStruct.k();
    }

    public static final void d() {
        f196552a.e(2L, ((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).fa() ? 3L : 1L, a());
    }

    public final void e(long j16, long j17, String str) {
        DiscoverNearbyEntranceStruct discoverNearbyEntranceStruct = new DiscoverNearbyEntranceStruct();
        discoverNearbyEntranceStruct.f53100d = kc.c();
        discoverNearbyEntranceStruct.f53101e = j16;
        discoverNearbyEntranceStruct.f53103g = discoverNearbyEntranceStruct.b("ContextID", str, true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        String str2 = "";
        if (strYa == null) {
            strYa = "";
        }
        discoverNearbyEntranceStruct.f53102f = discoverNearbyEntranceStruct.b("SessionID", strYa, true);
        discoverNearbyEntranceStruct.f53104h = j17;
        if (j17 == 1) {
            ra raVarI0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0("FinderLiveEntrance");
            if (raVarI0 != null) {
                m2.j("FindMoreFriendsReporter", "reportNearByLiveFriends field_tipsId\uff1a" + raVarI0.field_tipsId, null);
                String str3 = raVarI0.field_tipsId;
                if (str3 != null) {
                    str2 = str3;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_red", (str2.length() == 0 ? 1 : 0) ^ 1);
            jSONObject.put("reddottipsid", str2);
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            discoverNearbyEntranceStruct.f53105i = discoverNearbyEntranceStruct.b("Entrance_Extra", wk5.i0.r(string, ",", ";", false), true);
        }
        discoverNearbyEntranceStruct.k();
        m2.j("FindMoreFriendsReporter", "reportNearByLiveFriends report " + discoverNearbyEntranceStruct.n(), null);
    }
}
