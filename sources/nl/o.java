package nl;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f312603a = oh5.h.a(n.f312602d);

    public static final boolean a() {
        if (b() || l.a()) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return false;
    }

    public static final boolean b() {
        return vs4.c.a() || v9.f182561c;
    }

    public static final boolean c() {
        return d(LiteAppCenter.FRAMEWORK_TYPE_BASE, 50000);
    }

    public static final boolean d(String diceKey, int i16) {
        kotlin.jvm.internal.o.g(diceKey, "diceKey");
        oh5.g gVar = f312603a;
        if (((Map) ((oh5.n) gVar).getValue()).containsKey(diceKey)) {
            return kotlin.jvm.internal.o.b(Boolean.TRUE, ((Map) ((oh5.n) gVar).getValue()).get(diceKey));
        }
        qy1.d dVarG = qy1.d.g();
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.o.f(locale, "getDefault(...)");
        String lowerCase = diceKey.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        boolean z16 = false;
        int iD1 = x8.D1(dVarG.j("clicfg_battery_dice_".concat(lowerCase), String.valueOf(i16), false, true), 0);
        if (iD1 < 10) {
            iD1 = 10;
        }
        double dRandom = Math.random();
        if (iD1 >= 1 && dRandom < 1 / iD1) {
            m2.j("MicroMsg.battery.dice", "dice hit, go kv stat!", null);
            z16 = true;
        }
        ((Map) ((oh5.n) gVar).getValue()).put(diceKey, Boolean.valueOf(z16));
        return z16;
    }

    public static final boolean e() {
        return l.c() && m.f312594h.h();
    }

    public static final boolean f() {
        if (!(a() || e() || m.f312592f.h())) {
            return false;
        }
        if (b() || !e()) {
            return a() || m.f312593g.h();
        }
        return false;
    }

    public static final boolean g() {
        return a() || m.f312596m.h();
    }

    public static boolean h(boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if (a()) {
            return true;
        }
        return (l.c() && !z16) || m.f312597n.h();
    }

    public static final boolean i(boolean z16) {
        return a() || (l.c() && !z16) || m.f312598o.h();
    }

    public static /* synthetic */ boolean j(boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return i(z16);
    }

    public static final boolean k(int i16) {
        long j16 = i16;
        long jCurrentTimeMillis = System.currentTimeMillis() % j16;
        return jCurrentTimeMillis + (j16 & (((jCurrentTimeMillis ^ j16) & ((-jCurrentTimeMillis) | jCurrentTimeMillis)) >> 63)) == 0;
    }
}
