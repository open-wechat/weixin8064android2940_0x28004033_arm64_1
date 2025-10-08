package ub0;

import androidx.lifecycle.m;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.si;
import ft4.f;
import i40.f0;
import kotlin.jvm.internal.o;
import tb0.h1;
import uk.b;
import yt4.e1;
import yt4.g0;
import yt4.n0;

/* loaded from: classes9.dex */
public final class r implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f371793a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f371794b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f371795c;

    public r(s sVar, int i16, String str) {
        this.f371793a = sVar;
        this.f371794b = i16;
        this.f371795c = str;
    }

    @Override // i40.f0
    public void fail() {
        int i16 = uk.b.f373543a;
        m2.e("MicroMsg.WebSearchLiteAppFSC", "startWebSearchLiteApp, callback failed", null);
    }

    @Override // i40.f0
    public void success() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.WebSearchLiteAppFSC", "startWebSearchLiteApp, callback successfully", null);
        final s sVar = this.f371793a;
        ft4.f fVarDa = sVar.f372752d.da();
        final int i17 = this.f371794b;
        if (fVarDa != null) {
            fVarDa.v(new h1(androidx.lifecycle.m.ON_CREATE, i17));
        }
        final String appId = this.f371795c;
        kotlin.jvm.internal.o.f(appId, "$appId");
        IListener iListener = sVar.f371796f;
        if (iListener != null) {
            iListener.dead();
        }
        sVar.f371796f = null;
        final b0 b0Var = b0.f50648d;
        IListener<LiteAppLifeCycleEvent> iListener2 = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.feature.websearch.fsc.WebSearchLiteAppFSC$startLiteAppCloseListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                ((e1) ((n0) bv4.n0.c(n0.class))).cb(g0.f439608s);
                String str = siVar.f214098c;
                String str2 = appId;
                if (str2.equals(str)) {
                    f fVarDa2 = sVar.f372752d.da();
                    if (fVarDa2 != null) {
                        fVarDa2.v(new h1(m.ON_DESTROY, i17));
                    }
                    String strConcat = "liteAppCloseListener, LiteApp closed, stop listening, appId: ".concat(str2);
                    int i18 = b.f373543a;
                    m2.j("MicroMsg.WebSearchLiteAppFSC", strConcat, null);
                    dead();
                    return false;
                }
                String str3 = "liteAppCloseListener, appId not matched, started: " + str2 + ", closing: " + siVar.f214098c;
                int i19 = b.f373543a;
                m2.s("MicroMsg.WebSearchLiteAppFSC", str3, null);
                return false;
            }
        };
        sVar.f371796f = iListener2;
        iListener2.alive();
        ((e1) ((n0) bv4.n0.c(n0.class))).Ta(g0.f439608s);
    }
}
