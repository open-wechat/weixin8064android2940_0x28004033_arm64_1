package com.tencent.mm.feature.app.extension;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.sns.ui.widget.c3;
import com.tencent.mm.plugin.voip.ui.VoipViewFragment;
import com.tencent.mm.plugin.voip.ui.h1;
import com.tencent.mm.plugin.voip.widget.BaseSmallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.MMAppMgr$Receiver;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nb;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.xweb.z2;
import dz0.d2;
import dz0.pa;
import java.util.Iterator;
import k83.q3;
import l52.p1;
import rg0.j1;
import ti1.l1;

/* loaded from: classes13.dex */
public class n0 implements sg0.q {
    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) throws Resources.NotFoundException {
        BaseSmallView baseSmallView;
        if (oj.I() && oj.F()) {
            z2.w(oj.D(configuration));
            MMWebView.S0(oj.D(configuration));
            if (a3.q()) {
                int i16 = r4.H(a3.e()).getInt("uimode_change", 0);
                int i17 = configuration.uiMode;
                if (i16 == 0) {
                    r4.H(a3.e()).putInt("uimode_change", i17);
                }
                m2.j("MicroMsg.MMUIModeManager", "dancy test uimode change, mUimode:%s,mCurrentUimode:%s", Integer.valueOf(i16), Integer.valueOf(i17));
                if (i16 != 0 && i16 != i17) {
                    m2.j("MicroMsg.MMUIModeManager", "uiModeChange true !! reStart!!!", null);
                    r4.H(a3.e()).putInt("uimode_change", i17);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    i = oj.F() ? oj.I() ? 1 : 2 : 0;
                    ql3.f.INSTANCE.c(18893, 2, Integer.valueOf(oj.D(configuration) ? 1 : 0), 2, Integer.valueOf(i), Integer.valueOf(oj.F() ? 1 : 0));
                    m2.j("MicroMsg.MMUIModeManager", "dark mode change kvReport logID:%s , action: %s, isDark:%s, mode:%s", 18893, 2, Boolean.valueOf(oj.D(configuration)), Integer.valueOf(i));
                    i = 1;
                }
                if (i != 0) {
                    m2.j("MicroMsg.PluginBigBallOfMud", "dancy test uiModeChange true, uimode:%s", Integer.valueOf(configuration.uiMode));
                    c3.g();
                    wt0.n nVar = (wt0.n) wt0.d0.f417016a.f416998e;
                    synchronized (nVar.f417036a) {
                        ((wt0.m) nVar.f417036a).clear();
                    }
                    if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da() != null) {
                        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().a();
                        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().i0();
                        if (j1.a()) {
                            VoipViewFragment voipViewFragment = yc4.v.da().f166945a;
                            if (voipViewFragment != null && (baseSmallView = voipViewFragment.f166890d) != null) {
                                h1 h1Var = (h1) baseSmallView;
                                h1Var.f166916n.setBackground(gk.e(h1Var.getContext(), R.drawable.b_6, h1Var.getResources().getColor(R.color.f35332c)));
                            }
                            q3 q3Var = e3.Ca().f287347d;
                            if (q3Var != null) {
                                q3Var.n();
                            }
                        }
                    }
                    if (j1.i().f345513a.f345603d) {
                        ((j00.m) ((m00.h0) bv4.n0.c(m00.h0.class))).getClass();
                        ((d2) ((pa) bv4.n0.c(pa.class))).getClass();
                        p1.L.a().m2().getClass();
                    }
                }
                js4.j.b(configuration, oj.C());
                if (a3.f181960a.getResources() != null) {
                    a3.f181960a.getResources().getConfiguration().updateFrom(configuration);
                }
            }
        }
        Resources resources = a3.f181964e;
        if (resources instanceof js4.i) {
            ((js4.i) resources).i(configuration);
        }
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
        m2.j("MicroMsg.LegacyAppStatus", "onTrimMemory, level = %d, process = %s", Integer.valueOf(i16), com.tencent.mm.app.z.f51272c);
        nn0.g gVarB = nn0.g.b();
        gVarB.getClass();
        m2.j("MicroMsg.CacheInvoke", "CacheInvoke onTrimMemory", null);
        Iterator it = gVarB.f312824b.values().iterator();
        while (it.hasNext()) {
            nn0.e eVar = (nn0.e) ((nn0.f) it.next());
            eVar.getClass();
            on0.a aVar = nn0.g.f312822d;
            on0.a aVar2 = eVar.f312820c;
            boolean zEquals = aVar.equals(aVar2);
            on0.c cVar = eVar.f312818a;
            if (zEquals) {
                ((on0.i) cVar).f321080a.c(aVar2.f321070a / 2);
            } else {
                ((on0.i) cVar).f321080a.clear();
            }
        }
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
        m2.j("MicroMsg.PluginBigBallOfMud", "onTerminate(%s)", com.tencent.mm.app.z.f51272c);
        nb nbVar = l1.f364713f;
        Context context = a3.f181960a;
        MMAppMgr$Receiver mMAppMgr$Receiver = nbVar.f196244c;
        if (mMAppMgr$Receiver != null) {
            context.unregisterReceiver(mMAppMgr$Receiver);
        }
    }
}
