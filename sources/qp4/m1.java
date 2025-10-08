package qp4;

import android.content.Context;
import android.text.format.Time;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;

/* loaded from: classes15.dex */
public abstract class m1 {
    public static final j1 H;
    public static final j1 I;

    /* renamed from: J */
    public static final j1 f338813J;
    public static final j1 K;
    public static final k1 L;
    public static final k1 M;
    public static final k1 N;
    public static final k1 O;
    public static final k1 P;
    public static boolean Q;

    /* renamed from: a */
    public static final List f338814a = new ArrayList(64);

    /* renamed from: b */
    public static final j1 f338815b = new d0();

    /* renamed from: c */
    public static final j1 f338816c = new o0();

    /* renamed from: d */
    public static final j1 f338817d = new z0();

    /* renamed from: e */
    public static final j1 f338818e = new d1();

    /* renamed from: f */
    public static final j1 f338819f = new e1();

    /* renamed from: g */
    public static final j1 f338820g = new f1();

    /* renamed from: h */
    public static final j1 f338821h = new g1();

    /* renamed from: i */
    public static final j1 f338822i = new h1();

    /* renamed from: j */
    public static final j1 f338823j = new i1();

    /* renamed from: k */
    public static final j1 f338824k = new t();

    /* renamed from: l */
    public static final j1 f338825l = new u();

    /* renamed from: m */
    public static final j1 f338826m = new v();

    /* renamed from: n */
    public static final j1 f338827n = new w();

    /* renamed from: o */
    public static final j1 f338828o = new x();

    /* renamed from: p */
    public static final j1 f338829p = new y();

    /* renamed from: q */
    public static final j1 f338830q = new z();

    /* renamed from: r */
    public static final j1 f338831r = new a0();

    /* renamed from: s */
    public static final j1 f338832s = new b0();

    /* renamed from: t */
    public static final j1 f338833t = new c0();

    /* renamed from: u */
    public static final j1 f338834u = new e0();

    /* renamed from: v */
    public static final j1 f338835v = new f0();

    /* renamed from: w */
    public static final j1 f338836w = new g0();

    /* renamed from: x */
    public static final j1 f338837x = new h0();

    /* renamed from: y */
    public static final j1 f338838y = new i0();

    /* renamed from: z */
    public static final j1 f338839z = new j0();
    public static final j1 A = new k0();
    public static final j1 B = new l0();
    public static final j1 C = new m0();
    public static final j1 D = new n0();
    public static final j1 E = new p0();
    public static final j1 F = new q0();
    public static final j1 G = new r0();

    static {
        new s0();
        H = new t0();
        I = new u0();
        f338813J = new v0();
        K = new w0();
        L = new x0();
        M = new y0();
        N = new a1();
        O = new b1();
        P = new c1();
        Q = false;
    }

    public static String a(Context context, long j16) {
        String str;
        boolean zL = k2.l();
        j1 j1Var = f338822i;
        j1 j1Var2 = f338821h;
        j1 j1Var3 = f338820g;
        j1 j1Var4 = f338819f;
        if (zL) {
            if (j16 < 3600000) {
                return "";
            }
            Time time = (Time) L.get();
            Time time2 = (Time) M.get();
            time.set(j16);
            time2.setToNow();
            int i16 = time.year;
            int i17 = time2.year;
            if (i16 == i17 && time.yearDay == time2.yearDay) {
                return (String) j1Var4.b();
            }
            if (i16 == i17 && time2.yearDay - time.yearDay == 1) {
                return (String) j1Var3.b();
            }
            if (i16 == i17 && time2.yearDay - time.yearDay <= 7) {
                return (String) j1Var2.b();
            }
            if (i16 == i17 && time2.yearDay - time.yearDay <= 30) {
                return (String) j1Var.b();
            }
            if (i16 == i17) {
                return (time.month + 1) + "\u6708";
            }
            return time.year + "\u5e74";
        }
        k2.r(k2.d());
        if (j16 < 3600000) {
            return "";
        }
        GregorianCalendar gregorianCalendar = (GregorianCalendar) N.get();
        gregorianCalendar.setTimeInMillis(System.currentTimeMillis());
        GregorianCalendar gregorianCalendar2 = (GregorianCalendar) O.get();
        gregorianCalendar2.set(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5), 0, 0, 0);
        gregorianCalendar2.set(14, 0);
        long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
        if (timeInMillis > 0 && timeInMillis <= 86400000) {
            return (String) j1Var4.b();
        }
        long timeInMillis2 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
        if (timeInMillis2 > 0 && timeInMillis2 <= 86400000) {
            return (String) j1Var3.b();
        }
        GregorianCalendar gregorianCalendar3 = (GregorianCalendar) P.get();
        gregorianCalendar3.setTimeInMillis(j16);
        long timeInMillis3 = (j16 - gregorianCalendar2.getTimeInMillis()) + 604800000;
        if (timeInMillis3 > 0 && timeInMillis3 <= 604800000) {
            return (String) j1Var2.b();
        }
        long timeInMillis4 = (j16 - gregorianCalendar2.getTimeInMillis()) + 2592000000L;
        if (timeInMillis4 > 0 && timeInMillis4 <= 2592000000L) {
            return (String) j1Var.b();
        }
        if (gregorianCalendar.get(1) != gregorianCalendar3.get(1)) {
            return String.valueOf(gregorianCalendar3.get(1));
        }
        switch (gregorianCalendar.get(2)) {
            case 0:
                str = "JANUARY";
                break;
            case 1:
                str = "FEBRUARY";
                break;
            case 2:
                str = "MARCH";
                break;
            case 3:
                str = "APRIL";
                break;
            case 4:
                str = "MAY";
                break;
            case 5:
                str = "JUNE";
                break;
            case 6:
                str = "JULY";
                break;
            case 7:
                str = "AUGUST";
                break;
            case 8:
                str = "SEPTEMBER";
                break;
            case 9:
                str = "OCTOBER";
                break;
            case 10:
                str = "NOVEMBER";
                break;
            case 11:
                str = "DECEMBER";
                break;
            default:
                str = "UNDECIMBER";
                break;
        }
        return str;
    }

    public static CharSequence b(Context context, int i16) {
        if (i16 < 0) {
            return "";
        }
        long j16 = i16;
        return j16 < 6 ? (CharSequence) C.b() : j16 < 12 ? (CharSequence) D.b() : j16 < 13 ? (CharSequence) E.b() : j16 < 18 ? (CharSequence) F.b() : (CharSequence) G.b();
    }

    public static CharSequence c(Context context, long j16) {
        return j16 < 0 ? "" : j16 < 21600000 ? (CharSequence) C.b() : j16 < 43200000 ? (CharSequence) D.b() : j16 < 46800000 ? (CharSequence) E.b() : j16 < 64800000 ? (CharSequence) F.b() : (CharSequence) G.b();
    }

    public static String d(String str, long j16) {
        return new SimpleDateFormat(str).format(new Date(j16 * 1000));
    }

    public static String e(long j16) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date(j16));
    }

    public static CharSequence f(Context context, long j16, boolean z16) {
        Object objA;
        Object objA2;
        CharSequence charSequence;
        boolean zL = k2.l();
        j1 j1Var = f338820g;
        if (!zL) {
            Locale localeR = k2.r(k2.d());
            if (j16 < 3600000) {
                return "";
            }
            GregorianCalendar gregorianCalendar = (GregorianCalendar) N.get();
            gregorianCalendar.setTimeInMillis(System.currentTimeMillis());
            GregorianCalendar gregorianCalendar2 = (GregorianCalendar) O.get();
            gregorianCalendar2.set(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5), 0, 0, 0);
            gregorianCalendar2.set(14, 0);
            long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis <= 86400000) {
                return DateFormat.getTimeInstance(3, localeR).format(Long.valueOf(j16));
            }
            long timeInMillis2 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
            if (timeInMillis2 <= 0 || timeInMillis2 > 86400000) {
                GregorianCalendar gregorianCalendar3 = (GregorianCalendar) P.get();
                gregorianCalendar3.setTimeInMillis(j16);
                if (gregorianCalendar.get(1) != gregorianCalendar3.get(1) || gregorianCalendar.get(3) != gregorianCalendar3.get(3)) {
                    if (gregorianCalendar.get(1) == gregorianCalendar3.get(1)) {
                        return (z16 ? DateFormat.getDateInstance(3, localeR) : DateFormat.getDateTimeInstance(3, 3, localeR)).format(Long.valueOf(j16));
                    }
                    return (z16 ? DateFormat.getDateInstance(3, localeR) : DateFormat.getDateTimeInstance(3, 3, localeR)).format(Long.valueOf(j16));
                }
                String str = new SimpleDateFormat(ExifInterface.LONGITUDE_EAST, localeR).format(Long.valueOf(j16));
                if (z16) {
                    return str;
                }
                charSequence = str + " " + DateFormat.getTimeInstance(3, localeR).format(Long.valueOf(j16));
            } else if (z16) {
                charSequence = (CharSequence) j1Var.b();
            } else {
                charSequence = ((String) j1Var.b()) + " " + DateFormat.getTimeInstance(3, localeR).format(Long.valueOf(j16));
            }
            return charSequence;
        }
        if (j16 < 3600000) {
            return "";
        }
        Time time = (Time) L.get();
        Time time2 = (Time) M.get();
        time.set(j16);
        time2.setToNow();
        boolean zI = i();
        int i16 = time.year;
        int i17 = time2.year;
        j1 j1Var2 = f338815b;
        j1 j1Var3 = f338816c;
        if (i16 == i17 && time.yearDay == time2.yearDay) {
            if (zI) {
                return s.a((CharSequence) j1Var2.b(), time);
            }
            return String.valueOf(b(context, time.hour)) + ((Object) s.a((CharSequence) j1Var3.b(), time));
        }
        if (i16 == i17 && time2.yearDay - time.yearDay == 1) {
            if (z16) {
                return (CharSequence) j1Var.b();
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append((String) j1Var.b());
            sb6.append(" ");
            if (zI) {
                objA2 = s.a((CharSequence) j1Var2.b(), time);
            } else {
                objA2 = String.valueOf(b(context, time.hour)) + ((Object) s.a((CharSequence) j1Var3.b(), time));
            }
            sb6.append(objA2);
            return sb6.toString();
        }
        if (i16 != i17 || time.getWeekNumber() != time2.getWeekNumber()) {
            if (time.year == time2.year) {
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                return z16 ? s.a((CharSequence) f338817d.b(), time) : zI ? s.a(String.format(locale, (String) H.b(), ""), time) : s.a(String.format(locale, (String) I.b(), c(context, time.hour * 3600000)), time);
            }
            Locale locale2 = context.getResources().getConfiguration().getLocales().get(0);
            return z16 ? s.a((CharSequence) f338818e.b(), time) : zI ? s.a(String.format(locale2, (String) f338813J.b(), ""), time) : s.a(String.format(locale2, (String) K.b(), c(context, time.hour * 3600000)), time);
        }
        CharSequence charSequenceA = s.a("E ", time);
        if (z16) {
            return charSequenceA;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(String.valueOf(charSequenceA));
        if (zI) {
            objA = s.a((CharSequence) j1Var2.b(), time);
        } else {
            objA = String.valueOf(b(context, time.hour)) + ((Object) s.a((CharSequence) j1Var3.b(), time));
        }
        sb7.append(objA);
        return sb7.toString();
    }

    public static String g(String str, long j16) {
        String string = android.text.format.DateFormat.format(str, j16).toString();
        if (x8.K0(string)) {
            return "";
        }
        String strTrim = string.trim();
        return strTrim.startsWith("0") ? strTrim.substring(1) : strTrim;
    }

    public static String h(Context context, int i16) {
        int i17;
        long j16 = i16 * 1000;
        String str = "";
        if (j16 < 3600000) {
            return "";
        }
        GregorianCalendar gregorianCalendar = (GregorianCalendar) N.get();
        gregorianCalendar.setTimeInMillis(System.currentTimeMillis());
        GregorianCalendar gregorianCalendar2 = (GregorianCalendar) O.get();
        gregorianCalendar2.set(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5), 0, 0, 0);
        gregorianCalendar2.set(14, 0);
        long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
        j1 j1Var = f338816c;
        if (timeInMillis >= 0 && timeInMillis < 86400000) {
            return "" + ((Object) c(context, timeInMillis)) + ";" + g((String) j1Var.b(), j16);
        }
        long timeInMillis2 = j16 - (gregorianCalendar2.getTimeInMillis() - 86400000);
        if (timeInMillis2 >= 0 && timeInMillis2 < 86400000) {
            return ((String) f338820g.b()) + " " + ((Object) c(context, timeInMillis2)) + ";" + g((String) j1Var.b(), j16);
        }
        long timeInMillis3 = j16 - (gregorianCalendar2.getTimeInMillis() - 172800000);
        if (timeInMillis3 >= 0 && timeInMillis3 < 86400000) {
            return ((String) f338823j.b()) + " " + ((Object) c(context, timeInMillis3)) + ";" + g((String) j1Var.b(), j16);
        }
        long timeInMillis4 = j16 - (gregorianCalendar2.getTimeInMillis() + 86400000);
        if (timeInMillis4 >= 0 && timeInMillis4 < 86400000) {
            return ((String) f338824k.b()) + " " + ((Object) c(context, timeInMillis4)) + ";" + g((String) j1Var.b(), j16);
        }
        long timeInMillis5 = j16 - (gregorianCalendar2.getTimeInMillis() + 172800000);
        if (timeInMillis5 >= 0 && timeInMillis5 < 86400000) {
            return ((String) f338825l.b()) + " " + ((Object) c(context, timeInMillis5)) + ";" + g((String) j1Var.b(), j16);
        }
        GregorianCalendar gregorianCalendar3 = (GregorianCalendar) P.get();
        gregorianCalendar3.setTimeInMillis(j16);
        int i18 = gregorianCalendar3.get(11);
        if (gregorianCalendar.get(1) == gregorianCalendar3.get(1) && gregorianCalendar.get(3) == gregorianCalendar3.get(3)) {
            int i19 = gregorianCalendar3.get(7);
            StringBuilder sb6 = new StringBuilder();
            switch (i19) {
                case 1:
                    str = (String) f338826m.b();
                    break;
                case 2:
                    str = (String) f338827n.b();
                    break;
                case 3:
                    str = (String) f338828o.b();
                    break;
                case 4:
                    str = (String) f338829p.b();
                    break;
                case 5:
                    str = (String) f338830q.b();
                    break;
                case 6:
                    str = (String) f338831r.b();
                    break;
                case 7:
                    str = (String) f338832s.b();
                    break;
            }
            sb6.append(str);
            sb6.append(" ");
            sb6.append((Object) b(context, i18));
            sb6.append(";");
            sb6.append(g((String) j1Var.b(), j16));
            return sb6.toString();
        }
        if (gregorianCalendar.get(1) != gregorianCalendar3.get(1)) {
            i17 = 1;
        } else {
            if (gregorianCalendar.get(3) + 1 == gregorianCalendar3.get(3)) {
                int i26 = gregorianCalendar3.get(7);
                StringBuilder sb7 = new StringBuilder();
                switch (i26) {
                    case 1:
                        str = (String) f338833t.b();
                        break;
                    case 2:
                        str = (String) f338834u.b();
                        break;
                    case 3:
                        str = (String) f338835v.b();
                        break;
                    case 4:
                        str = (String) f338836w.b();
                        break;
                    case 5:
                        str = (String) f338837x.b();
                        break;
                    case 6:
                        str = (String) f338838y.b();
                        break;
                    case 7:
                        str = (String) f338839z.b();
                        break;
                }
                sb7.append(str);
                sb7.append(" ");
                sb7.append((Object) b(context, i18));
                sb7.append(";");
                sb7.append(g((String) j1Var.b(), j16));
                return sb7.toString();
            }
            i17 = 1;
        }
        if (gregorianCalendar.get(i17) == gregorianCalendar3.get(i17)) {
            return ((Object) android.text.format.DateFormat.format((CharSequence) f338817d.b(), j16)) + " " + ((Object) b(context, i18)) + ";" + g((String) j1Var.b(), j16);
        }
        return ((Object) android.text.format.DateFormat.format((CharSequence) f338818e.b(), j16)) + " " + ((Object) b(context, i18)) + ";" + g((String) j1Var.b(), j16);
    }

    public static boolean i() {
        if (System.currentTimeMillis() - 0 > 30000) {
            try {
                Q = android.text.format.DateFormat.is24HourFormat(a3.f181960a);
            } catch (Exception e16) {
                m2.n("MicroMsg.TimeUtil", e16, "", new Object[0]);
            }
        }
        return Q;
    }
}
