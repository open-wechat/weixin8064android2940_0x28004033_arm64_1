package hg2;

import android.text.TextUtils;
import bv4.n0;
import by1.g;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.localcity.NearbyLiveLocalCityFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.f0;
import kotlin.jvm.internal.o;
import nt0.kc;
import s00.x0;
import wk5.i0;
import wq4.i52;
import x52.nl;
import yc2.y0;
import yc2.z0;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public static final a f261455a = new a();

    /* renamed from: b */
    public static String f261456b = "";

    /* renamed from: c */
    public static String f261457c = "";

    /* renamed from: d */
    public static String f261458d = "";

    /* renamed from: e */
    public static boolean f261459e = true;

    /* renamed from: f */
    public static String f261460f = "";

    /* renamed from: g */
    public static int f261461g = -1;

    /* renamed from: h */
    public static int f261462h = -1;

    /* renamed from: i */
    public static boolean f261463i;

    public final void a(String contextId, AbsNearByFragment fragment, String clickTabContextId, String byPass) {
        o.g(contextId, "contextId");
        o.g(fragment, "fragment");
        o.g(clickTabContextId, "clickTabContextId");
        o.g(byPass, "byPass");
        m2.j("FinderLiveSquareTabLifeCycleReport", "enterLiveSquare contextId:" + contextId + " clickTabContextId:" + clickTabContextId + " byPass:" + byPass, null);
        f261456b = contextId;
        fragment.getF114602t();
        f261457c = clickTabContextId;
        f261460f = byPass;
        if (fragment instanceof NearbyLiveSquareFragment) {
            nl nlVar = nl.f420402a;
            f261461g = ((Number) nl.f420478j3.p()).intValue();
        }
    }

    public final void b(AbsNearByFragment absNearByFragment) {
        String string;
        i52 i52Var;
        if (f261463i) {
            m2.s("FinderLiveSquareTabLifeCycleReport", "liveTabPageIn return for isInOnPauseState", null);
            return;
        }
        if ((absNearByFragment instanceof NearbyLiveSquareTabFragment) || (absNearByFragment instanceof NearbyLiveLocalCityFragment)) {
            String f114547q = absNearByFragment.getF114602t();
            String strY = absNearByFragment.Y();
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = absNearByFragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
            if (nearbyLiveSquareTabFragment == null || (i52Var = nearbyLiveSquareTabFragment.f114606t) == null || (string = Integer.valueOf(i52Var.getInteger(0)).toString()) == null) {
                string = "";
            }
            int f114601s = absNearByFragment.getF114601s();
            String str = "page_tab_" + f114547q + '_' + strY;
            String strX = absNearByFragment.X();
            if (!(string.length() == 0)) {
                str = str + '_' + string;
            }
            if (TextUtils.isEmpty(f261458d)) {
                if (f114601s / 100000 == 80 || f114601s == 80) {
                    f261458d = "page_live_flow";
                }
            }
            String strValueOf = String.valueOf(absNearByFragment.hashCode());
            String strValueOf2 = String.valueOf(f114601s);
            String str2 = f261458d;
            FinderBroadcastPageInStruct finderBroadcastPageInStruct = new FinderBroadcastPageInStruct();
            finderBroadcastPageInStruct.f53709d = kc.c();
            finderBroadcastPageInStruct.r(str);
            finderBroadcastPageInStruct.f53711f = finderBroadcastPageInStruct.b("tab_id", f114547q, true);
            finderBroadcastPageInStruct.f53712g = finderBroadcastPageInStruct.b("sub_tab_id", strY, true);
            String strYa = ((g) ((f0) n0.c(f0.class))).ya();
            finderBroadcastPageInStruct.f53713h = finderBroadcastPageInStruct.b("sessionid", strYa != null ? strYa : "", true);
            finderBroadcastPageInStruct.q(f261456b);
            finderBroadcastPageInStruct.f53715j = finderBroadcastPageInStruct.b("TabContextID", f261457c, true);
            finderBroadcastPageInStruct.f53716k = finderBroadcastPageInStruct.b("SubTabContextID", strX, true);
            finderBroadcastPageInStruct.f53718m = finderBroadcastPageInStruct.b("ref_page_id", str2, true);
            finderBroadcastPageInStruct.p(strValueOf2);
            lf0.g gVar = new lf0.g();
            int i16 = f261461g;
            if (i16 != -1) {
                gVar.s("is_new_square", Integer.valueOf(i16));
                gVar.s("enter_type", Integer.valueOf(f261462h));
            }
            d(gVar);
            String string2 = gVar.toString();
            o.f(string2, "toString(...)");
            finderBroadcastPageInStruct.s(i0.r(string2, ",", ";", false));
            finderBroadcastPageInStruct.f53720o = finderBroadcastPageInStruct.b("switch_extra", ((v4) ((x0) n0.c(x0.class))).Md(), true);
            z0.f434729a.b(new y0(strValueOf, finderBroadcastPageInStruct));
            f261458d = str;
            f261459e = false;
        }
    }

    public final void c(AbsNearByFragment absNearByFragment) {
        i52 i52Var;
        if (f261459e) {
            m2.s("FinderLiveSquareTabLifeCycleReport", "liveTabPageOut return for isNeverPageIn", null);
            return;
        }
        if ((absNearByFragment instanceof NearbyLiveSquareTabFragment) || (absNearByFragment instanceof NearbyLiveLocalCityFragment)) {
            String f114547q = absNearByFragment.getF114602t();
            String strY = absNearByFragment.Y();
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = absNearByFragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
            if (nearbyLiveSquareTabFragment != null && (i52Var = nearbyLiveSquareTabFragment.f114606t) != null) {
                Integer.valueOf(i52Var.getInteger(0)).toString();
            }
            absNearByFragment.getF114601s();
            StringBuilder sb6 = new StringBuilder("page_tab_");
            sb6.append(f114547q);
            sb6.append('_');
            sb6.append(strY);
            absNearByFragment.X();
            absNearByFragment.f114548r = "";
            z0.a(z0.f434729a, String.valueOf(absNearByFragment.hashCode()), null, 2, null);
        }
    }

    public final void d(lf0.g jsonObject) {
        o.g(jsonObject, "jsonObject");
        if (TextUtils.isEmpty(f261460f)) {
            m2.j("FinderLiveSquareTabLifeCycleReport", "parseByPassToJson byPass is empty.", null);
            return;
        }
        try {
            lf0.g gVar = new lf0.g(f261460f);
            String strOptString = gVar.optString("appId");
            String strOptString2 = gVar.optString("versionType");
            if (!TextUtils.isEmpty(strOptString)) {
                jsonObject.h("appid", strOptString);
            }
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            jsonObject.h("versiontype", strOptString2);
        } catch (Throwable unused) {
            m2.j("FinderLiveSquareTabLifeCycleReport", "parseByPassToJson error.", null);
        }
    }
}
