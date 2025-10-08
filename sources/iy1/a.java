package iy1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import ie0.d;
import java.util.Map;
import ox1.g;
import ox1.l;
import ql3.f;
import ux1.o;
import wq4.pm6;

/* loaded from: classes14.dex */
public final class a implements d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (objArr != null && objArr.length >= 2) {
            o.f376760c = false;
            Object obj2 = objArr[1];
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.Preference");
            Preference preference = (Preference) obj2;
            b.f275083a = kotlin.jvm.internal.o.b("jd_market_entrance", preference.f186190q);
            b.f275084b = kotlin.jvm.internal.o.b("find_friends_by_qrcode", preference.f186190q);
            if (kotlin.jvm.internal.o.b("find_friends_by_finder", preference.f186190q)) {
                m2.j("HABBYGE-MALI.FindMoreFriendUIMonitor", "Finder, 19354, 1", null);
                f.INSTANCE.c(19354, 1);
            }
            String str4 = preference.f186190q;
            kotlin.jvm.internal.o.f(str4, "getKey(...)");
            pm6 pm6Var = new pm6();
            pm6Var.f407502d = str4;
            pm6Var.f407510o = System.currentTimeMillis();
            pm6Var.f407503e = str4;
            pm6Var.f407505g = fx1.b.h(obj != null ? obj.getClass().getName() : null);
            pm6Var.f407509n = obj != null ? obj.hashCode() : -1;
            String str5 = pm6Var.f407505g;
            pm6Var.f407506h = str5;
            g gVar = g.f323015e;
            pm6Var.f407507i = 1;
            pm6Var.f407504f = str5;
            pm6Var.f407516u = 0;
            Map map = l.f323031a;
            l.f323035e.a(null, pm6Var);
        }
    }
}
