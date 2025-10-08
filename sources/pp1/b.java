package pp1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import rg0.j1;
import rj.k;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class b {
    public static String a(String str, int i16) {
        return k.g((str + i16 + System.currentTimeMillis()).getBytes());
    }

    public static r6 b(String str) {
        r6 r6Var = new r6(String.format("%s%s/%d/", j1.u().e(), "chatroom_notice/", Integer.valueOf(str.hashCode() & 255)));
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.H();
        }
        return r6Var;
    }

    public static String c(zk0 zk0Var) {
        boolean z16;
        if (zk0Var == null) {
            return "";
        }
        String str = zk0Var.T;
        if (x8.K0(str) || !j1.a()) {
            return "";
        }
        r6 r6VarB = b(str);
        if (zk0Var.I != 8 || x8.K0(zk0Var.f416077d)) {
            z16 = false;
        } else {
            str = zk0Var.f416077d;
            r6VarB = b(zk0Var.T);
            z16 = true;
        }
        String str2 = zk0Var.K;
        if (str2 != null && str2.trim().length() > 0 && !z16) {
            str = str + "." + zk0Var.K;
        }
        r6 r6Var = new r6(r6VarB, str);
        if (r6Var.m() || x8.K0(zk0Var.M)) {
            return r6Var.o();
        }
        String strG = k.g((zk0Var.M + zk0Var.T).getBytes());
        if (x8.K0(strG)) {
            return r6Var.o();
        }
        String str3 = zk0Var.K;
        if (str3 != null && str3.trim().length() > 0) {
            strG = strG + "." + zk0Var.K;
        }
        r6 r6Var2 = new r6(r6VarB, strG);
        if (r6Var2.m()) {
            return r6Var2.o();
        }
        String str4 = zk0Var.T;
        String str5 = zk0Var.K;
        if (str5 != null && str5.trim().length() > 0) {
            str4 = str4 + "." + zk0Var.K;
        }
        return new r6(r6VarB, str4).o();
    }

    public static String d(float f16) {
        return f16 < 1024.0f ? String.format("%.1fB", Float.valueOf(f16)) : f16 < 1048576.0f ? String.format("%.1fKB", Float.valueOf(f16 / 1024.0f)) : f16 < 1.0737418E9f ? String.format("%.1fMB", Float.valueOf((f16 / 1024.0f) / 1024.0f)) : String.format("%.1fGB", Float.valueOf(((f16 / 1024.0f) / 1024.0f) / 1024.0f));
    }

    public static String e(zk0 zk0Var) {
        if (zk0Var == null || x8.K0(zk0Var.T)) {
            return "";
        }
        String str = zk0Var.T + "_t";
        return new r6(b(str), str).o();
    }
}
