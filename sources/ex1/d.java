package ex1;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.h0;
import java.lang.ref.WeakReference;
import java.util.Map;
import ux1.o;
import ux1.y;
import wq4.a2;
import wq4.wv2;
import wq4.z1;
import yx1.h;

/* loaded from: classes14.dex */
public class d implements h0 {
    public void a(String str, String str2, int i16, long j16) {
        m2.j("HABBYGE-MALI.HellhoundService", "setFragmentListener, onPause: %s, %s", str, str2);
        ay1.c cVarG = ay1.c.g();
        cVarG.getClass();
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.c()) {
            m2.s("HABBYGE-MALI.HellSessionMonitor", "HellSessionMonitor, notifyToBizExit: FALSE", null);
        } else if (!com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.l()) {
            m2.j("HABBYGE-MALI.HellBizSessionHandler", "whenChattingUIFragmentExit, NOT 104-Biz Session !!", null);
        } else if ("Biz".equals(str)) {
            m2.j("HABBYGE-MALI.HellBizSessionHandler", "whenChattingUIFragmentExit: %s", str2);
            if (str2.contains("BizTimeLineUI") || str2.contains("BizConversationUI")) {
                dy1.b.a(str2, i16, j16);
            }
        }
        a2 a2VarB = jx1.c.d().b(str);
        if (a2VarB == null) {
            return;
        }
        String str3 = a2VarB.f394366h;
        if (str3 == null || str3.isEmpty()) {
            a2VarB.f394366h = str2;
        } else {
            String strH = fx1.b.h(a2VarB.f394366h);
            String strH2 = fx1.b.h(str2);
            if (strH == null || !strH.equals(strH2)) {
                a2VarB.f394366h = str2;
            }
        }
        a2VarB.f394368m = j16;
        m2.j("HABBYGE-MALI.HellhoundService", "fragment, out: %s", a2VarB.f394366h);
        wv2 wv2VarA = mx1.f.a();
        if (wv2VarA == null) {
            wv2VarA = new wv2();
        }
        wv2VarA.f413765d = str2;
        mx1.f.b(wv2VarA);
        String strH3 = fx1.b.h(a2VarB.f394366h);
        Fragment fragmentF = fx1.b.n(strH3) ? fx1.b.f(strH3) : o.a(strH3) ? y.a() : null;
        if (fragmentF != null) {
            String canonicalName = fragmentF.getClass().getCanonicalName();
            m2.j("HABBYGE-MALI.HellhoundService", "fragment, onPause: %s", canonicalName);
            yx1.a.f440227a.c(canonicalName, j16, h.f440233e);
            ay1.c.g().b(fragmentF, 2);
        }
        cVarG.k(null, a2VarB, 5, null);
    }

    public void b(String str, String str2, int i16, long j16) {
        m2.j("HABBYGE-MALI.HellhoundService", "setFragmentListener, onResume: %s, %s", str, str2);
        WeakReference weakReference = fx1.a.a().f233981c;
        Fragment fragmentA = null;
        Object obj = weakReference == null ? null : weakReference.get();
        Map map = ey1.a.f224510a;
        if (obj != null) {
            ey1.a.f224511b = new WeakReference(obj);
        }
        ay1.c cVarG = ay1.c.g();
        cVarG.getClass();
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.c()) {
            m2.s("HABBYGE-MALI.HellSessionMonitor", "HellSessionMonitor, notifyToBizEnter: FALSE", null);
        } else if (!com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.l()) {
            m2.j("HABBYGE-MALI.HellBizSessionHandler", "whenChattingUIFragmentEnter, NOT 104-Biz Session !!", null);
        } else if ("Biz".equals(str)) {
            m2.j("HABBYGE-MALI.HellBizSessionHandler", "whenChattingUIFragmentEnter: %s -> %s", str2, "com.tencent.mm.ui.chatting.ChattingUIFragment");
            if (!str2.contains("BizTimeLineUI")) {
                str2.contains("BizConversationUI");
            }
            dy1.b.a("com.tencent.mm.ui.chatting.ChattingUIFragment", i16, j16);
        }
        a2 a2VarG = jx1.c.d().g();
        if (a2VarG == null) {
            return;
        }
        String str3 = a2VarG.f394365g;
        if (str3 == null || str3.isEmpty()) {
            a2VarG.f394365g = str2;
            a2VarG.f394369n = i16;
        } else {
            String strH = fx1.b.h(a2VarG.f394365g);
            String strH2 = fx1.b.h(str2);
            if (strH == null || !strH.equals(strH2)) {
                a2VarG.f394365g = str2;
                a2VarG.f394369n = i16;
            }
        }
        a2VarG.f394368m = j16;
        z1 z1Var = jx1.b.a().f395255e;
        a2 a2Var = z1Var == null ? null : z1Var.f415678f;
        Object[] objArr = new Object[2];
        objArr[0] = a2VarG.f394365g;
        objArr[1] = TextUtils.isEmpty(a2VarG.f394366h) ? a2Var == null ? "Null" : a2Var.f394362d.f408147d : a2VarG.f394366h;
        m2.j("HABBYGE-MALI.HellhoundService", "fragment, in: %s, %s", objArr);
        wv2 wv2VarA = mx1.f.a();
        if (wv2VarA == null) {
            wv2VarA = new wv2();
        }
        wv2VarA.f413766e = str2;
        mx1.f.b(wv2VarA);
        if (!TextUtils.isEmpty(a2VarG.f394366h)) {
            a2Var = a2VarG;
        }
        cVarG.k(null, a2VarG, 4, a2Var);
        String strH3 = fx1.b.h(a2VarG.f394365g);
        if (fx1.b.n(strH3)) {
            fragmentA = fx1.b.f(strH3);
        } else if (o.a(strH3)) {
            fragmentA = y.a();
        }
        if (fragmentA != null) {
            String canonicalName = fragmentA.getClass().getCanonicalName();
            m2.j("HABBYGE-MALI.HellhoundService", "fragment, onResume: %s", canonicalName);
            yx1.a.f440227a.c(canonicalName, j16, h.f440232d);
            ay1.c.g().b(fragmentA, 0);
        }
    }

    public void c(int i16, long j16) {
        Fragment fragmentF = fx1.b.f("MoreTabUI");
        if (fragmentF != null) {
            m2.j("HABBYGE-MALI.HellhoundService", "onStoryGalleryViewPause: MoreTabUI", null);
            yx1.a.f440227a.c("com.tencent.mm.ui.MoreTabUI", j16, h.f440233e);
            ay1.c.g().b(fragmentF, 2);
        }
        ay1.c.g().m(9, i16, j16);
    }

    public void d(int i16, long j16) {
        ay1.c.g().m(8, i16, j16);
        Fragment fragmentF = fx1.b.f("MoreTabUI");
        if (fragmentF != null) {
            m2.j("HABBYGE-MALI.HellhoundService", "onStoryGalleryViewResume: MoreTabUI", null);
            yx1.a.f440227a.c("com.tencent.mm.ui.MoreTabUI", j16, h.f440232d);
            ay1.c.g().b(fragmentF, 0);
        }
    }
}
