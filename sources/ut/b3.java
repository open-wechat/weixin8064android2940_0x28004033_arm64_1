package ut;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.PomGetA8keyRedirectEvent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.ui.LauncherUI;
import gf5.c40;
import java.util.function.Consumer;

/* loaded from: classes9.dex */
public class b3 extends com.tencent.mm.sdk.event.n {
    public b3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String url = ((PomGetA8keyRedirectEvent) iEvent).f51967g.f213780a;
        com.tencent.mm.sdk.platformtools.m2.j("MM.Mig.StaticPomGetA8keyRedirectEventListener", "receive PomGetA8keyRedirectEvent. url=%s", url);
        final sg1.s1 s1Var = (sg1.s1) ((tt.v) bv4.n0.c(tt.v.class));
        if (!s1Var.da() || !s1Var.fa()) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", String.format("https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/notsupport/export?lang=%s&notopen", com.tencent.mm.sdk.platformtools.k2.d()));
            intent.putExtra("immersiveUIStyle", true);
            intent.addFlags(268435456);
            oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
            return false;
        }
        Consumer consumer = new Consumer() { // from class: ut.b3$$a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                final tt.v vVar = s1Var;
                hg1.j jVar = (hg1.j) obj;
                final c40 c40Var = (c40) jVar.f261369a;
                if (jVar.f261370b == 0 && jVar.f261371c == 0 && c40Var != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ut.b3$$b
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalAccessException {
                            Context launcherUI = LauncherUI.getInstance();
                            if (launcherUI == null) {
                                launcherUI = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            }
                            ((sg1.s1) vVar).ga(launcherUI, c40Var);
                        }
                    });
                }
            }
        };
        kotlin.jvm.internal.o.g(url, "url");
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope == null) {
            return false;
        }
        kotlinx.coroutines.l.d(lifecycleScope, null, null, new hg1.y(url, consumer, null), 3, null);
        return false;
    }
}
