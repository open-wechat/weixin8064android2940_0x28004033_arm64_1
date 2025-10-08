package kg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import rj.k;
import wq4.gc;
import wq4.nh5;
import wq4.oh5;
import wq4.ph5;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a */
    public static List f289158a;

    public static boolean a(gc gcVar, int i16) {
        if (gcVar.f399781u == i16 && gcVar.f399779s != null) {
            return true;
        }
        Iterator it = gcVar.f399778r.iterator();
        while (it.hasNext()) {
            if (((ph5) it.next()).f407379d == i16) {
                return true;
            }
        }
        return false;
    }

    public static String b() {
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().e());
        sb6.append("backup/");
        return sb6.toString();
    }

    public static String c(String str) throws NoSuchAlgorithmException {
        String str2;
        String str3 = "";
        if (str == null) {
            return "";
        }
        String strG = k.g(str.getBytes());
        if (strG.length() >= 1) {
            str2 = strG.charAt(0) + "/";
        } else {
            str2 = "";
        }
        if (strG.length() >= 2) {
            str3 = strG.charAt(1) + "/";
        }
        return str2 + str3;
    }

    public static String d(gc gcVar, int i16, String str) {
        LinkedList linkedList;
        nh5 nh5Var;
        if (gcVar.f399781u == i16 && (nh5Var = gcVar.f399779s) != null) {
            return k.g(nh5Var.f405660f.f181696a);
        }
        LinkedList linkedList2 = gcVar.f399778r;
        if (linkedList2 != null && (linkedList = gcVar.f399777q) != null) {
            Iterator it = linkedList2.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == i16) {
                    String str2 = ((oh5) linkedList.get(i17)).f406577d;
                    if (x8.K0(str) || str2.endsWith(str)) {
                        if (w6.k(f(str2))) {
                            return str2;
                        }
                        return null;
                    }
                    i17++;
                }
                i17++;
            }
        }
        return null;
    }

    public static int e(gc gcVar, int i16) {
        LinkedList linkedList;
        if (gcVar.f399781u == i16) {
            nh5 nh5Var = gcVar.f399779s;
            if (nh5Var == null) {
                return 0;
            }
            return nh5Var.f405660f.f181696a.length;
        }
        LinkedList linkedList2 = gcVar.f399778r;
        if (linkedList2 != null && (linkedList = gcVar.f399777q) != null) {
            Iterator it = linkedList2.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == i16) {
                    return (int) w6.l(f(((oh5) linkedList.get(i17)).f406577d));
                }
                i17++;
            }
        }
        return 0;
    }

    public static String f(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        return b() + "backupMeida/" + c(str) + str;
    }

    public static byte[] g(gc gcVar, int i16) {
        LinkedList linkedList;
        nh5 nh5Var;
        if (gcVar.f399781u == i16 && (nh5Var = gcVar.f399779s) != null) {
            return nh5Var.f405660f.f181696a;
        }
        LinkedList linkedList2 = gcVar.f399778r;
        if (linkedList2 != null && (linkedList = gcVar.f399777q) != null) {
            Iterator it = linkedList2.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == i16) {
                    String strF = f(((oh5) linkedList.get(i17)).f406577d);
                    int iL = (int) w6.l(strF);
                    if (iL != 0 && iL <= 1048576) {
                        return w6.O(strF, 0, -1);
                    }
                    m2.e("MicroMsg.BakUtil", "thumb not exist or  too big!", null);
                    return null;
                }
                i17++;
            }
        }
        return null;
    }

    public static boolean h(gc gcVar, int i16, String str) {
        nh5 nh5Var;
        if (gcVar.f399781u != i16 || (nh5Var = gcVar.f399779s) == null) {
            String strD = d(gcVar, i16, null);
            if (x8.K0(strD)) {
                return false;
            }
            w6.c(f(strD), str);
            return true;
        }
        byte[] bArr = nh5Var.f405660f.f181696a;
        if (bArr.length <= 0) {
            return false;
        }
        w6.T(str, bArr, 0, bArr.length);
        return true;
    }
}
