package mh0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.c0;
import wk5.n0;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a */
    public static final g f304931a = new g();

    /* renamed from: b */
    public static final oh5.g f304932b = oh5.h.a(e.f304929d);

    /* renamed from: c */
    public static final oh5.g f304933c = oh5.h.a(f.f304930d);

    /* renamed from: d */
    public static final oh5.g f304934d = oh5.h.a(d.f304928d);

    public final long a(String name, long j16) {
        o.g(name, "name");
        Object[] objArr = new Object[2];
        objArr[0] = name;
        r4 r4VarA = d().a();
        objArr[1] = Long.valueOf(r4VarA != null ? r4VarA.p(name, j16) : j16);
        m2.j("MicroMsg.LightPushKV", "getConfig name = %s, value = %s", objArr);
        r4 r4VarA2 = d().a();
        return r4VarA2 != null ? r4VarA2.p(name, j16) : j16;
    }

    public final String b(String name, String def) {
        o.g(name, "name");
        o.g(def, "def");
        Object[] objArr = new Object[2];
        objArr[0] = name;
        r4 r4VarA = d().a();
        String strT = r4VarA != null ? r4VarA.t(name, def) : null;
        if (strT == null) {
            strT = def;
        }
        objArr[1] = strT;
        m2.j("MicroMsg.LightPushKV", "getConfig name = %s, value = %s", objArr);
        r4 r4VarA2 = d().a();
        String strT2 = r4VarA2 != null ? r4VarA2.t(name, def) : null;
        return strT2 == null ? def : strT2;
    }

    public final boolean c(String name, boolean z16) {
        o.g(name, "name");
        Object[] objArr = new Object[2];
        objArr[0] = name;
        r4 r4VarA = d().a();
        objArr[1] = Boolean.valueOf(r4VarA != null ? r4VarA.i(name, z16) : z16);
        m2.j("MicroMsg.LightPushKV", "getConfig name = %s, value = %s", objArr);
        r4 r4VarA2 = d().a();
        return r4VarA2 != null ? r4VarA2.i(name, z16) : z16;
    }

    public final c d() {
        return (c) ((n) f304934d).getValue();
    }

    public final c e() {
        return (c) ((n) f304933c).getValue();
    }

    public final a f(String username) {
        o.g(username, "username");
        Object[] objArr = new Object[2];
        objArr[0] = username;
        oh5.g gVar = f304932b;
        r4 r4VarA = ((c) ((n) gVar).getValue()).a();
        objArr[1] = r4VarA != null ? r4VarA.t(username, "") : null;
        m2.j("MicroMsg.LightPushKV", "getLightPushContactData name = %s, value = %s", objArr);
        r4 r4VarA2 = ((c) ((n) gVar).getValue()).a();
        String strT = r4VarA2 != null ? r4VarA2.t(username, "") : null;
        if (x8.K0(strT)) {
            return null;
        }
        a aVar = new a(0, 0, 0, 0, "");
        o.d(strT);
        int i16 = 0;
        for (Object obj : n0.b0(strT, new String[]{";"}, false, 0, 6, null)) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            String str = (String) obj;
            if (i16 == 0) {
                aVar.f304920a = x8.D1(str, 0);
            } else if (i16 == 1) {
                aVar.f304921b = x8.D1(str, 0);
            } else if (i16 == 2) {
                aVar.f304922c = x8.D1(str, 0);
            } else if (i16 == 3) {
                aVar.f304923d = x8.D1(str, 0);
            } else if (i16 == 4) {
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                aVar.f304924e = str;
            }
            i16 = i17;
        }
        return aVar;
    }

    public final void g(String name, long j16) {
        o.g(name, "name");
        r4 r4VarA = d().a();
        if (r4VarA != null) {
            r4VarA.y(name, j16);
        }
        m2.j("MicroMsg.LightPushKV", "saveConfig name = %s, value = %s", name, Long.valueOf(j16));
    }

    public final void h(String name, String value) {
        o.g(name, "name");
        o.g(value, "value");
        r4 r4VarA = d().a();
        if (r4VarA != null) {
            r4VarA.A(name, value);
        }
        m2.j("MicroMsg.LightPushKV", "saveConfig name = %s, value = %s", name, value);
    }

    public final void i(String name, boolean z16) {
        o.g(name, "name");
        r4 r4VarA = d().a();
        if (r4VarA != null) {
            r4VarA.C(name, z16);
        }
        m2.j("MicroMsg.LightPushKV", "saveConfig name = %s, value = %s", name, Boolean.valueOf(z16));
    }

    public final void j(String username, a data) {
        o.g(username, "username");
        o.g(data, "data");
        r4 r4VarA = ((c) ((n) f304932b).getValue()).a();
        if (r4VarA != null) {
            r4VarA.A(username, h.a(data));
        }
        m2.j("MicroMsg.LightPushKV", "saveLightPushContactData username = %s, data = %s", username, h.a(data));
    }

    public final void k(String forcePushId, b data) {
        o.g(forcePushId, "forcePushId");
        o.g(data, "data");
        r4 r4VarA = e().a();
        if (r4VarA != null) {
            r4VarA.A(forcePushId, data.a());
        }
        m2.j("MicroMsg.LightPushKV", "saveLightPushForceNotifyData forcePushId = %s, data = %s", forcePushId, data.a());
    }
}
