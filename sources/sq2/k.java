package sq2;

import ah0.v;
import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.l30;
import gf5.sl;
import gf5.u30;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import n53.g1;
import qq2.h0;
import urgen.ur_54A4.UR_6075;

/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a */
    public static final k f357968a = new k();

    /* renamed from: b */
    public static long f357969b = 0;

    /* renamed from: c */
    public static String f357970c = "";

    public static final void b(Context context, String contextId, FinderItem finderItem, long j16, boolean z16, String str) {
        String strUR_BC6E;
        o.g(context, "context");
        o.g(contextId, "contextId");
        o.g(finderItem, "finderItem");
        String strT = v.t(finderItem.getFeedObject().getId());
        if (f357968a.a(strT)) {
            m2.j("MicroMsg.MegaVideoJumpRouter", "jump to PlayerDetailUI, feedIdStr=".concat(strT), null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle bundle = new Bundle();
            if (str == null || str.length() == 0) {
                int i16 = g1.f308956d;
                strUR_BC6E = UR_6075.UR_BC6E();
            } else {
                strUR_BC6E = str;
            }
            u30 u30Var = new u30();
            u30Var.f244857g = z16;
            Boolean bool = Boolean.TRUE;
            ArrayMap arrayMap = u30Var.f244872y;
            arrayMap.put(4, bool);
            l30 l30Var = new l30();
            l30Var.d(new sl().parseFrom(finderItem.getFeedObject().toByteArray()));
            u30Var.e(l30Var);
            u30Var.f(strUR_BC6E);
            u30Var.g((int) j16);
            u30Var.f244856f = 7L;
            arrayMap.put(3, bool);
            u30Var.d(281);
            byte[] byteArray = u30Var.toByteArray();
            o.f(byteArray, "toByteArray(...)");
            linkedHashMap.put("open_params", byteArray);
            ((h0) ((n00.o) n0.c(n00.o.class))).Pa(context, linkedHashMap, z16, bundle, finderItem.getFeedObject(), contextId);
        }
    }

    public final boolean a(String feedIdStr) {
        o.g(feedIdStr, "feedIdStr");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f357969b > 2000 || !o.b(f357970c, feedIdStr)) {
            f357969b = jCurrentTimeMillis;
            f357970c = feedIdStr;
            return true;
        }
        f357969b = jCurrentTimeMillis;
        m2.s("MicroMsg.MegaVideoJumpRouter", "jump to PlayerDetailUI in 2000 mills, return feedIdStr=".concat(feedIdStr), null);
        g0.INSTANCE.E(31240, 206, 0, 0, 0, 0, 0, feedIdStr);
        return false;
    }
}
