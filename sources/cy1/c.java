package cy1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.ks4;
import wq4.um3;

/* loaded from: classes14.dex */
public abstract class c {
    public static void a(ks4 ks4Var) {
        ks4 ks4Var2;
        um3 um3VarI = i();
        if (um3VarI == null) {
            um3VarI = new um3();
        }
        com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.a(ks4Var);
        boolean zIsEmpty = um3VarI.f411767f.isEmpty();
        LinkedList linkedList = um3VarI.f411767f;
        if (!zIsEmpty && (ks4Var2 = (ks4) linkedList.getLast()) != null && ks4Var2.f403419s != 1) {
            String strB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var2.f403407d);
            String strB2 = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var.f403407d);
            if (strB != null && strB.equals(strB2)) {
                ks4Var2.f403419s = 1;
                ks4Var2.f403413m = System.currentTimeMillis();
                m2.j("HABBYGE-MALI.HellSessionDao", "onSessionClose-addSession: %s", ks4Var2.f403407d);
            }
        }
        linkedList.addLast(ks4Var);
        um3VarI.f411768g = linkedList.size() - 1;
        if (!com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.m(ks4Var.f403407d)) {
            um3VarI.f411773o = true;
        }
        m2.j("HABBYGE-MALI.HellSessionDao", "addSession: %s, %b", ks4Var.f403407d, Boolean.valueOf(um3VarI.f411773o));
        m(um3VarI);
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m2.j("HABBYGE-MALI.HellSessionDao", "HellSessionDao, clearCurSession: %s", str);
        um3 um3VarI = i();
        if (um3VarI != null) {
            LinkedList linkedList = um3VarI.f411767f;
            if (linkedList.isEmpty()) {
                return;
            }
            int size = linkedList.size();
            m2.j("HABBYGE-MALI.HellSessionDao", "clearCurSession, length: %s, %d", str, Integer.valueOf(size));
            for (int i16 = size - 1; i16 >= 0; i16--) {
                ks4 ks4Var = (ks4) linkedList.get(i16);
                if (ks4Var != null) {
                    m2.j("HABBYGE-MALI.HellSessionDao", "clearCurSession, length: %s", ks4Var.f403407d);
                    if (str.equals(ks4Var.f403407d)) {
                        linkedList.remove(i16);
                        um3VarI.f411768g = linkedList.size() - 1;
                        m(um3VarI);
                        return;
                    }
                }
            }
        }
    }

    public static ks4 c(ks4 ks4Var, String str, long j16) {
        ks4 ks4Var2 = new ks4();
        ks4Var2.f403407d = str;
        ks4Var2.f403410g = ks4Var.f403410g;
        ks4Var2.f403415o = ks4Var.f403415o;
        ks4Var2.f403416p = false;
        ks4Var2.f403419s = 0;
        ks4Var2.f403411h = ks4Var.f403411h;
        ks4Var2.f403417q = ks4Var.f403417q;
        ks4Var2.f403414n = ks4Var.f403414n;
        ks4Var2.f403415o = ks4Var.f403415o;
        ks4Var2.f403408e = d();
        ks4Var2.f403412i = j16;
        ks4Var2.f403418r = ks4Var.f403418r;
        return ks4Var2;
    }

    public static long d() {
        um3 um3VarI = i();
        if (um3VarI == null) {
            um3VarI = new um3();
        }
        long j16 = um3VarI.f411772n;
        um3VarI.f411772n = 1 + j16;
        m(um3VarI);
        return j16;
    }

    public static ks4 e() {
        um3 um3VarI = i();
        if (um3VarI != null && h(um3VarI)) {
            return (ks4) um3VarI.f411767f.get(um3VarI.f411768g);
        }
        return null;
    }

    public static ks4 f() {
        um3 um3VarI = i();
        if (um3VarI != null) {
            LinkedList linkedList = um3VarI.f411767f;
            if (!linkedList.isEmpty()) {
                m2.j("HABBYGE-MALI.HellSessionDao", "getLastSession, hellSession: %s", Integer.valueOf(um3VarI.f411768g));
                if (h(um3VarI)) {
                    int i16 = um3VarI.f411768g;
                    if (i16 - 1 < 0) {
                        return null;
                    }
                    return (ks4) linkedList.get(i16 - 1);
                }
            }
        }
        return null;
    }

    public static ks4 g(String str) {
        um3 um3VarI;
        int i16;
        if (str != null && (um3VarI = i()) != null) {
            LinkedList linkedList = um3VarI.f411767f;
            if (!linkedList.isEmpty()) {
                for (int size = linkedList.size() - 1; size >= 0; size--) {
                    ks4 ks4Var = (ks4) linkedList.get(size);
                    if (ks4Var != null && str.equals(ks4Var.f403407d) && size - 1 >= 0) {
                        return (ks4) linkedList.get(i16);
                    }
                }
            }
        }
        return null;
    }

    public static boolean h(um3 um3Var) {
        int i16;
        return um3Var != null && (i16 = um3Var.f411768g) >= 0 && i16 < um3Var.f411767f.size();
    }

    public static um3 i() {
        byte[] bArrA = gx1.c.a("mmkv_key_hell_sessions");
        if (bArrA != null && bArrA.length > 0) {
            um3 um3Var = new um3();
            try {
                um3Var.parseFrom(bArrA);
                return um3Var;
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.HellSessionDao", e16, "HellSessionDao._read", new Object[0]);
            }
        }
        return null;
    }

    public static void j() {
        m2.j("HABBYGE-MALI.HellSessionDao", "HellSessionDao, reset", null);
        gx1.c.d("mmkv_key_hell_sessions", new byte[0]);
    }

    public static void k(um3 um3Var) {
        if (um3Var == null) {
            return;
        }
        m2.j("HABBYGE-MALI.HellSessionDao", "HellSessionDao, setHellSession", null);
        m(um3Var);
    }

    public static void l(ks4 ks4Var) {
        um3 um3VarI = i();
        if (um3VarI != null && h(um3VarI)) {
            com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.a(ks4Var);
            um3VarI.f411767f.set(um3VarI.f411768g, ks4Var);
            m2.j("HABBYGE-MALI.HellSessionDao", "updateCurSession, newSession: %s, %s, %d", ks4Var.f403407d, ks4Var.f403410g, Integer.valueOf(ks4Var.f403411h));
            if (!com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.m(ks4Var.f403407d)) {
                um3VarI.f411773o = true;
            }
            m(um3VarI);
        }
    }

    public static void m(um3 um3Var) {
        if (um3Var == null) {
            return;
        }
        try {
            gx1.c.d("mmkv_key_hell_sessions", um3Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellSessionDao", e16, "HellSessionDao._writeBack: %s", e16.getMessage());
        }
    }
}
