package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import com.tencent.mm.R;
import wq4.al0;
import wq4.il0;
import wq4.rh4;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class ea {
    public static String a(Context context, int i16) {
        return "[" + context.getResources().getString(i16) + "]";
    }

    public static String b(Context context, zk0 zk0Var) {
        int i16 = zk0Var.I;
        if (i16 != 3) {
            if (i16 == 10) {
                return a(context, R.string.cbg) + " " + zk0Var.A1.f394863g.f409983d;
            }
            if (i16 == 16) {
                return a(context, R.string.cay);
            }
            if (i16 != 20) {
                if (i16 != 22) {
                    if (i16 != 29) {
                        if (i16 == 5) {
                            return a(context, R.string.cdf) + " " + zk0Var.f416077d;
                        }
                        if (i16 == 6) {
                            il0 il0Var = zk0Var.A1.f394861e;
                            if (il0Var == null) {
                                return a(context, R.string.cd_);
                            }
                            if (c(il0Var.f401695o)) {
                                return a(context, R.string.cd_) + " " + il0Var.f401695o;
                            }
                            return a(context, R.string.cd_) + " " + il0Var.f401693m;
                        }
                        if (i16 != 7) {
                            if (i16 == 8) {
                                return a(context, R.string.f47152cd1) + " " + zk0Var.f416077d;
                            }
                            if (i16 != 32) {
                                if (i16 == 33) {
                                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                                    al0 al0Var = zk0Var.A1;
                                    return x74.d.p(context2, al0Var != null ? al0Var.G : null) + " " + zk0Var.f416077d;
                                }
                            }
                        }
                    }
                    al0 al0Var2 = zk0Var.A1;
                    rh4 rh4Var = al0Var2 != null ? al0Var2.C : null;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(x74.l.e(context, rh4Var != null ? rh4Var.getInteger(18) : 0));
                    sb6.append(" ");
                    sb6.append(zk0Var.f416077d);
                    return sb6.toString();
                }
                if (!vz1.o1.e0()) {
                    return a(context, R.string.cdf) + " " + zk0Var.f416077d;
                }
                return "";
            }
        }
        return a(context, R.string.cdh) + " " + d(context, (int) vz1.o1.V(zk0Var.f416120y));
    }

    public static boolean c(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        return !str.equals(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f48232gh1));
    }

    public static String d(Context context, int i16) {
        if (i16 <= 0) {
            return context.getString(R.string.f47157ce0, 0);
        }
        int i17 = i16 / 60;
        int i18 = i16 % 60;
        return i17 == 0 ? context.getString(R.string.f47157ce0, Integer.valueOf(i18)) : context.getString(R.string.cdz, Integer.valueOf(i17), Integer.valueOf(i18));
    }
}
