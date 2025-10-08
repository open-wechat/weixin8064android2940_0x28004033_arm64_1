package com.tencent.mm.console;

import android.content.SharedPreferences;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z6;
import java.io.BufferedReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import tq4.lf;

/* loaded from: classes9.dex */
public abstract class j0 {

    /* renamed from: a */
    public static final HashSet f61729a;

    static {
        int i16 = jo.j.f281543a;
        int i17 = jo.q.f281551a;
        int i18 = jo.s.f281553a;
        int i19 = jo.m.f281546a;
        int i26 = jo.n.f281547a;
        int i27 = jo.h.f281541a;
        int i28 = jo.i.f281542a;
        int i29 = jo.w.f281556a;
        int i36 = jo.t.f281554a;
        int i37 = jo.x.f281557a;
        int i38 = jo.v.f281555a;
        int i39 = jo.l.f281545a;
        int i46 = jo.r.f281552a;
        so4.b.b(new jo.c(), "//clearrecent");
        int i47 = jo.f.f281539a;
        int i48 = jo.b.f281534a;
        int i49 = jo.e.f281538a;
        int i56 = jo.o.f281548a;
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        int i57 = jo.k.f281544a;
        so4.b.b(jo.g.f281540a, "//clearEcsGiftReddot");
        so4.b.b(new jo.a(), "//showyuanbao");
        int i58 = jo.d.f281537a;
        HashSet hashSet = new HashSet();
        f61729a = hashSet;
        hashSet.add("//uplog");
        hashSet.add("//pullxlog");
        hashSet.add("//clearxlog");
        hashSet.add("//upcrash");
        hashSet.add("//getfpkey");
        hashSet.add("//voipdebug");
        hashSet.add("//setkey");
        hashSet.add("//wxcamera");
        hashSet.add("//setNfcOpenUrl");
        hashSet.add("//resetwxspace");
        hashSet.add("//showyuanbao");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.console.j0.a(android.content.Context, java.lang.String):boolean");
    }

    public static String b(String str) {
        int iIndexOf = str.indexOf(" ");
        return iIndexOf < 0 ? "" : str.substring(iIndexOf).trim();
    }

    public static boolean c(String str) {
        Iterator it = f61729a.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static StringBuilder d(int i16) throws Throwable {
        BufferedReader bufferedReader;
        boolean z16 = x8.f182599a;
        Date date = new Date(System.currentTimeMillis() - (i16 * 86400000));
        String str = vj0.b.a() + "crash_" + new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(date) + ".txt";
        StringBuilder sb6 = new StringBuilder();
        if (w6.k(str)) {
            return new StringBuilder(" day -" + i16 + " no crash.");
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new z6(str));
                    try {
                    } catch (Exception e16) {
                        e = e16;
                        bufferedReader2 = bufferedReader;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CommandProcessor", e, "", new Object[0]);
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return sb6;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Exception unused2) {
        }
        if (x8.K0(bufferedReader.readLine())) {
            bufferedReader.close();
            StringBuilder sb7 = new StringBuilder("read day -" + i16 + "file failed");
            try {
                bufferedReader.close();
            } catch (Exception unused3) {
            }
            return sb7;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb6.append(new String(Base64.decode(line.split("error_")[1], 0)).split("#accinfo.uin=")[1]);
            sb6.append("\n_____________________________________\n");
        }
        bufferedReader.close();
        return sb6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2622:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:2624:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:2762:0x0f49  */
    /* JADX WARN: Removed duplicated region for block: B:3774:0x2b40  */
    /* JADX WARN: Removed duplicated region for block: B:3783:0x2b72  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v508 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(android.content.Context r32, java.lang.String r33, java.lang.String r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 15306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.console.j0.e(android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    public static void f(int i16) {
        SharedPreferences sharedPreferencesC = com.tencent.mm.sdk.platformtools.o4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, "sp_sns_dynswitch_stg", 4, false);
        if (i16 == -1) {
            sharedPreferencesC.edit().remove("st_sw_use_vcodec_img").commit();
            return;
        }
        if (i16 == 0) {
            sharedPreferencesC.edit().putBoolean("st_sw_use_vcodec_img", false).commit();
        } else if (i16 == 1) {
            sharedPreferencesC.edit().putBoolean("st_sw_use_vcodec_img", true).commit();
        } else {
            throw new IllegalArgumentException("Bad op parameter: " + i16);
        }
    }

    public static void g(int i16) {
        SharedPreferences sharedPreferencesC = com.tencent.mm.sdk.platformtools.o4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, "sp_sns_dynswitch_stg", 4, false);
        if (i16 == -1) {
            sharedPreferencesC.edit().remove("st_sw_use_wxpc_img").commit();
            return;
        }
        if (i16 == 0) {
            sharedPreferencesC.edit().putBoolean("st_sw_use_wxpc_img", false).commit();
        } else if (i16 == 1) {
            sharedPreferencesC.edit().putBoolean("st_sw_use_wxpc_img", true).commit();
        } else {
            throw new IllegalArgumentException("Bad op parameter: " + i16);
        }
    }

    public static int h(String str) {
        if (str.startsWith("//") && str.length() > 2) {
            int iIndexOf = str.indexOf(" ");
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                int iO = x8.O(str.substring(2, iIndexOf), 0);
                int i16 = lf.f366626g % 256;
                if (i16 != 0 && iO >= i16 && iO % i16 == 0) {
                    return iO / i16;
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }
}
