package mx1;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.a2;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a */
    public final fx1.d f307478a;

    /* renamed from: d */
    public final m f307481d = new c(this);

    /* renamed from: b */
    public final List f307479b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final boolean f307480c = ex1.a.a();

    public d(fx1.d dVar) {
        this.f307478a = dVar;
    }

    public static void a(d dVar, int i16, long j16) {
        dVar.getClass();
        m2.j("HABBYGE-MALI.ChatUIFragmentProxy", "sendMsg, mChatUIStatusListener: %d", Integer.valueOf(i16));
        if (dVar.f307480c) {
            hx1.e.a().e(i16, Long.valueOf(j16));
        } else {
            dVar.c(i16, j16);
        }
    }

    public final h65.b b() {
        a2 a2VarG = jx1.c.d().g();
        if (a2VarG != null) {
            String strH = fx1.b.h(a2VarG.f394362d.f408147d);
            m2.j("HABBYGE-MALI.ChatUIFragmentProxy", "getPage, topActivityName: %s", strH);
            if ("ChattingUI".equals(strH)) {
                m2.e("HABBYGE-MALI.ChatUIFragmentProxy", "getPage, ChattingUI", null);
                return null;
            }
        }
        FragmentActivity fragmentActivityG = fx1.b.g();
        if (fragmentActivityG == null) {
            return null;
        }
        Fragment fragmentD = l.d(fragmentActivityG);
        if (fragmentD == null) {
            m2.e("HABBYGE-MALI.ChatUIFragmentProxy", "getPage, curFragment NULL", null);
            return null;
        }
        String canonicalName = fragmentD.getClass().getCanonicalName();
        Fragment fragmentF = l.f(fragmentActivityG, "com.tencent.mm.ui.chatting.ChattingUIFragment");
        String canonicalName2 = fragmentF == null ? null : fragmentF.getClass().getCanonicalName();
        m2.j("HABBYGE-MALI.ChatUIFragmentProxy", "getPage, fragment: %s, %s", canonicalName, canonicalName2);
        boolean zEquals = "com.tencent.mm.ui.chatting.ChattingUIFragment".equals(canonicalName);
        boolean zEquals2 = "com.tencent.mm.ui.chatting.ChattingUIFragment".equals(canonicalName2);
        if (!zEquals && !zEquals2) {
            m2.e("HABBYGE-MALI.ChatUIFragmentProxy", "getPage, NOT ChattingUIFragment", null);
            return null;
        }
        if (!zEquals) {
            fragmentD = fragmentF;
        }
        return h65.j.c(fragmentActivityG, fragmentD);
    }

    public void c(int i16, long j16) {
        a2 a2VarB;
        fx1.d dVar = this.f307478a;
        if (i16 == 1) {
            if (dVar == null) {
                return;
            }
            m2.j("HABBYGE-MALI.ChatUIFragmentProxy", "onChatUIFragmentEnter", null);
            ex1.a.f224468k = true;
            h65.b bVarB = b();
            if (bVarB == null) {
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) bVarB.a(0);
            Fragment fragment = (Fragment) bVarB.a(1);
            Fragment fragmentF = l.f(fragmentActivity, "com.tencent.mm.ui.conversation.MainUI");
            k kVar = (k) dVar;
            kVar.e(fragmentActivity, "com.tencent.mm.ui.conversation.MainUI", fragmentF == null ? 0 : fragmentF.hashCode(), j16, false);
            Iterator it = ((CopyOnWriteArrayList) this.f307479b).iterator();
            while (it.hasNext()) {
                ((j0) it.next()).Y(fragment);
            }
            kVar.f(fragmentActivity, fragment, "com.tencent.mm.ui.chatting.ChattingUIFragment", fragment.hashCode(), j16, false);
            return;
        }
        if (i16 == 2) {
            m2.j("HABBYGE-MALI.ChatUIFragmentProxy", "onChatUIFragmentResume", null);
            h65.b bVarB2 = b();
            if (bVarB2 == null) {
                return;
            }
            if (ex1.a.f224469l) {
                int i17 = ex1.a.f224470m;
                if (i17 >= 1) {
                    ex1.a.f224469l = false;
                    ex1.a.f224470m = 0;
                } else {
                    ex1.a.f224470m = i17 + 1;
                }
            }
            FragmentActivity fragmentActivity2 = (FragmentActivity) bVarB2.a(0);
            Fragment fragment2 = (Fragment) bVarB2.a(1);
            if (fragment2 != null) {
                ((k) dVar).f(fragmentActivity2, fragment2, fragment2.getClass().getCanonicalName(), fragment2.hashCode(), j16, false);
                return;
            }
            return;
        }
        if (i16 == 3) {
            m2.j("HABBYGE-MALI.ChatUIFragmentProxy", "onChatUIFragmentPause", null);
            h65.b bVarB3 = b();
            if (bVarB3 == null) {
                return;
            }
            boolean z16 = ex1.a.f224469l;
            ex1.a.f224468k = z16;
            if (!z16) {
                ((ArrayList) ex1.a.f224467j).clear();
            }
            FragmentActivity fragmentActivity3 = (FragmentActivity) bVarB3.a(0);
            Fragment fragment3 = (Fragment) bVarB3.a(1);
            if (fragment3 != null) {
                ((k) dVar).e(fragmentActivity3, fragment3.getClass().getCanonicalName(), fragment3.hashCode(), j16, false);
                return;
            }
            return;
        }
        if (i16 == 4 && dVar != null) {
            m2.j("HABBYGE-MALI.ChatUIFragmentProxy", "onChatUIFragmentExit", null);
            ex1.a.f224468k = false;
            ((ArrayList) ex1.a.f224467j).clear();
            ex1.a.f224469l = false;
            ex1.a.f224470m = 0;
            h65.b bVarB4 = b();
            if (bVarB4 == null) {
                return;
            }
            FragmentActivity fragmentActivity4 = (FragmentActivity) bVarB4.a(0);
            k kVar2 = (k) dVar;
            jx1.c cVarD = jx1.c.d();
            Fragment fragmentF2 = l.f(fragmentActivity4, "com.tencent.mm.ui.chatting.ChattingUIFragment");
            cVarD.i("com.tencent.mm.ui.LauncherUI", "com.tencent.mm.ui.chatting.ChattingUIFragment", fragmentF2 == null ? 0 : fragmentF2.hashCode());
            m2.j("HABBYGE-MALI.FragmentMonitor", "FragmentMonitor onChattingUIFragmentFinish", null);
            if (kVar2.f307494b != null && (a2VarB = jx1.c.d().b("com.tencent.mm.ui.LauncherUI")) != null) {
                m2.j("HABBYGE-MALI.HellhoundService", "fragment, onChattingUIFragmentSessionEnd: %s", a2VarB.f394366h);
                Fragment fragmentF3 = fx1.b.f(fx1.b.h(a2VarB.f394366h));
                if (fragmentF3 != null) {
                    String canonicalName = fragmentF3.getClass().getCanonicalName();
                    m2.j("HABBYGE-MALI.HellhoundService", "chat fragment, onPause: %s", canonicalName);
                    yx1.a.f440227a.c(canonicalName, j16, yx1.h.f440233e);
                    ay1.c.g().b(fragmentF3, 2);
                }
                a2VarB.f394368m = j16;
                ay1.c.g().k(null, a2VarB, 7, null);
            }
            Iterator it5 = ((CopyOnWriteArrayList) kVar2.f307495c).iterator();
            while (it5.hasNext()) {
                j0 j0Var = (j0) it5.next();
                j0Var.W(fragmentF2 != null ? fragmentF2.hashCode() : 0);
                j0Var.P(fragmentF2 != null ? fragmentF2.hashCode() : 0);
            }
            Fragment fragmentF4 = l.f(fragmentActivity4, "com.tencent.mm.ui.conversation.MainUI");
            kVar2.f(fragmentActivity4, fragmentF4, "com.tencent.mm.ui.conversation.MainUI", fragmentF4 == null ? 0 : fragmentF4.hashCode(), j16, false);
        }
    }
}
