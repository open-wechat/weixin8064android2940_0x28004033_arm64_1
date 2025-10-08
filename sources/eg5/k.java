package eg5;

import com.tencent.xweb.WebView;
import com.tencent.xweb.a3;
import com.tencent.xweb.f1;
import com.tencent.xweb.o2;
import com.tencent.xweb.s1;
import gg5.b1;
import gg5.o3;
import gg5.t0;
import gg5.w3;
import java.util.HashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class k implements a {
    @Override // eg5.a
    public void a(boolean z16, int i16, int i17, HashMap map) {
        w3.g("XWebBroadcastListener", "onAudioHAidConfigUpdated, package:" + XWalkEnvironment.l() + ", process:" + XWalkEnvironment.getProcessName());
        w3.f("XWebAudioHAid", "onAudioHAidConfigChanged.");
        s1.b(z16, i16, i17, map);
    }

    @Override // eg5.a
    public void b(int i16) {
    }

    @Override // eg5.a
    public void c() {
        w3.g("XWebBroadcastListener", "onMainCfgUpdated, package:" + XWalkEnvironment.l() + ", process:" + XWalkEnvironment.getProcessName());
        fe5.c.a(new i(this));
    }

    @Override // eg5.a
    public void d(int i16) {
    }

    @Override // eg5.a
    public void e() {
        w3.g("XWebBroadcastListener", "onPluginCfgUpdated, package:" + XWalkEnvironment.l() + ", process:" + XWalkEnvironment.getProcessName());
        fe5.c.a(new j(this));
    }

    @Override // eg5.a
    public void f(int i16, int i17) {
        w3.g("XWebBroadcastListener", "onUpdateFinished, package:" + XWalkEnvironment.l() + ", process:" + XWalkEnvironment.getProcessName());
        if (i16 == 0) {
            if (!a3.f204199d) {
                w3.f("XWebBroadcastListener", "onUpdateFinished, not waiting for xweb");
                return;
            }
            int iD = XWalkEnvironment.d();
            int iH = XWalkEnvironment.h();
            if (iD > 0 || iH <= 0 || "true".equalsIgnoreCase(com.tencent.xweb.b.m().f("dis_reinit_web_core"))) {
                return;
            }
            w3.f("XWebBroadcastListener", "onUpdateFinished, loadedVersion:" + iD + ", installedVersion:" + iH);
            f1 f1Var = WebView.f204177m;
            f1 f1VarN = XWalkEnvironment.n(o3.b(XWalkEnvironment.f321769c));
            w3.a("WebView", "reinitToXWeb, webViewKind:" + f1VarN);
            f1 f1Var2 = f1.WV_KIND_PINUS;
            if (f1VarN == f1Var2) {
                w3.a("WebView", "reinitToPinus");
                WebView.f204177m = f1.WV_KIND_NONE;
                XWalkEnvironment.f321770d = o3.c(gg5.a.b());
                WebView.H0(XWalkEnvironment.f321769c, f1Var2, WebView.f204179o, null);
                t0.e(1749L, 66L, 1L);
            }
        }
    }

    @Override // eg5.a
    public void g(boolean z16) {
        w3.g("XWebBroadcastListener", "onMultiProfileUpdated, package:" + XWalkEnvironment.l() + ", process:" + XWalkEnvironment.getProcessName());
        if (b1.c()) {
            w3.f("XWebMultiProfile", "onSupportMultiProfileChanged, main process ignored.");
            return;
        }
        Boolean bool = o2.f204352a;
        if (bool == null) {
            w3.f("XWebMultiProfile", "onSupportMultiProfileChanged, not finish init, will read isSupport from SP.");
            return;
        }
        if (bool.booleanValue() == z16) {
            w3.f("XWebMultiProfile", "onSupportMultiProfileChanged, sIsSupportMultiProfile not changed: " + z16);
            return;
        }
        w3.f("XWebMultiProfile", "onSupportMultiProfileChanged, sIsSupportMultiProfile != isSupport, isSupport:" + z16 + ", lastTrySettingName:" + o2.f204353b + ", isMultiProfileInited:" + o2.f204355d);
        if (!o2.a()) {
            w3.g("XWebMultiProfile", "onSupportMultiProfileChanged, process has used old sIsSupportMultiProfile.");
            dg5.l.a(11, 1, z16);
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        o2.f204352a = boolValueOf;
        o2.f204355d = true;
        if (!boolValueOf.booleanValue()) {
            if (o2.f("Default", true)) {
                return;
            }
            dg5.l.a(2, 1, o2.c());
        } else {
            String str = o2.f204353b;
            if (str != null) {
                o2.e(str);
            }
        }
    }
}
