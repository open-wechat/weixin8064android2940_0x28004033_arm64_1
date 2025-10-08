package dy1;

import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.platformtools.m2;
import cy1.c;
import cy1.i;
import h65.j;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import ux1.y;
import wq4.ks4;
import wq4.rm3;
import wq4.sm3;

/* loaded from: classes14.dex */
public abstract class b {
    public static void a(String str, int i16, long j16) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strH = fx1.b.h(str);
        sm3 sm3Var = new sm3();
        sm3Var.f410011d = strH;
        sm3Var.f410019o = i16;
        sm3Var.f410012e = j16;
        ks4 ks4VarE = c.e();
        if (ks4VarE == null) {
            m2.j("HABBYGE-MALI.HellPageFlowManager", "addPageflow(addPage2Flow), Unknown Page: %s", strH);
            sm3Var.f410014g = null;
            i.e();
        } else {
            String strN = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.n(ks4VarE);
            sm3Var.f410014g = strN;
            m2.j("HABBYGE-MALI.HellPageFlowManager", "addPageflow(addPage2Flow), session: %s, %s", strH, strN);
            i.c(sm3Var);
        }
        rm3 rm3VarA = a.a();
        rm3VarA.f409171d.addLast(sm3Var);
        a.b(rm3VarA);
    }

    public static void b(ks4 ks4Var, String str, int i16, long j16) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (ks4Var == null || !gy1.b.a(ks4Var.f403407d)) {
            c(ks4Var, str, i16, j16);
        } else {
            m2.j("HABBYGE-MALI.HellPageFlowManager", "addpageFlow scan-session, need filter !!", null);
        }
    }

    public static void c(ks4 ks4Var, String str, int i16, long j16) {
        sm3 sm3Var;
        String strH = fx1.b.h(str);
        rm3 rm3VarA = a.a();
        if (ks4Var == null) {
            if ("LauncherUI".equals(strH) || "FinderHomeUI".equals(strH) || "FinderHomeAffinityUI".equals(strH) || "FinderConversationUI".equals(strH)) {
                m2.j("HABBYGE-MALI.HellPageFlowManager", "Invalidate Page: LauncherUI/FinderHomeUI", null);
                return;
            }
        } else if ("LauncherUI".equals(strH)) {
            m2.j("HABBYGE-MALI.HellPageFlowManager", "Invalidate Page: LauncherUI", null);
            return;
        } else if ("FinderHomeUI".equals(strH) || "FinderHomeAffinityUI".equals(strH) || "FinderConversationUI".equals(strH)) {
            Fragment fragmentA = y.a();
            strH = fragmentA != null ? fragmentA.getClass().getSimpleName() : "FinderFollowTabFragment";
            m2.j("HABBYGE-MALI.HellPageFlowManager", "maybe invalidate Page: FinderHomeUI in %s, %s", ks4Var.f403407d, strH);
        }
        LinkedList linkedList = rm3VarA.f409171d;
        sm3 sm3Var2 = (sm3) linkedList.peekLast();
        if (sm3Var2 != null) {
            if (sm3Var2.f410011d.equals(strH)) {
                if (ks4Var != null && !ks4Var.f403407d.equals(sm3Var2.f410014g)) {
                    String str2 = sm3Var2.f410014g;
                    sm3Var2.f410014g = ks4Var.f403407d;
                    linkedList.set(linkedList.size() - 1, sm3Var2);
                    j(rm3VarA, str2, ks4Var.f403407d, false);
                    a.b(rm3VarA);
                }
                if (sm3Var2.f410019o <= 0 && i16 > 0) {
                    sm3Var2.f410019o = i16;
                    a.b(rm3VarA);
                }
                m2.j("HABBYGE-MALI.HellPageFlowManager", "repeated page, no need to add this page: %s, %d, %s, %d", sm3Var2.f410011d, Integer.valueOf(sm3Var2.f410019o), strH, Integer.valueOf(i16));
                return;
            }
            if (ks4Var != null && !sm3Var2.f410014g.equals(ks4Var.f403407d)) {
                j(rm3VarA, sm3Var2.f410014g, ks4Var.f403407d, true);
            }
            int size = linkedList.size();
            if (size > 2 && (sm3Var = (sm3) linkedList.get(size - 2)) != null) {
                if ("MsgRetransmitUI".equals(sm3Var.f410011d) && "SelectConversationUI".equals(sm3Var2.f410011d) && "MsgRetransmitUI".equals(strH)) {
                    return;
                }
                if ("SelectConversationUI".equals(sm3Var.f410011d) && "MsgRetransmitUI".equals(sm3Var2.f410011d) && "SelectConversationUI".equals(strH)) {
                    return;
                }
            }
        }
        sm3 sm3Var3 = new sm3();
        sm3Var3.f410011d = strH;
        sm3Var3.f410019o = i16;
        sm3Var3.f410012e = j16;
        if (ks4Var == null) {
            m2.j("HABBYGE-MALI.HellPageFlowManager", "addPageFlow, Unknown Page: %s, %d", strH, Integer.valueOf(i16));
            sm3Var3.f410014g = null;
            i.e();
        } else {
            sm3Var3.f410014g = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.n(ks4Var);
            m2.j("HABBYGE-MALI.HellPageFlowManager", "addPageFlow, session: %s, %d, %s", strH, Integer.valueOf(i16), sm3Var3.f410014g);
            i.c(sm3Var3);
        }
        linkedList.addLast(sm3Var3);
        a.b(rm3VarA);
    }

    public static Pair d() {
        LinkedList linkedList = a.a().f409171d;
        if (linkedList.isEmpty()) {
            return null;
        }
        return Pair.create((sm3) linkedList.getLast(), Integer.valueOf(linkedList.size() - 1));
    }

    public static h65.b e(String str, String str2) {
        String strH;
        if (str != null && str2 != null && !str2.isEmpty()) {
            String strH2 = fx1.b.h(str2);
            m2.j("HABBYGE-MALI.HellPageFlowManager", "getPageFlowItemOfCurSession: %s, %s", strH2, str);
            LinkedList linkedList = a.a().f409171d;
            for (int size = linkedList.size() - 1; size >= 0; size--) {
                sm3 sm3Var = (sm3) linkedList.get(size);
                if (sm3Var.f410014g.equals(str) && (strH = fx1.b.h(sm3Var.f410011d)) != null && strH.equals(strH2)) {
                    return j.c(sm3Var, Integer.valueOf(size));
                }
            }
        }
        return null;
    }

    public static List f(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = a.a().f409171d;
        int size = linkedList.size();
        for (int i16 = 0; i16 < size; i16++) {
            sm3 sm3Var = (sm3) linkedList.get(i16);
            if (sm3Var.f410014g.equals(str)) {
                arrayList.add(sm3Var);
            }
        }
        return arrayList;
    }

    public static void g() {
        synchronized (a.class) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            gx1.c.d("mmkv_key_hell_PFLOW", new byte[0]);
            m2.j("HABBYGE-MALI.HellPageFlowDao", "HellPageFlowDao-reset-time: %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public static void h(String str, long j16) {
        sm3 sm3Var;
        rm3 rm3VarA = a.a();
        LinkedList linkedList = rm3VarA.f409171d;
        if (linkedList.isEmpty()) {
            m2.e("HABBYGE-MALI.HellPageFlowManager", "setEndTimeOfPageWhenEvent8, pageFlow.items == NULL", null);
            return;
        }
        String strH = fx1.b.h(str);
        if (strH == null || strH.isEmpty() || (sm3Var = (sm3) linkedList.getLast()) == null) {
            return;
        }
        long j17 = j16 - sm3Var.f410012e;
        if (j17 <= 0) {
            j17 = 0;
        }
        sm3Var.f410013f = j17;
        a.b(rm3VarA);
    }

    public static void i(sm3 sm3Var, int i16) {
        if (sm3Var == null) {
            return;
        }
        rm3 rm3VarA = a.a();
        try {
            rm3VarA.f409171d.set(i16, sm3Var);
            a.b(rm3VarA);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellPageFlowManager", e16, "updatePageFlow crash: %s", e16.getMessage());
        }
    }

    public static void j(rm3 rm3Var, String str, String str2, boolean z16) {
        int size = rm3Var.f409171d.size();
        if (!z16) {
            size--;
        }
        for (int i16 = size - 1; i16 >= 0; i16--) {
            sm3 sm3Var = (sm3) rm3Var.f409171d.get(i16);
            if (sm3Var != null) {
                if (!sm3Var.f410014g.equals(str)) {
                    return;
                }
                com.tencent.mm.plugin.expt.hellhound.ext.session.config.b bVar = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a;
                h65.b bVarM = bVar.m(str);
                String str3 = bVarM != null ? (String) bVarM.a(1) : null;
                h65.b bVarM2 = bVar.m(str2);
                String str4 = bVarM2 != null ? (String) bVarM2.a(1) : null;
                if (str3 != null && str3.equals(str4)) {
                    sm3Var.f410014g = str2;
                }
            }
        }
    }
}
