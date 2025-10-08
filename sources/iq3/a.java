package iq3;

import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.text.SimpleDateFormat;
import java.util.Random;
import nt0.n8;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a */
    public static SimpleDateFormat f272023a;

    public static void a() {
        m2.j("MicroMsg.ShakeCardUtil", "checkShakeCardEntrance()", null);
        if (g()) {
            m2.j("MicroMsg.ShakeCardUtil", "checkShakeCardEntrance() entrance is open", null);
            if (f()) {
                return;
            }
            m2.j("MicroMsg.ShakeCardUtil", "checkShakeCardEntrance() card entrance is not in open time, close card entrance", null);
            n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_OPEN_BOOLEAN_SYNC, Boolean.FALSE);
            return;
        }
        m2.j("MicroMsg.ShakeCardUtil", "checkShakeCardEntrance() entrance is not open", null);
        if (!f()) {
            m2.j("MicroMsg.ShakeCardUtil", "checkShakeCardEntrance() card entrance is not in open time", null);
        } else {
            n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_OPEN_BOOLEAN_SYNC, Boolean.TRUE);
            m2.j("MicroMsg.ShakeCardUtil", "checkShakeCardEntrance() open shake card entrance", null);
        }
    }

    public static int b() {
        int iCurrentTimeMillis = (((int) (System.currentTimeMillis() % 10)) + new Random(n8.b().D()).nextInt(10)) % 10;
        m2.j("MicroMsg.ShakeCardUtil", "genShakeCardFrequencyLevel retRand:" + iCurrentTimeMillis, null);
        return iCurrentTimeMillis;
    }

    public static int c() {
        return ((Integer) n8.b().q().m(y2.USERINFO_SHAKE_CARD_ACTIVITY_TYPE_INT_SYNC, 0)).intValue();
    }

    public static String d() {
        return (String) n8.b().q().m(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_ID_STRING_SYNC, "");
    }

    public static int e(int i16) {
        switch (i16) {
            case 1:
                return 20;
            case 2:
                return 30;
            case 3:
                return 60;
            case 4:
                return 90;
            case 5:
                return 120;
            case 6:
                return 150;
            case 7:
                return 180;
            case 8:
                return 240;
            case 9:
                return 300;
            default:
                return 10;
        }
    }

    public static boolean f() {
        int iIntValue = ((Integer) n8.b().q().m(y2.USERINFO_SHAKE_CARD_ENTRANCE_BEGIN_TIME_INT_SYNC, 0)).intValue();
        int iIntValue2 = ((Integer) n8.b().q().m(y2.USERINFO_SHAKE_CARD_ENTRANCE_END_TIME_INT_SYNC, 0)).intValue();
        m2.j("MicroMsg.ShakeCardUtil", "ShakeCardUtil begin time : " + iIntValue + " end time : " + iIntValue2, null);
        if (iIntValue <= 0) {
            m2.e("MicroMsg.ShakeCardUtil", "ShakeCardUtil begin time is " + iIntValue + " , invalid", null);
            return false;
        }
        if (iIntValue2 <= 0) {
            m2.e("MicroMsg.ShakeCardUtil", "ShakeCardUtil end time  is " + iIntValue2 + " , invalid", null);
            return false;
        }
        if (iIntValue >= iIntValue2) {
            m2.e("MicroMsg.ShakeCardUtil", "ShakeCardUtil begin time is >= end time, invalid time", null);
            return false;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        m2.j("MicroMsg.ShakeCardUtil", "ShakeCardUtil current time : " + iCurrentTimeMillis, null);
        if (iCurrentTimeMillis < iIntValue || iCurrentTimeMillis > iIntValue2) {
            m2.e("MicroMsg.ShakeCardUtil", "ShakeCardUtil current time is not incled in [btime, etime]", null);
            return false;
        }
        m2.e("MicroMsg.ShakeCardUtil", "ShakeCardUtil current time is incled in [btime, etime]", null);
        return true;
    }

    public static boolean g() {
        if (!j1.a()) {
            m2.e("MicroMsg.ShakeCardUtil", "acc is not ready", null);
            return false;
        }
        Object objM = n8.b().q().m(y2.USERINFO_SHAKE_CARD_ENTRANCE_OPEN_BOOLEAN_SYNC, Boolean.FALSE);
        if (objM != null) {
            return ((Boolean) objM).booleanValue();
        }
        return false;
    }

    public static boolean h() {
        return g() && k2.j();
    }
}
