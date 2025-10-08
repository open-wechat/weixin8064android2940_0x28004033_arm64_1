package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pm6;
import wq4.sm3;
import wq4.to5;
import wq4.uo5;

/* loaded from: classes14.dex */
public abstract class i {
    public static uo5 a(String str) {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return null;
        }
        byte[] bArrA = gx1.c.a(str + i16);
        if (bArrA != null && bArrA.length > 0) {
            uo5 uo5Var = new uo5();
            try {
                uo5Var.parseFrom(bArrA);
                return uo5Var;
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.SessionPageMatchingCache", e16, "SessionPageMatchingCache.read: %s", e16.getMessage());
            }
        }
        return null;
    }

    public static void b(uo5 uo5Var, String str) {
        int i16;
        if (uo5Var == null || (i16 = fx1.b.i()) == 0) {
            return;
        }
        try {
            gx1.c.d(str + i16, uo5Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.SessionPageMatchingCache", e16, "SessionPageMatchingCache.write: %s", e16.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(wq4.sm3 r15) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cy1.i.c(wq4.sm3):void");
    }

    public static void d(pm6 pm6Var, String str, uo5 uo5Var, boolean z16) {
        sm3 sm3Var;
        String strH;
        if (uo5Var != null) {
            LinkedList linkedList = uo5Var.f411812d;
            if (linkedList.isEmpty()) {
                return;
            }
            String strH2 = fx1.b.h(str);
            Iterator it = linkedList.iterator();
            boolean z17 = false;
            while (it.hasNext()) {
                to5 to5Var = (to5) it.next();
                if (to5Var != null) {
                    LinkedList linkedList2 = to5Var.f410906i;
                    if (!linkedList2.isEmpty() && (sm3Var = (sm3) linkedList2.getLast()) != null && (strH = fx1.b.h(sm3Var.f410011d)) != null && strH.equals(strH2)) {
                        sm3Var.f410018n.add(pm6Var);
                        z17 = true;
                    }
                }
            }
            if (z17) {
                if (z16) {
                    b(uo5Var, "mmkv_key_hellSPMatchinghe_");
                } else {
                    b(uo5Var, "mmkv_key_hellSPMatchSuche_");
                }
            }
        }
    }

    public static void e() {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return;
        }
        try {
            gx1.c.d("mmkv_key_hellSPMatchinghe_" + i16, new byte[0]);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.SessionPageMatchingCache", e16, "SessionPageMatchingCache.reset: %s", e16.getMessage());
        }
    }
}
