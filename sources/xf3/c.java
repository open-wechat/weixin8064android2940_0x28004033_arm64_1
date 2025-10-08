package xf3;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a */
    public static final c f423002a = new c();

    /* renamed from: b */
    public static final Map f423003b = new LinkedHashMap();

    /* renamed from: c */
    public static String f423004c = "";

    public final void a(String eventId, String str, d3 d3Var, int i16) {
        o.g(eventId, "eventId");
        boolean zC = false;
        if (!(str == null)) {
            if (!(d3Var == null)) {
                zC = b2.C(str);
            }
        }
        if (zC) {
            b(eventId, str, d3Var);
            ((kq1.a) ((v) n0.c(v.class))).qc(i16, eventId, f423003b, 32204);
        }
    }

    public final void b(String str, String str2, d3 d3Var) {
        if (f423004c.length() == 0) {
            f423004c = String.valueOf(System.currentTimeMillis());
        }
        Map map = f423003b;
        ((LinkedHashMap) map).clear();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str2, true);
        map.put("relation_sessionid", f423004c);
        String strH1 = d3VarN.h1();
        o.f(strH1, "getUsername(...)");
        map.put("chatroom_username", strH1);
        if (d3Var == null || d3Var.h1() == null) {
            return;
        }
        String strH12 = d3Var.h1();
        o.f(strH12, "getUsername(...)");
        map.put("target_username", strH12);
        if (d3.d4(d3Var.h1())) {
            map.put("target_user_role", 2);
        } else if (d3.B4(d3Var.h1())) {
            map.put("target_user_role", 1);
        } else {
            map.put("target_user_role", 0);
        }
    }

    public final void c(String eventId, String str, d3 d3Var, String viewId) {
        o.g(eventId, "eventId");
        o.g(viewId, "viewId");
        boolean zC = false;
        if (!(str == null)) {
            if (!(d3Var == null)) {
                zC = b2.C(str);
            }
        }
        if (zC) {
            b(eventId, str, d3Var);
            ((kq1.a) ((v) n0.c(v.class))).yc(viewId, eventId, f423003b, 32204);
        }
    }
}
