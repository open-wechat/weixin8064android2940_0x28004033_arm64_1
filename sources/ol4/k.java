package ol4;

import bv4.n0;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.ba;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import vz1.d2;
import vz1.g4;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class k {
    public static d2 a(long j16) {
        return ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().v(j16);
    }

    public static String b(String str, int i16) {
        return rj.k.g((str + i16 + System.currentTimeMillis()).getBytes());
    }

    public static String c(zk0 zk0Var) {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 27;
        baVar.f212395f = zk0Var;
        favoriteOperationEvent.e();
        return favoriteOperationEvent.f51592h.f212474c;
    }

    public static String d(float f16) {
        return f16 < 1024.0f ? String.format("%.1fB", Float.valueOf(f16)) : f16 < 1048576.0f ? String.format("%.1fKB", Float.valueOf(f16 / 1024.0f)) : f16 < 1.0737418E9f ? String.format("%.1fMB", Float.valueOf((f16 / 1024.0f) / 1024.0f)) : String.format("%.1fGB", Float.valueOf(((f16 / 1024.0f) / 1024.0f) / 1024.0f));
    }

    public static String e(zk0 zk0Var) {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 27;
        baVar.f212395f = zk0Var;
        favoriteOperationEvent.e();
        return favoriteOperationEvent.f51592h.f212475d;
    }

    public static float f(long j16) {
        float f16 = j16 / 1000.0f;
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        return Math.round(f16);
    }

    public static void g(tl0 tl0Var, long j16, String str) {
        String strGroup;
        int iIndexOf;
        int i16;
        int iIndexOf2;
        int iIndexOf3;
        ArrayList arrayList = new ArrayList();
        if (x8.K0(str) || str.length() == 0) {
            return;
        }
        Matcher matcher = Pattern.compile("<object[^>]*>", 2).matcher(str);
        while (matcher.find() && (iIndexOf = (strGroup = matcher.group()).indexOf("WeNote_")) != -1 && (iIndexOf2 = strGroup.indexOf("\"", (i16 = iIndexOf + 1))) != -1 && (iIndexOf3 = strGroup.indexOf(" ", i16)) != -1) {
            if (iIndexOf2 >= iIndexOf3) {
                iIndexOf2 = iIndexOf3;
            }
            arrayList.add(strGroup.substring(iIndexOf, iIndexOf2));
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = tl0Var.f410838f.iterator();
        int i17 = 0;
        int i18 = 0;
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            if (i17 == 0) {
                zk0Var.w0("WeNoteHtmlFile");
                i17++;
                linkedList.add(zk0Var);
            } else {
                if (zk0Var.I == 1) {
                    zk0Var.w0("-1");
                } else {
                    zk0Var.w0((String) arrayList.get(i18));
                    i18++;
                }
                linkedList.add(zk0Var);
            }
        }
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 33;
        baVar.f212393d = tl0Var;
        tl0Var.f410838f = linkedList;
        baVar.f212394e = j16;
        favoriteOperationEvent.e();
    }

    public static void h(long j16, String str) {
        LinkedList linkedList;
        if (j16 <= 0) {
            return;
        }
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 34;
        baVar.f212394e = j16;
        favoriteOperationEvent.e();
        tl0 tl0Var = baVar.f212393d;
        if (tl0Var != null && (linkedList = tl0Var.f410838f) != null && linkedList.size() > 1 && ((zk0) baVar.f212393d.f410838f.get(0)).G1 == null) {
            m2.j("MicroMsg.WNNoteFavLogic", "Note: Htmlid is null,  do updateFavItemHtmlIdStorage", null);
            if (x8.K0(str) || !w6.k(str)) {
                return;
            }
            try {
                g(baVar.f212393d, j16, w6.N(str));
            } catch (Exception e16) {
                m2.e("MicroMsg.WNNoteFavLogic", "Note: FileNotFoundException :%s", e16.getMessage());
            }
        }
    }
}
