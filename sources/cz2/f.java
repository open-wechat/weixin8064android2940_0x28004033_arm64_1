package cz2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import nt0.n8;
import wq4.g25;
import wq4.ii3;
import wq4.ko6;
import wq4.lo6;

/* loaded from: classes10.dex */
public abstract class f {
    public static String a(long j16) {
        Context context = a3.f181960a;
        double d16 = j16;
        if (d16 <= 60.0d) {
            return context.getString(R.string.g3o, String.valueOf(j16));
        }
        double d17 = d16 / 60.0d;
        int i16 = (int) d17;
        if (d17 - i16 > 0.0d) {
            i16++;
        }
        return context.getString(R.string.g3n, String.valueOf(i16));
    }

    public static String b(long j16) {
        Context context = a3.f181960a;
        if (d(j16, 6) == 0) {
            return new SimpleDateFormat("HH:mm", Locale.US).format(new Date(j16));
        }
        return d(j16, 6) == -1 ? context.getString(R.string.g3j) : new SimpleDateFormat("MM/dd", Locale.US).format(new Date(j16));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(android.content.Context r10) {
        /*
            java.lang.Class<lb0.n> r0 = lb0.n.class
            bv4.m r0 = bv4.n0.c(r0)
            lb0.n r0 = (lb0.n) r0
            kb0.r r0 = (kb0.r) r0
            r0.getClass()
            boolean r0 = nd4.p0.f()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            r0 = 2131769866(0x7f103a0a, float:1.9171019E38)
            goto Lae
        L1a:
            java.lang.Class<lb0.n> r0 = lb0.n.class
            bv4.m r0 = bv4.n0.c(r0)
            lb0.n r0 = (lb0.n) r0
            kb0.r r0 = (kb0.r) r0
            r0.getClass()
            boolean r0 = nd4.p0.e()
            r3 = 2131769865(0x7f103a09, float:1.9171017E38)
            if (r0 == 0) goto L33
        L30:
            r0 = r3
            goto Lae
        L33:
            boolean r0 = wv0.i.a()
            r4 = 2131769864(0x7f103a08, float:1.9171015E38)
            if (r0 == 0) goto L3f
        L3c:
            r0 = r4
            goto Lae
        L3f:
            boolean r0 = gp.b.H()
            r5 = 2131769860(0x7f103a04, float:1.9171007E38)
            if (r0 == 0) goto L4b
        L48:
            r0 = r5
            goto Lae
        L4b:
            wv0.b r0 = wv0.l.a()
            if (r0 == 0) goto L9b
            wv0.b r0 = wv0.l.a()
            u34.t r0 = (u34.t) r0
            monitor-enter(r0)
            s34.b r6 = r0.f369666b     // Catch: java.lang.Throwable -> L98
            java.util.LinkedList r6 = r6.f351687d     // Catch: java.lang.Throwable -> L98
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L98
        L60:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L98
            if (r7 == 0) goto L92
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L98
            s34.a r7 = (s34.a) r7     // Catch: java.lang.Throwable -> L98
            int r8 = r7.f351686f     // Catch: java.lang.Throwable -> L98
            if (r8 == 0) goto L71
            goto L60
        L71:
            java.util.LinkedList r7 = r7.f351685e     // Catch: java.lang.Throwable -> L98
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L98
        L77:
            boolean r8 = r7.hasNext()     // Catch: java.lang.Throwable -> L98
            if (r8 == 0) goto L60
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L98
            wq4.f76 r8 = (wq4.f76) r8     // Catch: java.lang.Throwable -> L98
            java.lang.String r9 = nt0.w1.s()     // Catch: java.lang.Throwable -> L98
            java.lang.String r8 = r8.f398857e     // Catch: java.lang.Throwable -> L98
            boolean r8 = r9.equals(r8)     // Catch: java.lang.Throwable -> L98
            if (r8 == 0) goto L77
            monitor-exit(r0)
            r0 = r1
            goto L94
        L92:
            monitor-exit(r0)
            r0 = r2
        L94:
            if (r0 == 0) goto L9b
            r0 = r1
            goto L9c
        L98:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        L9b:
            r0 = r2
        L9c:
            if (r0 == 0) goto L9f
            goto L3c
        L9f:
            boolean r0 = gp.b.a()
            if (r0 == 0) goto La6
            goto L30
        La6:
            boolean r0 = gp.b.d()
            if (r0 == 0) goto Lad
            goto L48
        Lad:
            r0 = r2
        Lae:
            if (r0 != 0) goto Lb1
            return r1
        Lb1:
            r1 = 2131756318(0x7f10051e, float:1.914354E38)
            tw4.e1.i(r10, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cz2.f.c(android.content.Context):boolean");
    }

    public static long d(long j16, int i16) {
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(i16, 1);
        long timeInMillis2 = calendar.getTimeInMillis() - timeInMillis;
        return (j16 / timeInMillis2) - (Calendar.getInstance().getTimeInMillis() / timeInMillis2);
    }

    public static ii3 e() {
        Object objM = n8.b().q().m(y2.USERINFO_IPCALL_ACCOUNT_CACHE_STRING, null);
        if (objM != null) {
            ii3 ii3Var = new ii3();
            try {
                ii3Var.parseFrom(x8.h(objM.toString()));
                m2.j("MicroMsg.IPCallUtil", "[royle]parse success,Coupons:%s,Wording:%s,Title:%s,Desc:%s,ImgPath:%s,UrlPath:%s,Balance:%s,PVWording:%s,PackageMsg:%s", ii3Var.f401606d, ii3Var.f401607e, ii3Var.f401608f, ii3Var.f401609g, ii3Var.f401610h, ii3Var.f401611i, ii3Var.f401612m, ii3Var.f401613n, ii3Var.f401620u);
                return ii3Var;
            } catch (IOException e16) {
                m2.j("MicroMsg.IPCallUtil", "[royle]parse exception:%s", e16.getMessage());
            }
        }
        return null;
    }

    public static String f() {
        String string = a3.f181960a.getSharedPreferences("IPCall_LastInputPref", 0).getString("IPCall_LastInputCountryCode", "");
        return !x8.K0(string) ? string.replace("+", "") : c.h();
    }

    public static lo6 g(LinkedList linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return null;
        }
        lo6 lo6Var = new lo6();
        lo6Var.f404292d = linkedList.size();
        lo6Var.f404293e = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            g25 g25Var = (g25) it.next();
            ko6 ko6Var = new ko6();
            int i16 = 0;
            try {
                byte[] address = InetAddress.getByName(g25Var.f399576d).getAddress();
                if (address != null) {
                    int i17 = 0;
                    for (byte b16 : address) {
                        i17 = (i17 << 8) | (b16 & 255);
                    }
                    i16 = i17;
                }
            } catch (UnknownHostException e16) {
                m2.n("MicroMsg.IPCallUtil", e16, "", new Object[0]);
            }
            ko6Var.f403319d = i16;
            ko6Var.f403320e = g25Var.f399577e;
            ko6Var.f403321f = g25Var.f399576d;
            lo6Var.f404293e.add(ko6Var);
        }
        return lo6Var;
    }

    public static String h(int i16) {
        Context context = a3.f181960a;
        if (i16 != 1 && i16 != 2) {
            return i16 != 6 ? i16 != 7 ? context.getString(R.string.g4x) : context.getString(R.string.g4u) : context.getString(R.string.g4t);
        }
        return context.getString(R.string.g4x);
    }

    public static String i(String str) {
        return str.replace("-", "").replace(" ", "").replace("(", "").replace(")", "").trim();
    }
}
