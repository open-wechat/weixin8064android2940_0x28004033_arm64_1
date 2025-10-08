package e62;

import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import pp2.qa;
import yc2.q1;
import yc2.r1;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f218977a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static String f218978b;

    public final void a(boolean z16) {
        HashMap map = new HashMap();
        String str = f218978b;
        if (str == null) {
            str = "";
        }
        map.put("group_box_number", str);
        m2.j("FinderLiveBoxReportUtils", "boxBtnReport reportMap: " + map + " isSwitch: " + z16, null);
        if (z16) {
            m mVarC = n0.c(qa.class);
            o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, q1.f434337y1, map, null, null, null, null, false, 124, null);
        } else {
            m mVarC2 = n0.c(qa.class);
            o.f(mVarC2, "getService(...)");
            qa.w4((qa) mVarC2, r1.f434459t1, map, null, null, null, null, false, 124, null);
        }
    }
}
